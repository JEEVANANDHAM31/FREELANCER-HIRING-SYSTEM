import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import './MyProjects.css';

const MyProjects = () => {
  const [projects, setProjects] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem('user') || '{}');

  useEffect(() => {
    fetchMyProjects();
  }, []);

  const fetchMyProjects = async () => {
    try {
      const token = localStorage.getItem('token');

      // ✅ Use the existing backend endpoint
      const endpoint = 'http://localhost:8080/api/projects';

      const response = await fetch(endpoint, {
        headers: {
          'Authorization': token ? `Bearer ${token}` : '',
          'Content-Type': 'application/json'
        }
      });

      if (!response.ok) {
        throw new Error('Failed to fetch projects');
      }

      const data = await response.json();
      setProjects(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleViewDetails = (projectId) => {
    navigate(`/projects/${projectId}`);
  };

  const handleCreateProject = () => {
    navigate('/projects/new');
  };

  if (loading) {
    return <div className="loading">Loading your projects...</div>;
  }

  if (error) {
    return <div className="error">{error}</div>;
  }

  return (
    <div className="my-projects">
      <div className="my-projects-header">
        <h2>{user.role === 'CLIENT' ? 'My Posted Projects' : 'Available Projects'}</h2>
        {user.role === 'CLIENT' && (
          <button onClick={handleCreateProject} className="create-project-btn">
            Post New Project
          </button>
        )}
      </div>

      {projects.length === 0 ? (
        <div className="empty-state">
          <p>No projects found.</p>
          {user.role === 'CLIENT' && (
            <button onClick={handleCreateProject} className="create-project-btn">
              Post Your First Project
            </button>
          )}
        </div>
      ) : (
        <div className="projects-grid">
          {projects.map((project) => (
            <div key={project.id} className="project-card">
              <h3>{project.title}</h3>
              <p className="project-description">{project.description}</p>
              <div className="project-details">
                <p><strong>Status:</strong> {project.status}</p>
                <p><strong>Budget:</strong> ${project.minBudget} - ${project.maxBudget}</p>
                <p><strong>Deadline:</strong> {project.deadline}</p>
              </div>
              <button 
                onClick={() => handleViewDetails(project.id)}
                className="view-details-btn"
              >
                View Details
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default MyProjects;
