function submitData() {

    const data = {
        arrival_rate: document.getElementById("arrival_rate").value,
        green_time: document.getElementById("green_time").value,
        red_time: document.getElementById("red_time").value,
        simulationDuration: document.getElementById("simulationDuration").value,
        vehicles_Arrived: document.getElementById("vehicles_Arrived").value,
        vehicles_passed: document.getElementById("vehicles_passed").value,
        average_waiting_time: document.getElementById("average_waiting_time").value,
        max_queue_length: document.getElementById("max_queue_length").value
    };

    fetch("http://localhost:8080/flowsim/post", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(data)
    })
    .then(response => response.json())
    .then(result => {
        document.getElementById("response").textContent =
            JSON.stringify(result, null, 2);

        // ✅ CLEAR FORM AFTER SUBMIT
        clearForm();
    })
    .catch(() => {
        document.getElementById("response").textContent =
            "Error connecting to backend";
    });
}

// ✅ USED BY BOTH SUBMIT & RESET BUTTON
function clearForm() {
    document.querySelectorAll("input").forEach(input => {
        input.value = "";
    });
}
