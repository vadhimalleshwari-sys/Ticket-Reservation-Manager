
const params = new URLSearchParams(window.location.search);

const eventId = params.get("event");

const selectedEvent = document.getElementById("selectedEvent");

const bookingForm = document.getElementById("bookingForm");

const transportCheckbox = document.getElementById("transport");

const transportDetails = document.getElementById("transportDetails");

const confirmation = document.getElementById("confirmation");

const bookingList = document.getElementById("bookingList");

const event = eventId ? getEvent(eventId) : null;


// Display selected event

if (event) {

    selectedEvent.innerHTML = `
        <h2>${event.name}</h2>
        <p>📅 ${event.date}</p>
        <p>📍 ${event.venue}</p>
        <h3>Ticket Price: ₹${event.price}</h3>
    `;

    document.getElementById("totalPrice").textContent =
        "Total Amount: ₹" + event.price;

} else {

    document.getElementById("bookingSection").hidden = true;

}


// Transport checkbox

transportCheckbox.addEventListener("change", function() {

    transportDetails.hidden = !transportCheckbox.checked;

});


// Confirm booking

bookingForm.addEventListener("submit", function(e) {

    e.preventDefault();

    if (!event) return;

    const bookings = getBookings();

    const activeBookings = bookings.filter(function(b) {

        return b.eventId === event.id &&
               b.status === "Confirmed";

    });

    if (activeBookings.length >= event.capacity) {

        alert("Sorry! No seats are available.");

        return;

    }

    const pickup = document.getElementById("pickup").value.trim();

    const drop = document.getElementById("drop").value.trim();

    if (transportCheckbox.checked && (!pickup || !drop)) {

        alert("Please enter pickup and drop locations.");

        return;

    }

    const newBooking = {

        bookingId: "EVT" + Date.now(),

        eventId: event.id,

        eventName: event.name,

        name: document.getElementById("name").value.trim(),

        phone: document.getElementById("phone").value.trim(),

        email: document.getElementById("email").value.trim(),

        transport: transportCheckbox.checked,

        pickup: transportCheckbox.checked ? pickup : "",

        drop: transportCheckbox.checked ? drop : "",

        amount: event.price,

        paymentStatus: "Demo payment successful",

        refundStatus: "Not applicable",

        status: "Confirmed"

    };

    bookings.push(newBooking);

    saveBookings(bookings);

    confirmation.innerHTML = `
        <h2>🎉 Booking Successful!</h2>
        <p>Your Booking ID: ${newBooking.bookingId}</p>
        <p>Event: ${newBooking.eventName}</p>
    `;

    bookingForm.reset();

    transportDetails.hidden = true;

    displayBookings();

});


// Display all bookings

function displayBookings() {

    const bookings = getBookings();

    bookingList.innerHTML = "";

    if (bookings.length === 0) {

        bookingList.innerHTML = `
            <div class="empty-message">
                <h3>No bookings yet!</h3>
                <p>Explore events and reserve your ticket.</p>
                <a href="trips.html">Explore Events</a>
            </div>
        `;

        return;

    }

    bookings.slice().reverse().forEach(function(booking) {

        const card = document.createElement("div");

        card.className = "booking-item";

        card.innerHTML = `

            <span class="booking-status ${
                booking.status === "Cancelled"
                ? "cancelled-status" : ""
            }">
                ${booking.status}
            </span>

            <h3>${booking.eventName}</h3>

            <p>Booking ID: ${booking.bookingId}</p>

            <p>Name: ${booking.name}</p>

            <p>Phone: ${booking.phone}</p>

            <p>Ticket Price: ₹${booking.amount}</p>

            <p>Payment: ${booking.paymentStatus}</p>

            <p>Refund: ${booking.refundStatus || "Not applicable"}</p>

            <p>
                Transportation:
                ${booking.transport
                    ? booking.pickup + " → " + booking.drop
                    : "Not requested"}
            </p>

            ${
                booking.status === "Confirmed"
                ? `<button class="cancel-button"
                    onclick="cancelBooking('${booking.bookingId}')">
                    Cancel Booking
                   </button>`
                : ""
            }

        `;

        bookingList.appendChild(card);

    });

}


// Cancel booking

function cancelBooking(bookingId) {

    const answer = confirm(
        "Are you sure you want to cancel this booking?"
    );

    if (!answer) return;

    const bookings = getBookings();

    const booking = bookings.find(function(b) {

        return b.bookingId === bookingId;

    });

    if (booking) {

        booking.status = "Cancelled";

        booking.refundStatus = "Refund pending";

        saveBookings(bookings);

        alert("Booking cancelled successfully!");

        displayBookings();

    }

}


// Show bookings when page loads

displayBookings();
checkInStatus: "Not Checked In"