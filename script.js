/**
 * Smart Parking System - Frontend
 * Mirrors the Java backend logic in JavaScript
 */

// ====================================
// DATA MODELS (Mirror Java Classes)
// ====================================

class Vehicle {
  constructor(vehicleNumber, vehicleType) {
    this.vehicleNumber = vehicleNumber;
    this.vehicleType = vehicleType;
    this.entryTime = new Date();
    this.exitTime = null;
    this.slotIndex = null;
  }

  isValidVehicleNumber(number) {
    // Pattern: AA-00-AA-0000
    const pattern = /^[A-Z]{2}-\d{2}-[A-Z]{2}-\d{4}$/;
    return pattern.test(number);
  }

  getHourlyRate() {
    const rates = {
      CAR: 50,
      BIKE: 20,
      TRUCK: 100,
    };
    return rates[this.vehicleType] || 0;
  }

  getParkingDurationMinutes() {
    if (!this.exitTime) return 0;
    return Math.floor((this.exitTime - this.entryTime) / (1000 * 60));
  }

  getParkingDurationHours() {
    const minutes = this.getParkingDurationMinutes();
    // If minutes is 0 (instant exit), Math.ceil makes it 0. 
    // We force it to 1 so the receipt shows at least 1 hour.
    const hours = Math.ceil(minutes / 60);
    return hours === 0 ? 1 : hours; 
}
}

class ParkingLot {
  constructor(totalSlots = 10) {
    this.totalSlots = totalSlots;
    this.slots = Array.from({ length: totalSlots }, (_, i) => ({
      slotNumber: i + 1,
      isOccupied: false,
      occupiedBy: null,
    }));
  }

  findAvailableSlot() {
    return this.slots.findIndex((slot) => !slot.isOccupied);
  }

  bookVehicle(vehicle) {
    const slotIndex = this.findAvailableSlot();
    if (slotIndex === -1) {
      throw new Error("Parking lot is full!");
    }
    this.slots[slotIndex].isOccupied = true;
    this.slots[slotIndex].occupiedBy = vehicle;
    vehicle.slotIndex = slotIndex;
    return slotIndex;
  }

  exitVehicle(slotIndex) {
    if (slotIndex < 0 || slotIndex >= this.totalSlots) {
      throw new Error("Invalid slot index");
    }
    const vehicle = this.slots[slotIndex].occupiedBy;
    this.slots[slotIndex].isOccupied = false;
    this.slots[slotIndex].occupiedBy = null;
    return vehicle;
  }

  getOccupiedCount() {
    return this.slots.filter((slot) => slot.isOccupied).length;
  }

  getAvailableCount() {
    return this.totalSlots - this.getOccupiedCount();
  }
}

class PricingStrategy {
  calculateFee(vehicle) {
    throw new Error("Must implement calculateFee");
  }
}

class HourlyPricing extends PricingStrategy {
  calculateFee(vehicle) {
    const durationHours = vehicle.getParkingDurationHours();
    return durationHours * vehicle.getHourlyRate();
  }
}

class NightPricing extends PricingStrategy {
  constructor() {
    super();
    this.NIGHT_START_HOUR = 22; // 10 PM
    this.NIGHT_END_HOUR = 6; // 6 AM
    this.NIGHT_DISCOUNT = 0.5; // 50% discount
  }

  isNightTime(hour) {
    return hour >= this.NIGHT_START_HOUR || hour < this.NIGHT_END_HOUR;
  }

  calculateFee(vehicle) {
    const durationHours = vehicle.getParkingDurationHours();
    let baseRate = vehicle.getHourlyRate();

    const exitHour = vehicle.exitTime.getHours();
    if (this.isNightTime(exitHour)) {
      baseRate = baseRate * this.NIGHT_DISCOUNT;
    }

    return durationHours * baseRate;
  }
}

class ParkingManager {
  constructor(parkingLot, pricingStrategy) {
    this.parkingLot = parkingLot;
    this.pricingStrategy = pricingStrategy;
  }

  bookVehicle(vehicle) {
    const slotIndex = this.parkingLot.bookVehicle(vehicle);
    return slotIndex;
  }

  exitVehicle(slotIndex) {
    const vehicle = this.parkingLot.exitVehicle(slotIndex);
    vehicle.exitTime = new Date();
    const fee = this.pricingStrategy.calculateFee(vehicle);
    return { vehicle, fee };
  }

  setPricingStrategy(newStrategy) {
    this.pricingStrategy = newStrategy;
  }
}

// ====================================
// GLOBAL APPLICATION STATE
// ====================================

const parkingLot = new ParkingLot(10);
const pricingStrategy = new HourlyPricing();
const parkingManager = new ParkingManager(parkingLot, pricingStrategy);

// ====================================
// DOM ELEMENTS
// ====================================

const parkingGrid = document.getElementById("parkingGrid");
const bookingForm = document.getElementById("bookingForm");
const vehicleTypeSelect = document.getElementById("vehicleType");
const vehicleNumberInput = document.getElementById("vehicleNumber");
const bookingMessage = document.getElementById("bookingMessage");

const exitModal = document.getElementById("exitModal");
const receiptModal = document.getElementById("receiptModal");
const exitDetails = document.getElementById("exitDetails");
const receiptDetails = document.getElementById("receiptDetails");
const confirmExitBtn = document.getElementById("confirmExitBtn");
const cancelExitBtn = document.getElementById("cancelExitBtn");
const closeReceiptBtn = document.getElementById("closeReceiptBtn");
const closeButtons = document.querySelectorAll(".close");

const notification = document.getElementById("notification");
const totalSlotsEl = document.getElementById("totalSlots");
const occupiedCountEl = document.getElementById("occupiedCount");
const availableCountEl = document.getElementById("availableCount");
const progressFill = document.getElementById("progressFill");

let vehicleToExit = null;

// ====================================
// INITIALIZATION
// ====================================

document.addEventListener("DOMContentLoaded", () => {
  renderParkingGrid();
  updateStats();
});

// ====================================
// PARKING GRID RENDERING
// ====================================

function renderParkingGrid() {
  parkingGrid.innerHTML = "";

  parkingLot.slots.forEach((slot, index) => {
    const slotEl = document.createElement("div");
    slotEl.className = `parking-slot ${slot.isOccupied ? "occupied" : "available"}`;
    slotEl.dataset.slotIndex = index;

    const slotNumber = document.createElement("div");
    slotNumber.className = "slot-number";
    slotNumber.textContent = slot.slotNumber;

    const slotType = document.createElement("div");
    slotType.className = "slot-type";
    slotType.textContent = slot.isOccupied
      ? slot.occupiedBy.vehicleType
      : "AVAILABLE";

    slotEl.appendChild(slotNumber);
    slotEl.appendChild(slotType);

    if (slot.isOccupied) {
      const slotVehicle = document.createElement("div");
      slotVehicle.className = "slot-vehicle";
      slotVehicle.textContent = slot.occupiedBy.vehicleNumber;
      slotEl.appendChild(slotVehicle);
    }

    slotEl.addEventListener("click", () => handleSlotClick(index));
    parkingGrid.appendChild(slotEl);
  });
}

// ====================================
// EVENT HANDLERS
// ====================================

bookingForm.addEventListener("submit", (e) => {
  e.preventDefault();
  handleBooking();
});

function handleBooking() {
    const vehicleType = vehicleTypeSelect.value.trim();
    const vehicleNumber = vehicleNumberInput.value.trim().toUpperCase();

    // Clear previous message
    bookingMessage.classList.add("hidden");

    // 1. Basic check for empty fields
    if (!vehicleType || !vehicleNumber) {
        showMessage(bookingMessage, "Please fill in all fields", "error");
        return;
    }

    // 2. THE FIX: Combine Pattern and Length validation
    // The regex below already ensures exactly 14 characters in AA-00-AA-0000 format
    const formatPattern = /^[A-Z]{2}-\d{2}-[A-Z]{2}-\d{4}$/;

    if (!formatPattern.test(vehicleNumber)) {
        showMessage(
            bookingMessage,
            "✗ Invalid format. Use: AA-00-AA-0000 (14 characters)",
            "error"
        );
        vehicleNumberInput.focus();
        return; 
    }

    // 3. Proceed to book if validation passes
    try {
        const vehicle = new Vehicle(vehicleNumber, vehicleType);
        const slotIndex = parkingManager.bookVehicle(vehicle);

        showNotification(`✓ ${vehicleType} booked in Slot ${slotIndex + 1}`, "success");
        showMessage(bookingMessage, `✓ Vehicle booked in Slot ${slotIndex + 1}!`, "success");

        bookingForm.reset();
        
        // Reset the hint text color/message
        const hint = document.getElementById("vehicleNumberHint");
        hint.style.color = "";
        hint.textContent = "Format: AA-00-AA-0000 (e.g., AB-12-CD-1234)";

        renderParkingGrid();
        updateStats();
    } catch (error) {
        showMessage(bookingMessage, error.message, "error");
        showNotification(error.message, "error");
    }
}
function handleSlotClick(slotIndex) {
  const slot = parkingLot.slots[slotIndex];

  if (!slot.isOccupied) {
    showNotification("This slot is available", "info");
    return;
  }

  vehicleToExit = slotIndex;
  displayExitModal(slotIndex);
}

function displayExitModal(slotIndex) {
  const slot = parkingLot.slots[slotIndex];
  const vehicle = slot.occupiedBy;

  const durationMinutes = vehicle.getParkingDurationMinutes();
  const durationHours = vehicle.getParkingDurationHours();

  let detailsHTML = `
        <div class="detail-row">
            <span>Vehicle Number:</span>
            <span>${vehicle.vehicleNumber}</span>
        </div>
        <div class="detail-row">
            <span>Vehicle Type:</span>
            <span>${vehicle.vehicleType}</span>
        </div>
        <div class="detail-row">
            <span>Entry Time:</span>
            <span>${formatTime(vehicle.entryTime)}</span>
        </div>
        <div class="detail-row">
            <span>Duration:</span>
            <span>${durationMinutes} minutes (${durationHours} hour${durationHours > 1 ? "s" : ""})</span>
        </div>
        <div class="detail-row">
            <span>Parking Rate:</span>
            <span>₹${vehicle.getHourlyRate()}/hour</span>
        </div>
    `;

  exitDetails.innerHTML = detailsHTML;
  exitModal.classList.remove("hidden");
}

confirmExitBtn.addEventListener("click", () => {
  if (vehicleToExit === null) return;

  try {
    const { vehicle, fee } = parkingManager.exitVehicle(vehicleToExit);

    exitModal.classList.add("hidden");
    displayReceiptModal(vehicle, fee);

    renderParkingGrid();
    updateStats();

    showNotification(`✓ Vehicle exited. Fee: ₹${fee.toFixed(2)}`, "success");
  } catch (error) {
    showNotification(error.message, "error");
  }

  vehicleToExit = null;
});

cancelExitBtn.addEventListener("click", () => {
  exitModal.classList.add("hidden");
  vehicleToExit = null;
});

function displayReceiptModal(vehicle, fee) {
    // We recalculate or use the fee passed from the manager
    const durationHours = vehicle.getParkingDurationHours(); 
    const hourlyRate = vehicle.getHourlyRate();
    const finalFee = fee > 0 ? fee : (durationHours * hourlyRate);

    let receiptHTML = `
        <div class="detail-row"><span>Vehicle:</span> <span>${vehicle.vehicleNumber}</span></div>
        <div class="detail-row"><span>Type:</span> <span>${vehicle.vehicleType}</span></div>
        <div class="detail-row"><span>Duration:</span> <span>${durationHours} hr</span></div>
        <div class="detail-row"><span>Rate:</span> <span>₹${hourlyRate}/hr</span></div>
        <div class="detail-row" style="border-top: 2px solid #eee; margin-top: 10px; font-weight: bold;">
            <span>Total Fee:</span> <span>₹${finalFee.toFixed(2)}</span>
        </div>
    `;

    document.getElementById("receiptDetails").innerHTML = receiptHTML;
    document.getElementById("receiptModal").classList.remove("hidden");
}
closeReceiptBtn.addEventListener("click", () => {
  receiptModal.classList.add("hidden");
});

// Close modals on close button click
closeButtons.forEach((btn) => {
  btn.addEventListener("click", (e) => {
    const modal = e.target.closest(".modal");
    if (modal) {
      modal.classList.add("hidden");
    }
  });
});

// Close modals on background click
window.addEventListener("click", (e) => {
  if (e.target === exitModal) {
    exitModal.classList.add("hidden");
  }
  if (e.target === receiptModal) {
    receiptModal.classList.add("hidden");
  }
});

// ====================================
// UTILITY FUNCTIONS
// ====================================

function updateStats() {
  const occupied = parkingLot.getOccupiedCount();
  const available = parkingLot.getAvailableCount();
  const total = parkingLot.totalSlots;
  const occupancyPercent = (occupied / total) * 100;

  totalSlotsEl.textContent = total;
  occupiedCountEl.textContent = occupied;
  availableCountEl.textContent = available;
  progressFill.style.width = occupancyPercent + "%";
}

function showMessage(element, message, type) {
  element.textContent = message;
  element.className = `message ${type}`;
  element.classList.remove("hidden");

  if (type === "success") {
    setTimeout(() => {
      element.classList.add("hidden");
    }, 3000);
  }
}

function showNotification(message, type = "success") {
  notification.textContent = message;
  notification.className = `notification ${type}`;
  notification.classList.remove("hidden");

  setTimeout(() => {
    notification.classList.add("hidden");
  }, 3000);
}

function formatTime(date) {
  const hours = String(date.getHours()).padStart(2, "0");
  const minutes = String(date.getMinutes()).padStart(2, "0");
  const seconds = String(date.getSeconds()).padStart(2, "0");
  const day = String(date.getDate()).padStart(2, "0");
  const month = String(date.getMonth() + 1).padStart(2, "0");
  const year = date.getFullYear();

  return `${day}/${month}/${year} ${hours}:${minutes}:${seconds}`;
}

// ====================================
// INPUT VALIDATION
// ====================================

vehicleNumberInput.addEventListener("input", (e) => {
  let value = e.target.value.toUpperCase();
  const hint = document.getElementById("vehicleNumberHint");

  // Only allow letters, digits, and dash
  value = value.replace(/[^A-Z0-9-]/g, "");

  // Strict auto-format: AA-00-AA-0000
  let formatted = "";
  let letterCount1 = 0;
  let digitCount1 = 0;
  let letterCount2 = 0;
  let digitCount2 = 0;

  for (let char of value) {
    if (char === "-") continue; // Skip dashes, we'll add them

    // Section 1: First 2 uppercase letters
    if (letterCount1 < 2 && /[A-Z]/.test(char)) {
      formatted += char;
      letterCount1++;
      if (letterCount1 === 2) formatted += "-";
    }
    // Section 2: Next 2 digits
    else if (letterCount1 === 2 && digitCount1 < 2 && /[0-9]/.test(char)) {
      formatted += char;
      digitCount1++;
      if (digitCount1 === 2) formatted += "-";
    }
    // Section 3: Next 2 uppercase letters
    else if (
      letterCount1 === 2 &&
      digitCount1 === 2 &&
      letterCount2 < 2 &&
      /[A-Z]/.test(char)
    ) {
      formatted += char;
      letterCount2++;
      if (letterCount2 === 2) formatted += "-";
    }
    // Section 4: Last 4 digits
    else if (
      letterCount1 === 2 &&
      digitCount1 === 2 &&
      letterCount2 === 2 &&
      digitCount2 < 4 &&
      /[0-9]/.test(char)
    ) {
      formatted += char;
      digitCount2++;
    }
  }

  e.target.value = formatted;

  // Real-time visual feedback
  const isValid = /^[A-Z]{2}-\d{2}-[A-Z]{2}-\d{4}$/.test(formatted);
  if (formatted.length > 0) {
    if (isValid) {
      hint.style.color = "#10b981";
      hint.textContent = "✓ Valid format";
    } else {
      hint.style.color = "#f59e0b";
      hint.textContent = `Typing format: AA-00-AA-0000 (${formatted.length}/14 chars)`;
    }
  } else {
    hint.style.color = "";
    hint.textContent = "Format: AA-00-AA-0000 (e.g., AB-12-CD-1234)";
  }
});

// Validate on blur (when user leaves the field)
vehicleNumberInput.addEventListener("blur", (e) => {
  const pattern = /^[A-Z]{2}-\d{2}-[A-Z]{2}-\d{4}$/;
  const hint = document.getElementById("vehicleNumberHint");

  if (e.target.value && !pattern.test(e.target.value)) {
    hint.style.color = "#ef4444";
    hint.textContent = "✗ Invalid format. Use: AA-00-AA-0000";
  }
});
