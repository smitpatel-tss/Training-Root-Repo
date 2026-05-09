// alert("Semi Column is Optional");
// console.log("Frontend...");
// // console.log(age);


// var age="ummar"

// console.log(age)
// var age=12
// console.log(typeof(age))

// const str="Te Karelu kaam JS ma ?"

// console.log(`Darshit ask to Neel   ${str}`);

// let players=['smit',"katappa",12]

// console.log(players)
// console.log(players[1])


// function isPrime1(num){
//     if(num<=1){
//         return false;
//     }
//     for(i=2;i<num;i++){
//         if(num%i == 0){
//             return false;
//         }
//     }
//     return true;
// }

// isPrime2=function(num){
//     if(num<=1){
//         return false;
//     }
//     for(i=2;i<num;i++){
//         if(num%i == 0){
//             return false;
//         }
//     }
//     return true;
// }

// isPrime3=(num)=>{
//     if(num<=1){
//         return false;
//     }
//     for(i=2;i<num;i++){
//         if(num%i == 0){
//             return false;
//         }
//     }
//     return true;
// }

// // console.log(isPrime1(12))
// // console.log(isPrime2(11))
// // console.log(isPrime3(-20))

// myFun=(anotherOne)=>{
//     console.log(anotherOne);

//     // console.log(anotherOne(anotherOne));
    
// }

// // myFun(isPrime1(10))

// balaks=['Rahul','Neel']

// // balaks.forEach(element => {
// //     console.log(element)
// // });

// let obj={
//     name:"smit",
//     location:'spain',
//     10:"messi",
//     ["100"]:"array",
//     fun:function(){
//         console.log(this.location)
//         console.log(this[10])
//         // console.log(obj.10)
//     },
//     fun2:()=>{
//         console.log(this.location)
//     },
//     blog:[{
//         name:"java",
//         likes:50,
//         dislikes:20
//     },
//     {
//         name:"python",
//         likes:51
//     }
// ]
// }

// console.log(obj)

// key=10

// console.log(obj[key])

// obj.fun2()

// function printer(user){
//     blogs=user.blog

//     blogs.forEach(element => {
//         console.log(element.name,element.dislikes)
//     });
// }

// const display=(password)=>{
//     setTimeout(()=>{
//         console.log("do not show your ",password)
//     },3000)
// }

// const login=(userName,password,callback)=>{
//     setTimeout(()=>{
//         callback(userName)
//         display(password)
//     },3000)
// }



// login("smit","password123",(userName)=>{
//     console.log(userName)
// })

const seq= new Promise((resolve,reject)=>{
    let marks=80
    if(marks>50){
        resolve("TSS")
    }else{
        reject("Amazon")
    }
})

seq.then((company)=>{
console.log("Happy to Get Job in",company);
}).catch((company)=>{
console.log("One day i'll get job in TSS.. currently got in",company);

})


//Promises
function login(username, password) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(username);
        }, 2000);
    });
}

function getVideos(username) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(["video1", "video2", "video3"]);
        }, 5000);
    });
}

function getActor(video) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve("Akshay Kumar");
        }, 3000);
    });   
}

login("smit","patel123")
.then((username) => {
    console.log(username);
    return getVideos(username);
})
.then((videos) => {
    console.log(videos);
    return getActor(videos[0]);
})
.then((actor) => {
    console.log(actor);
})
.catch((err) => {
    console.log(err);
});

// Async/Await
function login(username, password) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(username);
        }, 2000);
    });
}

function getVideos(username) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(["video1", "video2", "video3"]);
        }, 5000);
    });
}

function getActor(video) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve("Akshay Kumar");
        }, 3000);
    });
}

async function display() {
    try {
        const username = await login("tanmay","tanmay123");
        console.log(username);
        const videos = await getVideos(username);
        console.log(videos);
        const actor = await getActor(videos[0]);
        console.log(actor);
    } catch (err) {
        console.log(err);
    }  
}

display();