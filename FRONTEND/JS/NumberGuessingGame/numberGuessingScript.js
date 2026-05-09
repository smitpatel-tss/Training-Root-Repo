const n = parseInt(prompt("Enter number of Box you want", 10))

const ans = Math.floor(Math.random() * n) + 1;
const bodyRef = document.body
let trials = Math.max(Math.floor(Math.log2(n)),1);

let div = document.getElementById("container")
let div1 = document.getElementById("result")

for (let i = 1; i <= n; i++) {
    const box = document.createElement("button");
    box.textContent = i;

    box.onclick = () => {
        if (trials <= 0) {
            div1.textContent = "You Lose :)";
            return;
        }

        trials--;

        if (i === ans) {
            div1.textContent = "You Win!"

            setTimeout(() => {
                location.reload();
            }, 3000);
            return;

        } else {
            if (i > ans) {
                div1.textContent = "Number is Lesser"

            } else {
                div1.textContent = "Number is Greater"
            }
        }

        if (trials === 0 && i !== ans) {
            div1.textContent = "You Lose :)";

            setTimeout(() => {
                location.reload();
            }, 3000);
        }

    }
    div.appendChild(box)
}
