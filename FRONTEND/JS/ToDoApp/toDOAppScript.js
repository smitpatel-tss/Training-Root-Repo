let currentTasks = []

const bodyRef = document.body

function addTask() {
    const inputEl = document.getElementById("taskInput")
    const text = inputEl.value.trim();

    if (text === "") return;
    currentTasks.push({
        id: Date.now(),
        text: text,
        completed: false
    });



    inputEl.value = "";
    displayTask();
}

function displayTask() {


    const activeDiv = document.getElementById("activeTasks");
    const completedDiv = document.getElementById("completedTasks");

    activeDiv.innerHTML = "";
    completedDiv.innerHTML = "";

    currentTasks.forEach(task => {
        const container = document.createElement("div")

        const textE1 = document.createElement("span");
        textE1.innerText = task.text;

        const completeBtn = document.createElement("button");
        completeBtn.innerText = "Completed";

        const deleteBtn = document.createElement("button");
        deleteBtn.innerText = "Remove";

        completeBtn.onclick = function () {
            task.completed = true;
            displayTask();
        };

        deleteBtn.onclick = function () {
            currentTasks = currentTasks.filter(t => t.id !== task.id);
            displayTask();
        };

        if (task.completed) {
            container.appendChild(textE1);
            container.appendChild(deleteBtn);

            completedDiv.appendChild(container);

        } else {
            container.appendChild(textE1);
            container.appendChild(completeBtn);
            container.appendChild(deleteBtn);

            activeDiv.appendChild(container);
        }

        if (task.completed) {
            completedDiv.appendChild(container);
        } else {
            activeDiv.appendChild(container);
        }
    })

    // const oldTasks = document.querySelectorAll(".task");
    // oldTasks.forEach(el => el.remove());

    // const task1 = document.createElement("h2")
    // task1.innerText = task
    // bodyRef.appendChild(task1)

    // currentTasks.forEach(task=>{
    // const task1=document.createElement("h2")
    // task1.innerText=task
    // bodyRef.appendChild(task1)
    // })
}

// https://teams.microsoft.com/meet/49384022269203?p=W9OSL1vaJusPwBMutX