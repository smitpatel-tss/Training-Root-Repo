const bodyRef=document.querySelector("body")

const header1=document.createElement("h2")
header1.textContent="Players of Our IPL TEAM: "
bodyRef.appendChild(header1)

const players=["Dave","Chhatbar","Patel","Jotangia","Dadhaniya","Kulkarni (c)","Palleri (vc)","Dhaduk","Chhantbar","Sindhav (wc)","Chavda"]
const ulRef=document.createElement("ul")

players.forEach((player)=>{
    const newLi=document.createElement("li")
    newLi.textContent=player
    ulRef.appendChild(newLi)
})

bodyRef.appendChild(ulRef)

const h2=document.createElement("h2")
h2.innerText="Support Staff: "
bodyRef.appendChild(h2)

let studentsList=[
    {
        id:101,
        firstName:"Jayesh",
        lastName:"Vichare",
        email:"jayesh@gmail.com"
    },
    {
        id:102,
        firstName:"Nitin",
        lastName:"Shinde",
        email:"nitin@gmail.com"
    },
    {
        id:103,
        firstName:"Rupesh",
        lastName:"Singh",
        email:"rupesh@gmail.com"
    },
    {
        id:104,
        firstName:"Yogi",
        lastName:"Maurya",
        email:"yogi@gmail.com"
    },
    {
        id:105,
        firstName:"Mayur",
        lastName:"Patil",
        email:"mayur@gmail.com"
    }
];

const columns=Object.keys(studentsList[0])

const table = document.createElement("table");

const headerRow=document.createElement("tr")

columns.forEach(col=>{
    const th=document.createElement("th")
    th.textContent=col
    headerRow.appendChild(th)
})

table.appendChild(headerRow)

studentsList.forEach(studentObj=>{
    const row=document.createElement("tr");

    columns.forEach(col=>{
        const element=document.createElement("td")
        element.textContent=studentObj[col]
        row.appendChild(element)
    })
    table.appendChild(row)
})

bodyRef.appendChild(table)