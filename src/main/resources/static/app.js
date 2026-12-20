const icons = {
  Build: "⌘",
  Engineering: "⌁",
  Productivity: "✧",
  Interaction: "◖",
  Integrations: "↗"
};

async function loadCapabilities() {
  const grid = document.querySelector("#capability-grid");
  const status = document.querySelector("#api-status");
  try {
    const response = await fetch("/api/capabilities");
    if (!response.ok) throw new Error("Capability service unavailable");
    const capabilities = await response.json();
    grid.innerHTML = capabilities.map(({ area, name, description, status: state }) => `
      <article class="capability-card">
        <div class="card-top"><span class="card-icon" aria-hidden="true">${icons[area] || "✳"}</span><span class="tag">${state}</span></div>
        <h3>${escapeHtml(name)}</h3>
        <p>${escapeHtml(description)}</p>
      </article>
    `).join("");
    document.querySelector("#capability-count").textContent = `${capabilities.length} capabilities`;
    status.textContent = "Service online";
  } catch {
    grid.innerHTML = '<div class="loading-card">The capability catalog is unavailable. Refresh to try again.</div>';
    document.querySelector("#capability-count").textContent = "Unavailable";
    status.textContent = "Service unavailable";
  }
}

function escapeHtml(value) {
  return String(value).replace(/[&<>"']/g, character => ({
    "&": "&amp;",
    "<": "&lt;",
    ">": "&gt;",
    '"': "&quot;",
    "'": "&#39;"
  })[character]);
}

loadCapabilities();
