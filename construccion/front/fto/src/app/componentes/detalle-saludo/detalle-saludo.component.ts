import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ButtonColor, ButtonSize } from '@es-iam/fwiam_ftcompbutton';
import { Observable } from 'rxjs';
import { Saludos } from 'src/app/models/saludos.model';
import { SaludosService } from '../../services/saludos.services';

@Component({
  selector: 'app-detalle-saludo',
  templateUrl: './detalle-saludo.component.html',
  styleUrls: ['./detalle-saludo.component.scss'],
})
export class DetalleSaludoComponent implements OnInit {
  public readonly id = 'super-button';
  public readonly text = 'Volver';
  public readonly color: ButtonColor = ButtonColor.Primary;
  public readonly size: ButtonSize = ButtonSize.Medium;
  public readonly selected = true;
  public idSaludo: any;
  public detalle = {} as Saludos;
  constructor(
    private route: ActivatedRoute,
    private saludoService: SaludosService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.idSaludo = this.route.snapshot.paramMap.get('id');
    console.log('idSaludo');
    console.log(this.route.snapshot.paramMap.get('id'));
    this.getSaludo();
  }

  getSaludo() {
    this.subscribeToResponse(this.saludoService.getSaludo(this.idSaludo));
  }

  protected subscribeToResponse(result: Observable<Saludos>): void {
    result.subscribe(
      (res: Saludos) => this.onSuccess(res),
      (res: any) => this.onError(res)
    );
  }
  protected onSuccess(resultado: Saludos) {
    this.detalle = resultado;
    console.log('this.detalle');
    console.log(this.detalle);
  }

  protected onError(error: any) {
    console.log(error);
  }

  public handleButtonClick(ev: Event): void {
    this.router.navigate(['']);
  }
}
