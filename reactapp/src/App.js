import React from 'react';
import './App.css';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import HomePage from './components/HomePage';
import LoginPage from './components/LoginPage';
import RegisterPage from './components/RegisterPage';
import ProjectDashboard from './components/ProjectDashboard';
import ProjectDetails from './components/ProjectDetails';
import ProposalForm from './components/ProposalForm';
import ProjectListing from './components/ProjectListing';
import ContractListing from './components/ContractListing';
import ContractDetails from './components/ContractDetails';
import DashboardNavigation from './components/DashboardNavigation';
import MyProjects from './components/MyProjects';

function App() {
  return (
    <Router>
      <div className="App">
        <main>
          <Routes>
            {/* Home and Auth Routes */}
            <Route path="/" element={<HomePage />} />
            <Route path="/login" element={<LoginPage />} />
            <Route path="/register" element={<RegisterPage />} />
            
            {/* Dashboard Navigation */}
            <Route path="/dashboard" element={<DashboardNavigation />} />
            
            {/* Project Routes */}
            <Route path="/projects" element={<ProjectListing />} />
            <Route path="/projects/:projectId" element={<ProjectDetails />} />
            <Route path="/projects/:projectId/proposal" element={<ProposalForm />} />
            <Route path="/my-projects" element={<MyProjects />} />
            
            {/* Contract Routes */}
            <Route path="/contracts" element={<ContractListing />} />
            <Route path="/contracts/:contractId" element={<ContractDetails />} />
            
            {/* Legacy Dashboard */}
            <Route path="/project-dashboard" element={<ProjectDashboard />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
