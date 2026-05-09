import { Component, ViewChild } from '@angular/core';
import { BankRegistrationService } from '../../../bank/service/bank-registration-service';

@Component({
  selector: 'app-banklist',
  standalone: false,
  templateUrl: './banklist.html',
  styleUrl: './banklist.css',
})
export class Banklist {
  @ViewChild('bankNameInput') bankNameInput: any;
  bankName: string = '';

  constructor(private bankService: BankRegistrationService) {}

  sendData() {
    this.bankService.sendData(this.bankNameInput.nativeElement.value);
  }

}
