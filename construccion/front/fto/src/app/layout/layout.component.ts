import { FtcompseguridadService } from '@es-iam/fwiam_ftcompseguridad';
import { Subscription } from 'rxjs';
import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-layout',
  templateUrl: './layout.component.html',
  styleUrls: ['./layout.component.scss'],
})
export class LayoutComponent implements OnInit {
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
          this.loggedIn = true;
          this.ftcompseguridadService.getIdentityClaims()['sub'];
          this.ftcompseguridadService.getIdentityClaims()['groups'];
          this.ftcompseguridadService.getIdentityClaims()['dni'];
          this.ftcompseguridadService.getIdentityClaims()['email'];
          this.apellidos = this.ftcompseguridadService.getIdentityClaims()['family_name'];
          this.nombre = this.ftcompseguridadService.getIdentityClaims()['given_name'];
          this.ftcompseguridadService.getIdentityClaims()['userid'];
          this.ftcompseguridadService.getIdentityClaims()['phone_number'];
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
