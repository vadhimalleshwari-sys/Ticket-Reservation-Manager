
// Event information used by our website

const EVENTS = [

    {
        id: 1,
        name: "AI & Machine Learning Workshop",
        category: "Workshop",
        date: "18 January 2027",
        time: "10:00 AM",
        venue: "College Auditorium",
        price: 500,
        capacity: 60,
        description: "Learn the basics of Artificial Intelligence."
    },

    {
        id: 2,
        name: "Coding Competition",
        category: "Competition",
        date: "22 January 2027",
        time: "09:30 AM",
        venue: "Computer Lab",
        price: 300,
        capacity: 100,
        description: "Test your coding and problem-solving skills."
    },

    {
        id: 3,
        name: "Tech Fest 2027",
        category: "Fest",
        date: "5 February 2027",
        time: "09:00 AM",
        venue: "College Campus",
        price: 200,
        capacity: 150,
        description: "Enjoy technology, creativity and fun."
    }

];

// Get all saved bookings

function getBookings() {

    return JSON.parse(
        localStorage.getItem("eventBookings") || "[]"
    );

}


// Save bookings in browser storage

function saveBookings(bookings) {

    localStorage.setItem(
        "eventBookings",
        JSON.stringify(bookings)
    );

}


// Find an event using its ID

function getEvent(eventId) {

    return EVENTS.find(function(event) {
        return event.id === Number(eventId);
    });

}


