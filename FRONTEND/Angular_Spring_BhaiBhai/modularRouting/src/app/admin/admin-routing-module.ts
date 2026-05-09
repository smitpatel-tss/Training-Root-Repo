import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Dashboard } from './component/dashboard/dashboard';
import { Clientlist } from './component/clientlist/clientlist';
import { Banklist } from './component/banklist/banklist';


const routes: Routes = [
  {path:"", component:Dashboard,
  children:[{path:"banklist", component:Banklist},
  {path:"clientlist", component:Clientlist}
]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class AdminRoutingModule { }
