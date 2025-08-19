import React from 'react';
import { useNavigate } from 'react-router-dom';

const HomePage = () => {
  const navigate = useNavigate();

  return (
    <div className="home-page">
      <header className="hero-section">
        <h1>Welcome to Freelance Platform</h1>
        <p>Connect with talented freelancers and find your next project</p>
        <div className="cta-buttons">
          <button onClick={() => navigate('/projects')} className="btn-primary">
            Browse Projects
          </button>
          <button onClick={() => navigate('/login')} className="btn-secondary">
            Login
          </button>
          <button onClick={() => navigate('/register')} className="btn-secondary">
            Register
          </button>
        </div>
      </header>

      <section className="features">
        <h2>Platform Features</h2>
        <div className="feature-grid">
          <div className="feature-card">
            <h3>Browse Projects</h3>
            <p>Find the perfect project that matches your skills</p>
          </div>
          <div className="feature-card">
            <h3>Submit Proposals</h3>
            <p>Apply to projects with detailed proposals</p>
          </div>
          <div className="feature-card">
            <h3>Secure Payments</h3>
            <p>Safe and secure payment processing</p>
          </div>
        </div>
      </section>
    </div>
  );
};

export default HomePage;
