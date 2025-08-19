import React, { useState } from "react";

const ProposalForm = ({ projectId }) => {
  const [bid, setBid] = useState("");
  const [proposal, setProposal] = useState("");
  const [days, setDays] = useState("");
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");  // ✅ new state
  const [submitting, setSubmitting] = useState(false);

  const isValid =
    bid > 0 &&
    proposal.trim().length > 20 &&
    days > 0 &&
    !submitting;

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!isValid) {
      setError("Invalid form data: Ensure bid is positive, proposal is at least 20 characters, and days is positive.");
      return;
    }

    setSubmitting(true);
    setError("");
    setSuccess(""); // reset previous success

    try {
      const res = await fetch(`/api/projects/${projectId}/proposals`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ bid, proposal, days }),
      });

      if (!res.ok) {
        const errorData = await res.json();
        throw new Error(errorData.message || "Failed to submit proposal");
      }

      setSuccess("Your proposal has been submitted successfully ✅"); // ✅ success message
      console.log("Proposal submitted!");
    } catch (err) {
      setError(err.message || "Network error, please try again.");
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <form data-testid="proposal-form" onSubmit={handleSubmit}>
      <div>
        <label htmlFor="bid">Your Bid</label>
        <input
          id="bid"
          data-testid="bid-input"
          type="number"
          value={bid}
          onChange={(e) => setBid(e.target.value)}
          placeholder="Enter your bid"
        />
      </div>

      <div>
        <label htmlFor="proposal">Proposal</label>
        <textarea
          id="proposal"
          data-testid="proposal-textarea"
          value={proposal}
          onChange={(e) => setProposal(e.target.value)}
          placeholder="Enter proposal details"
        />
      </div>

      <div>
        <label htmlFor="days">Days to complete</label>
        <input
          id="days"
          data-testid="days-input"
          type="number"
          value={days}
          onChange={(e) => setDays(e.target.value)}
          placeholder="Enter days"
        />
      </div>

      {error && <p style={{ color: "red" }} data-testid="submit-error">{error}</p>}
      {success && <p style={{ color: "green" }} data-testid="submit-success">{success}</p>} {/* ✅ */}

      <button
        data-testid="submit-btn"
        type="submit"
        disabled={!isValid || submitting}
      >
        {submitting ? "Submitting..." : "Submit"}
      </button>
    </form>
  );
};

export default ProposalForm;
