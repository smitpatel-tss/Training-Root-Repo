import { Component, signal } from '@angular/core';
import { NgForm } from '@angular/forms';
import { Student } from './core/models/student';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {
  students: Student[]=[];
  genders: string[] = ["Male", "Female","Aeroplane"];
  totalHobbies: string[]=["Playing Chess", "Listening Music", "Group Talks", "Reading Fiction"]
  hobbiesList: string[]=[];


  onSubmit(form: NgForm) {

    const newStudent: Student ={
      name: form.value.name,
    email : form.value.email,
    country : form.value.country,
    gender : form.value.gender,
     hobbiesList: this.hobbiesList.slice()
    }
    this.students.push(newStudent);
    console.log(this.students)
  }

  getValue(event: any){
    if(event.target.checked){
      this.hobbiesList.push(event.target.value);
    }else{
      this.hobbiesList=this.hobbiesList.filter((hobby)=> hobby!=event.target.value)
    }
  }
}
