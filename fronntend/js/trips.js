

// Get HTML elements

const eventList = document.getElementById("eventList");

const searchInput = document.getElementById("searchInput");

const categoryFilter = document.getElementById("categoryFilter");


// Display all events

function displayEvents() {

    // Get search text and selected category

    const searchText = searchInput.value.toLowerCase();

    const selectedCategory = categoryFilter.value;

    // Filter events

    const filteredEvents = EVENTS.filter(function(event) {

        const matchesName = event.name.toLowerCase().includes(searchText);

        const matchesCategory =
            selectedCategory === "all" ||
            event.category === selectedCategory;

        return matchesName && matchesCategory;

    });


    // Clear previous event cards

    eventList.innerHTML = "";


    // Display matching events

    if (filteredEvents.length === 0) {

        eventList.innerHTML =
            "<p class='no-events'>No events found!</p>";

        return;
    }


    filteredEvents.forEach(function(event) {

        const card = document.createElement("div");

        card.className = "event-card";

        card.innerHTML = `

            <span class="category">
                ${event.category}
            </span>

            <h3>${event.name}</h3>

            <p>📅 ${event.date}</p>

            <p>⏰ ${event.time}</p>

            <p>📍 ${event.venue}</p>

            <p>${event.description}</p>

            <div class="event-price">
                ₹${event.price}
            </div>

            <button onclick="bookEvent(${event.id})">
                Book Now
            </button>

        `;

        eventList.appendChild(card);

    });

}


// Search functionality

searchInput.addEventListener("input", displayEvents);


// Category filter functionality

categoryFilter.addEventListener("change", displayEvents);


// Book event

function bookEvent(eventId) {

    window.location.href =
        "bookings.html?event=" + eventId;

}


// Show events when page loads

displayEvents();
