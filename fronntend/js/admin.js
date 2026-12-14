
function loadAdminDashboard() {

    // Get all bookings from localStorage
    const bookings = getBookings();

    // Calculate booking counts
    const total = bookings.length;

    const confirmed = bookings.filter(
        booking => booking.status === "Confirmed"
    );

    const cancelled = bookings.filter(
        booking => booking.status === "Cancelled"
    );

    // Calculate demo revenue from confirmed bookings
    const revenue = confirmed.reduce(
        (sum, booking) => sum + Number(booking.amount || 0),
        0
    );

    // Display dashboard numbers
    document.getElementById("totalBookings").textContent = total;

    document.getElementById("confirmedBookings").textContent =
        confirmed.length;

    document.getElementById("cancelledBookings").textContent =
        cancelled.length;

    document.getElementById("totalRevenue").textContent =
        "₹" + revenue;

    // Create event-wise reports
    const eventReports = document.getElementById("eventReports");

    eventReports.replaceChildren();

    EVENTS.forEach(event => {

        const eventBookings = confirmed.filter(
            booking => Number(booking.eventId) === event.id
        );

        const eventRevenue = eventBookings.reduce(
            (sum, booking) => sum + Number(booking.amount || 0),
            0
        );

        const report = document.createElement("div");
        report.className = "report-item";

        const heading = document.createElement("h3");
        heading.textContent = event.name;

        const bookingInfo = document.createElement("p");
        bookingInfo.textContent =
            "Confirmed bookings: " + eventBookings.length +
            " / " + event.capacity;

        const revenueInfo = document.createElement("p");
        revenueInfo.textContent =
            "Demo revenue: ₹" + eventRevenue;

        report.append(heading, bookingInfo, revenueInfo);
        eventReports.appendChild(report);
    });

    // Display transportation requests
    const transportReports =
        document.getElementById("transportReports");

    transportReports.replaceChildren();

    const transportBookings = confirmed.filter(
        booking => booking.transport === true
    );

    if (transportBookings.length === 0) {
        const message = document.createElement("p");
        message.className = "report-empty";
        message.textContent = "No transportation requests yet.";

        transportReports.appendChild(message);
    } else {

        transportBookings.forEach(booking => {

            const item = document.createElement("div");
            item.className = "report-item";

            const name = document.createElement("h3");
            name.textContent = booking.name;

            const event = document.createElement("p");
            event.textContent = "Event: " + booking.eventName;

            const pickup = document.createElement("p");
            pickup.textContent = "Pickup: " + booking.pickup;

            const drop = document.createElement("p");
            drop.textContent = "Drop: " + booking.drop;

            item.append(name, event, pickup, drop);
            transportReports.appendChild(item);
        });
    }
}

// Load dashboard when page opens
loadAdminDashboard();
displayCheckIns();
function displayCheckIns() {

    const bookings = getBookings();

    const checkInReports =
        document.getElementById("checkInReports");

    checkInReports.replaceChildren();

    const confirmedBookings = bookings.filter(
        booking => booking.status === "Confirmed"
    );

    if (confirmedBookings.length === 0) {
        checkInReports.textContent = "No confirmed bookings available.";
        return;
    }

    confirmedBookings.forEach(booking => {

        const item = document.createElement("div");
        item.className = "report-item";

        const name = document.createElement("h3");
        name.textContent = booking.name;

        const event = document.createElement("p");
        event.textContent = "Event: " + booking.eventName;

        const reference = document.createElement("p");
        reference.textContent = "Booking ID: " + booking.bookingId;

        const status = document.createElement("p");
        status.textContent =
            "Attendance: " + (booking.checkInStatus || "Not Checked In");

        const button = document.createElement("button");
        button.className = "checkin-button";

        button.textContent =
            booking.checkInStatus === "Checked In"
                ? "Already Checked In"
                : "Mark as Checked In";

        button.disabled = booking.checkInStatus === "Checked In";

        button.addEventListener("click", function () {
            markCheckedIn(booking.bookingId);
        });

        item.append(name, event, reference, status, button);
        checkInReports.appendChild(item);
    });
}

function markCheckedIn(bookingId) {

    const bookings = getBookings();

    const booking = bookings.find(
        item => item.bookingId === bookingId
    );

    if (!booking || booking.status !== "Confirmed") {
        return;
    }

    booking.checkInStatus = "Checked In";

    saveBookings(bookings);

    displayCheckIns();

    alert("Attendee checked in successfully!");
}
