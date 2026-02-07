import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { LoginComponent } from './login/login.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { CreationProjetComponent } from './creation-projet/creation-projet.component';
import { ReunionCreationComponent } from './reunion-creation/reunion-creation.component';
import { DocumentsCreationComponent } from './documents-creation/documents-creation.component';
import { TacheCreationComponent } from './tache-creation/tache-creation.component';

@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    DashboardComponent,
    CreationProjetComponent,
    ReunionCreationComponent,
    DocumentsCreationComponent,
    TacheCreationComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
