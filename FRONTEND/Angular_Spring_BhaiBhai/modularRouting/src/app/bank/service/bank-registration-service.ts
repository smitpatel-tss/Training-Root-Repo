import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class BankRegistrationService {
  sendData(data: string){
    localStorage.setItem("bankName", data);
  }
}
