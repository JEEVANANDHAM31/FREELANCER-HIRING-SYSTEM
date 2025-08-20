import React, { useState, useEffect } from 'react';

const ProjectListing = ({ onViewDetails }) => {
  const [projects, setProjects] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const fetchProjects = async () => {
      try {
        const response = await fetch('http://localhost:8080/api/projects');
        if (!response.ok) {
          throw new Error('Failed to retrieve projects');
        }
        const data = await response.json();
        setProjects(data);
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchProjects();
  }, []);

  const handleViewDetails = (projectId) => {
    if (onViewDetails) {
      onViewDetails(projectId);
    }
  };

  if (loading) return <div>Loading projects...</div>;

  if (error) return <div data-testid="project-listing-error">{error}</div>;

  if (projects.length === 0) return <div>No projects available</div>;

  return (
    <div>
      <h1>Available Projects</h1>
      <div className="project-list">
        {projects.map((project) => (
          <div key={project.id} className="project-card">
            <h3>{project.title}</h3>
            <p>{project.description}</p>
            <p><strong>Budget:</strong> ${project.minBudget} - ${project.maxBudget}</p>
            <p><strong>Deadline:</strong> {project.deadline}</p>
            <p><strong>Skills:</strong> {(project.skills || []).join(', ')}</p>
            <button onClick={() => handleViewDetails(project.id)}>View Details</button>
          </div>
        ))}
      </div>
    </div>
  );
};

export default ProjectListing;
