import { Component } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  standalone: false,
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard {
bankName: string = '';

ngOnInit(){
  this.bankName = localStorage.getItem("bankName")!; 
}
}
