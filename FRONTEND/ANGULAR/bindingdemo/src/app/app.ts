import { Component, signal } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {
  // protected readonly title = signal('bindingdemo');
  name="Shakuni"
  str=""
  image="/Screenshot 2026-02-17 102629.png"
  changeEvent(event:any){
  this.str=event.target.value
}

products=[
  {id:1,name:"Watch",color:"Black",price:250,available:"Available",image:"/watch.png"},
  {id:2,name:"Mobile",color:"Blue",price:500,available:"Available",image:"/mobile.png"},
  {id:3,name:"Refrigerator",color:"Gray",price:3000,available:"Not Available",image:"/frige.png"},
  {id:4,name:"Television",color:"White",price:4000,available:"Available",image:"/tv.png"},
]
}

let name: string ="Aman";
enum Gender{
  Male, Female
}

let myGender=Gender.Male;