const API_BASE = window.API_BASE || "http://localhost:8080/api";
const bookingForm = document.getElementById("bookingForm");
const message = document.getElementById("formMessage");

document.getElementById("bookNow").addEventListener("click", () => {
  document.getElementById("booking").scrollIntoView({ behavior: "smooth" });
});
document.getElementById("menuToggle").addEventListener("click", () => {
  document.getElementById("navLinks").classList.toggle("open");
});
document.getElementById("loginBtn").addEventListener("click", () => {
  const name = prompt("Enter your name to continue:");
  if (name && name.trim()) {
    sessionStorage.setItem("gaglesCustomer", name.trim());
    alert(`Welcome, ${name.trim()}!`);
  }
});
document.getElementById("logoutBtn").addEventListener("click", () => {
  sessionStorage.removeItem("gaglesCustomer");
  alert("You have been logged out.");
});

bookingForm.addEventListener("submit", async (event) => {
  event.preventDefault();
  message.textContent = "Submitting your booking...";
  const data = Object.fromEntries(new FormData(bookingForm).entries());
  data.productName = "GAGLES Black & Gold Glasses";
  data.price = 2500;
  try {
    const response = await fetch(`${API_BASE}/bookings`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(data)
    });
    const result = await response.json().catch(() => ({}));
    if (!response.ok) throw new Error(result.message || `Booking failed (${response.status})`);
    message.textContent = `Booking confirmed! Booking ID: ${result.id}`;
    bookingForm.reset();
  } catch (error) {
    message.textContent = `${error.message}. Check that the Spring Boot backend and MySQL are running.`;
  }
});
