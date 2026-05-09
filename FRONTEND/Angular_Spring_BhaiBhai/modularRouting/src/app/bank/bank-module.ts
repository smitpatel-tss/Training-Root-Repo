import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { BankRoutingModule } from './bank-routing-module';
import { Dashboard } from './component/dashboard/dashboard';
import { Officerlist } from './component/officerlist/officerlist';


@NgModule({
  declarations: [
    Dashboard,
    Officerlist
  ],
  imports: [
    CommonModule,
    BankRoutingModule
  ]
})
export class BankModule { }
