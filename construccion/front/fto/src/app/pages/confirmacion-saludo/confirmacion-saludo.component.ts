import { Component, Input, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ConfirmacionSaludoService } from '../../services/confirmacion-saludo.services';
import { ButtonColor, ButtonSize } from '@es-iam/fwiam_ftcompbutton';
import { Saludos } from 'src/app/models/saludos.model';
import { Icon } from '@es-iam/fwiam_ftcompbase';
import { AlertType } from '@es-iam/fwiam_ftcompalert';



@Component({
  selector: 'app-confirmacion-saludo',
  templateUrl: './confirmacion-saludo.component.html',
  styleUrls: ['./confirmacion-saludo.component.scss'],
})
export class ConfirmacionSaludo implements OnInit {
  public readonly id = 'super-button';
  public readonly text = 'Volver';
  public readonly color: ButtonColor = ButtonColor.Primary;
  public readonly size: ButtonSize = ButtonSize.Medium;
  public readonly selected = true;

  public readonly type: AlertType = AlertType.Info;
  public readonly title = 'Info';
  public readonly message = 'El saludo se ha creado correctamente ';
  public readonly icon: Icon = Icon.InfoCircle;


  public listUsers: Saludos[] = [];
  saludo = {} as Saludos;

  constructor(
    private router: Router,
    private route: ActivatedRoute,
  ) {

  }

  ngOnInit(): void {}

  public handleButtonClick(ev: Event): void {
      this.router.navigate(['']);
  }
}
