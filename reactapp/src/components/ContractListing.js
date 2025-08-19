import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';

const ContractListing = () => {
  const navigate = useNavigate();
  const [contracts, setContracts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const fetchContracts = async () => {
      try {
        const response = await fetch('/api/contracts');
        if (!response.ok) {
          throw new Error('Failed to retrieve contracts');
        }
        const data = await response.json();
        setContracts(data);
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchContracts();
  }, []);

  if (loading) {
    return <div>Loading contracts...</div>;
  }

  if (error) {
    return <div data-testid="contract-listing-error">{error}</div>;
  }

  if (contracts.length === 0) {
    return <div>No contracts available</div>;
  }

  return (
    <div>
      <h1>Available Contracts</h1>
      <div className="contract-list">
        {contracts.map((contract) => (
          <div key={contract.id} className="contract-card">
            <h3>Contract #{contract.id}</h3>
            <p><strong>Project:</strong> {contract.projectTitle || 'N/A'}</p>
            <p><strong>Client:</strong> {contract.clientName || 'N/A'}</p>
            <p><strong>Freelancer:</strong> {contract.freelancerName || 'N/A'}</p>
            <p><strong>Amount:</strong> ${contract.amount}</p>
            <p><strong>Status:</strong> {contract.status}</p>
            <p><strong>Start Date:</strong> {contract.startDate}</p>
            <p><strong>End Date:</strong> {contract.endDate}</p>
            <button onClick={() => navigate(`/contracts/${contract.id}`)}>
              View Details
            </button>
          </div>
        ))}
      </div>
    </div>
  );
};

export default ContractListing;
