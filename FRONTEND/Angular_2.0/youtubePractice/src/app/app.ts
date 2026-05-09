import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  count=0

  counter(num:number){
    if(num===1){
      this.count+=1;
    }else if(num==-1){
      this.count-=1;
    }else if(num==0){
      this.count=0;
    }
  }

  eventHandler(event: Event){
    console.log("function called", event.type);
    console.log("value", (event.target as HTMLInputElement).value)
  }

}
