import React from "react";
import { render, screen, waitFor, fireEvent } from "@testing-library/react";
import "@testing-library/jest-dom";
import { MemoryRouter, Routes, Route } from "react-router-dom";
import ProjectDetails from "../components/ProjectDetails";

global.fetch = jest.fn();

const mockProject = {
  id: 1,
  title: "E-commerce Website Development",
  description: "Full project description.",
  minBudget: 1000.0,
  maxBudget: 3000.0,
  deadline: "2023-12-31",
  skills: ["React", "Node.js", "MongoDB"],
  clientId: 101,
  createdAt: "2023-06-15",
};

const mockProposals = [
  {
    id: 1,
    projectId: 1,
    freelancerId: 2,
    proposalText: "Test proposal",
    bidAmount: 1500,
    estimatedDays: 30
  }
];

describe("ProjectDetails", () => {
  beforeEach(() => jest.clearAllMocks());

  it("State_renderProjectDetailsPage", async () => {
    fetch.mockResolvedValueOnce({ ok: true, json: async () => mockProject });
    fetch.mockResolvedValueOnce({ ok: true, json: async () => mockProposals });
    
    render(
      <MemoryRouter initialEntries={["/projects/1"]}>
        <Routes>
          <Route path="/projects/:projectId" element={<ProjectDetails />} />
        </Routes>
      </MemoryRouter>
    );
    
    expect(screen.getByTestId("loading-details")).toBeInTheDocument();
    await screen.findByText(/E-commerce Website Development/);
    expect(screen.getByText("E-commerce Website Development")).toBeInTheDocument();
    expect(screen.getByText("Full project description.")).toBeInTheDocument();
    expect(screen.getByText(/Budget:/)).toBeInTheDocument();
    expect(screen.getByText(/Deadline:/)).toBeInTheDocument();
    expect(screen.getByText(/Skills Required:/)).toBeInTheDocument();
    expect(screen.getByText(/Client ID:/)).toBeInTheDocument();
    expect(screen.getByRole("button", { name: /Submit Proposal/i })).toBeInTheDocument();
  });

  it("State_shows error if API fails", async () => {
    fetch.mockRejectedValueOnce(new Error("Project not found with ID: 7"));
    
    render(
      <MemoryRouter initialEntries={["/projects/7"]}>
        <Routes>
          <Route path="/projects/:projectId" element={<ProjectDetails />} />
        </Routes>
      </MemoryRouter>
    );
    
    await screen.findByTestId("project-details-error");
    expect(screen.getByTestId("project-details-error")).toHaveTextContent(
      /Project not found with ID: 7/
    );
  });

  it("State_shows default proposal when no user proposals exist", async () => {
    const mockDefaultProposals = [
      {
        id: 1,
        projectId: 1,
        freelancerId: 1, // System user
        proposalText: "This is a default placeholder proposal",
        bidAmount: 800,
        estimatedDays: 30
      }
    ];
    
    fetch.mockResolvedValueOnce({ ok: true, json: async () => mockProject });
    fetch.mockResolvedValueOnce({ ok: true, json: async () => mockDefaultProposals });
    
    render(
      <MemoryRouter initialEntries={["/projects/1"]}>
        <Routes>
          <Route path="/projects/:projectId" element={<ProjectDetails />} />
        </Routes>
      </MemoryRouter>
    );
    
    await screen.findByText(/E-commerce Website Development/);
    expect(screen.getByText("Platform Demo")).toBeInTheDocument();
    expect(screen.getByText(/This is a default placeholder proposal/)).toBeInTheDocument();
    expect(screen.getByText(/Proposals \(0\)/)).toBeInTheDocument(); // Count excludes default
  });

  it("State_shows user proposals correctly", async () => {
    fetch.mockResolvedValueOnce({ ok: true, json: async () => mockProject });
    fetch.mockResolvedValueOnce({ ok: true, json: async () => mockProposals });
    
    render(
      <MemoryRouter initialEntries={["/projects/1"]}>
        <Routes>
          <Route path="/projects/:projectId" element={<ProjectDetails />} />
        </Routes>
      </MemoryRouter>
    );
    
    await screen.findByText(/E-commerce Website Development/);
    expect(screen.getByText(/Proposals \(1\)/)).toBeInTheDocument();
    expect(screen.getByText("Proposal #1")).toBeInTheDocument();
  });
});
