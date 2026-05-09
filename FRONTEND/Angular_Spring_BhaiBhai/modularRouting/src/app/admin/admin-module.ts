import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { AdminRoutingModule } from './admin-routing-module';
import { Dashboard } from './component/dashboard/dashboard';
import { Banklist } from './component/banklist/banklist';
import { Clientlist } from './component/clientlist/clientlist';

import {MatButtonModule} from '@angular/material/button';



@NgModule({
  declarations: [
    Dashboard,
    Banklist,
    Clientlist
  ],
  imports: [
    CommonModule,
    AdminRoutingModule,
    MatButtonModule
  ]
})
export class AdminModule { }
