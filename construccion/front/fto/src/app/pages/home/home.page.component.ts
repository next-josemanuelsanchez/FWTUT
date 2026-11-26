import { ModalBasicComponent } from './../../componentes/modal-basic/modal-basic.component';
import { Saludos } from './../../models/saludos.model';
import { Observable } from 'rxjs';
import { Component } from '@angular/core';
import { UntypedFormBuilder, UntypedFormControl, Validators } from '@angular/forms';
import { AccordionSize } from '@es-iam/fwiam_ftcompacordeon';
import { Icon } from '@es-iam/fwiam_ftcompbase';
import { HintStatus } from '@es-iam/fwiam_ftcomphint';
import { ButtonColor, ButtonSize } from '@es-iam/fwiam_ftcompbutton';
import {
  CallbackModel,
  HeaderModel,
  OrderEnum,
  RecordInterface,
  SelectionModeEnum,
  TableDataModel,
} from '@es-iam/fwiam_ftcomptabla';
import { SaludosService } from './../../services/saludos.services';
import { take } from 'rxjs/operators';
import { ModalComponent, ModalService } from '@es-iam/fwiam_ftcompmodal';

import { Router } from '@angular/router';
import { ConfirmacionSaludoService } from '../../services/confirmacion-saludo.services';

@Component({
  selector: 'app-home-page',
  templateUrl: 'home.page.component.html',
  styleUrls: ['./home.page.component.scss'],
})
export class HomePageComponent {
  public readonly id = 'super-button';
  public readonly text = 'Continuar';
  public readonly color: ButtonColor = ButtonColor.Primary;
  public readonly size: ButtonSize = ButtonSize.Medium;
  public readonly selected = true;

  acodeonSize = AccordionSize;
  icons = Icon;
  public statusHint = HintStatus.Invalid;
  formControl = new UntypedFormControl(null, Validators.required);

  public editForm = this.fb.group({
    anio: [null, []],
    mes: [null, []],
    dia: [null, []],
    saludo: [null, Validators.maxLength(50)],
  });

  selectionModeMULTIPLE = SelectionModeEnum.MULTIPLE;
  lista: RecordInterface[] = [];
  tableDateAll: TableDataModel;
  public saludo = {} as Saludos;
  error = false;

  constructor(
    private fb: UntypedFormBuilder,
    private saludosService: SaludosService,
    private dialog: ModalService,
    private router: Router,
    private ConfirmacionSaludoService: ConfirmacionSaludoService
  ) {
    this.tableDateAll = new TableDataModel(
      this.lista,
      this.lista.length,
      [
        new HeaderModel('id', 15, 0, false, false, false, undefined, true),
        new HeaderModel(
          'Año',
          15,
          0,
          false,
          false,
          false,
          OrderEnum.ASC,
          false
        ),
        new HeaderModel('Mes', 15, 0, true, false, false),
        new HeaderModel('Día', 15, 0, false, false, false),
        new HeaderModel('Saludo', 30, 500, false, false, false),
        new HeaderModel('Id Aleatorio', 25, 500, false, false, false),
      ],
      [
        new CallbackModel(this.openAccion1, Icon.Crop, 'Detalle'),
        new CallbackModel(this.openAccion2, Icon.Group, 'Acción 2'),
      ]
    );
    this.getSaludos();
  }

  getSaludos() {
    this.subscribeToResponse(this.saludosService.getSaludos());
  }

  protected subscribeToResponse(result: Observable<Saludos[]>): void {
    result.pipe(take(1)).subscribe(
      (res: Saludos[]) => this.onSuccess(res),
      (res: any) => this.onError(res)
    );
  }

  protected onSuccess(resultado: Saludos[]) {
    this.lista = resultado.map((item) => {
      const record = {
        key: item.id,
        anyo: item.anyo,
        mes: item.mes,
        dia: item.dia,
        saludo: item.saludo,
        idAleatorio: item.uuidAleatorio,
      }
      return record as RecordInterface;
    });
    this.tableDateAll.records = this.lista;
    this.tableDateAll.totalRecords = this.lista.length;
    this.tableDateAll = { ...this.tableDateAll };
  }

  protected onError(error: any) {
    console.log(error);
  }

  openAccion1 = (e: RecordInterface) => {
    this.router.navigate(['/detalleSaludo', e.key]);
  };

  openAccion2 = (e: RecordInterface) => {
    const ref = this.dialog.open(
      ModalBasicComponent,
      {
        data: {
          message: `Ha ejecutado la acción 2 de menú para el elemento ${e.uuidAleatorio}`,
        },
      },
      { size: 'md', centered: true }
    );
    ref.afterClosed.subscribe((result) => {});
  };

  public crearSaludo(ev: Event): void {
    if (ev instanceof PointerEvent) {
      this.saludo.anyo = this.editForm.value.anio;
      this.saludo.mes = this.editForm.value.mes;
      this.saludo.dia = this.editForm.value.dia;
      this.saludo.saludo = this.editForm.value.saludo;
      this.setSaludos(this.saludo);
      this.ConfirmacionSaludoService.setDataform(this.saludo);
    }
  }

  setSaludos(saludo: Saludos) {
    this.subscribeToResponseSaludo(
      this.ConfirmacionSaludoService.addDataForm(saludo)
    );
  }

  protected subscribeToResponseSaludo(result: Observable<any>): void {
    result.pipe(take(1)).subscribe((res: any) => this.onSuccessSaludo(res));
  }

  protected onSuccessSaludo(resultado: any) {
    this.router.navigate(['/dataForm']);
  }

  mostrarDetalleSaludo(ev) {
    if (ev) {
      this.router.navigate(['/detalleSaludo', ev.key]);
    }
  }
}
