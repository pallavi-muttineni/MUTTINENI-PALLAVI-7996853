console.log("Welcome to the Community Portal");

window.onload = function(){
    alert("Page fully loaded");
    renderEvents(events);
    fetchEventsAsync();
};

const portalName = "Local Community Event Portal";
const eventDate = "2026-06-20";
let availableSeats = 5;

console.log(`${portalName} - Date: ${eventDate} - Seats: ${availableSeats}`);
availableSeats--;

class Event{
    constructor(name,date,category,seats){
        this.name = name;
        this.date = date;
        this.category = category;
        this.seats = seats;
    }
}

Event.prototype.checkAvailability = function(){
    return this.seats > 0;
};

let events = [
    new Event("Music Night","2026-06-20","Music",5),
    new Event("Sports Meet","2026-06-25","Sports",3),
    new Event("Workshop","2026-07-01","Workshop",4),
    new Event("Old Event","2024-01-01","Music",2)
];

events.push(new Event("Baking Workshop","2026-07-10","Workshop",6));

function addEvent(name,date,category,seats){
    events.push(new Event(name,date,category,seats));
}

function registerUser(eventObj){
    try{
        if(eventObj.seats <= 0){
            throw "No seats available";
        }
        eventObj.seats--;
        console.log("Registered successfully");
    }
    catch(error){
        alert(error);
    }
}

function filterEventsByCategory(category,callback){
    let result = events.filter(e => e.category === category);
    callback(result);
}

function registrationCounter(){
    let count = 0;

    return function(){
        count++;
        return count;
    };
}

let musicRegistrationCount = registrationCounter();

function renderEvents(list = events){
    const container = document.querySelector("#eventsContainer");
    container.innerHTML = "";

    let today = new Date();

    list.forEach(event => {
        if(new Date(event.date) >= today && event.checkAvailability()){

            let card = document.createElement("div");
            card.className = "event-card";

            let {name,date,category,seats} = event;

            card.innerHTML = `
                <h3>${name}</h3>
                <p>Date: ${date}</p>
                <p>Category: ${category}</p>
                <p>Seats: ${seats}</p>
                <button onclick="registerForEvent('${name}')">Register</button>
                <button onclick="cancelRegistration('${name}')">Cancel</button>
            `;

            container.appendChild(card);
        }
    });
}

function registerForEvent(name){
    let eventObj = events.find(e => e.name === name);

    registerUser(eventObj);

    if(eventObj.category === "Music"){
        console.log("Music Registrations:", musicRegistrationCount());
    }

    renderEvents(events);
}

function cancelRegistration(name){
    let eventObj = events.find(e => e.name === name);
    eventObj.seats++;
    renderEvents(events);
}

document.querySelector("#categoryFilter").onchange = function(){
    let value = this.value;

    if(value === "All"){
        renderEvents(events);
    }
    else{
        let copiedEvents = [...events];
        let filtered = copiedEvents.filter(e => e.category === value);
        renderEvents(filtered);
    }
};

document.querySelector("#searchBox").addEventListener("keydown",function(){
    let searchText = this.value.toLowerCase();

    let result = events.filter(e =>
        e.name.toLowerCase().includes(searchText)
    );

    renderEvents(result);
});

document.querySelector("#registrationForm").addEventListener("submit",function(event){
    event.preventDefault();

    console.log("Form submission started");

    let name = this.elements["username"].value;
    let email = this.elements["email"].value;
    let selectedEvent = this.elements["event"].value;

    document.querySelector("#nameError").innerHTML = "";
    document.querySelector("#emailError").innerHTML = "";

    if(name === ""){
        document.querySelector("#nameError").innerHTML = "Name required";
        return;
    }

    if(email === ""){
        document.querySelector("#emailError").innerHTML = "Email required";
        return;
    }

    let userData = {
        name,
        email,
        selectedEvent
    };

    console.log("Fetch payload:", userData);

    setTimeout(function(){
        fetch("https://jsonplaceholder.typicode.com/posts",{
            method:"POST",
            headers:{
                "Content-Type":"application/json"
            },
            body:JSON.stringify(userData)
        })
        .then(response => response.json())
        .then(data => {
            document.querySelector("#message").innerHTML =
            "Registration submitted successfully";
            console.log(data);
        })
        .catch(error => {
            document.querySelector("#message").innerHTML =
            "Registration failed";
            console.log(error);
        });
    },1000);
});

function fetchEventsThen(){
    fetch("https://jsonplaceholder.typicode.com/posts")
    .then(response => response.json())
    .then(data => {
        console.log("Fetched with then:", data.slice(0,3));
    })
    .catch(error => console.log(error));
}

async function fetchEventsAsync(){
    document.querySelector("#loading").style.display = "block";

    try{
        let response = await fetch("https://jsonplaceholder.typicode.com/posts");
        let data = await response.json();
        console.log("Fetched with async await:", data.slice(0,3));
    }
    catch(error){
        console.log(error);
    }
    finally{
        document.querySelector("#loading").style.display = "none";
    }
}

let musicEvents = events.filter(e => e.category === "Music");
console.log("Music Events:", musicEvents);

let eventCards = events.map(e => `${e.category} on ${e.name}`);
console.log("Formatted Cards:", eventCards);

events.forEach(e => {
    console.log(Object.entries(e));
});

$("#registerBtn").click(function(){
    $("#eventsContainer").fadeOut(500).fadeIn(500);
});

function videoReady(){
    document.querySelector("#videoMessage").innerHTML =
    "Video ready to play";
}

console.log("React or Vue helps to build reusable UI components.");

fetchEventsThen();