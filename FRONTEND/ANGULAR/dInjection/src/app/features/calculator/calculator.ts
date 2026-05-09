import { Component, ElementRef, inject } from '@angular/core';
import { Calculate } from '../../core/calculate';


@Component({
  selector: 'app-calculator',
  standalone: false,
  templateUrl: './calculator.html',
  styleUrl: './calculator.css',
})
export class Calculator {
  constructor(private calculatorObj: Calculate) { }
  // private calculatorObj2=inject(Calculate)


  num1!: number;
  num2!: number;
  ans!: number;

  onSubmit() {
    // console.log(this.calculatorObj.add(this.num1,this.num2))
    this.ans = this.calculatorObj.add(this.num1, this.num2);
  }

}
