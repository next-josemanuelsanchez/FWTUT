import { take } from 'rxjs/operators';
import { Component, OnInit, OnDestroy } from '@angular/core';
import { Subscription, Observable } from 'rxjs';
import { FtcompseguridadService } from '@es-iam/fwiam_ftcompseguridad';
import { HttpClient, HttpHeaders } from '@angular/common/http';

@Component({
  selector: 'app-layout',
  templateUrl: './layout.component.html',
  styleUrls: ['./layout.component.scss'],
})
export class LayoutComponent implements OnInit, OnDestroy {
  subscription: Subscription = new Subscription();
  public loggedIn = false;
  public apellidos = '';
  public nombre = '';
  constructor(private ftcompseguridadService: FtcompseguridadService) {}
  ngOnInit(): void {
    this.subscription = this.ftcompseguridadService
      .onLogin()
      .subscribe((result) => {
        if (result) {
          this.apellidos = this.ftcompseguridadService.getIdentityClaims()['apellido1'] + " "+this.ftcompseguridadService.getIdentityClaims()['apellido2'];
          this.nombre = this.ftcompseguridadService.getIdentityClaims()['nombre'];
          this.loggedIn = true;
        } else {
          //Error en el proceso de login
          //this.router.navigate(['']);
        }
      });
  }


  onLogout(event){
   this.loggedIn = false;
   this.ftcompseguridadService.logout();
  }

  ngOnDestroy(): void {
    this.subscription?.unsubscribe();
  }
}
