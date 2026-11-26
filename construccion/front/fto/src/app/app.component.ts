import { Component, OnDestroy, OnInit } from '@angular/core';
import { ModalService } from '@es-iam/fwiam_ftcompmodal';
import { NgIamInterceptErrorService, NgIamModalErrorComponent } from '@es-iam/fwiam_ftcomprequestserv';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss'],
})
export class AppComponent implements OnInit, OnDestroy {
  title = 'fwtut-fttutorial';
  private readonly subscriptions = new Subscription();

  constructor(
    private errorInterceptService: NgIamInterceptErrorService,
    private modalService: ModalService,
    /*private ftcompseguridadService: FtcompseguridadService*/
  ){}

  ngOnInit(): void {
    this.initObserveErrorsHttp();
  }

  ngOnDestroy(): void {
    this.subscriptions.unsubscribe();
  }

  /**
   * Iniciamos los observables para detectar los diferentes cambios
   * entre llamadas.
   *
   * NgIamInterceptErrorService: nos permite estar suscrito a una serie
   * de observables que están divididos en tipos de errores, son los sigues:
   *
   * getGeneralErrors$: Observable<ErrorMessage>, obtiene los errores generales
   * evaluados con los estados 500 < 600 o 0 que un unkdownError.
   *
   * getValidationErrors$: Observable<string>, obtiene los errores de validacion,
   * evaludos con los estados 400, 403 y 405.
   *
   * getAuthenticationErrors$: Observable<ErrorMessage>, obtiene los errores
   * de autenticación, evaluados con el estado 401.
   *
   * Tenemos también dentro del ftcomprequestserv una modal creada para mostrar
   * errores:
   *
   * NgIamModalErrorComponent: esta tiene un ciclo de vida de 5 segundos la cual
   * devolverá como resultado un mensaje de tipo string 'Modal error is close',
   * podrá recibir múltiples string en como vemos en el mensaje de abajo, pero
   * esta preparada para recibir por parametro el objeto que contiene el interceptor
   * para la gestión de los errores que es 'ErrorMessage'.
   *
   * El objeto 'ErrorMessage' contiene dos propiedades:
   *  error: string,
   *  message: string.
   */
  private initObserveErrorsHttp(): void{
    this.subscriptions.add( this.errorInterceptService.getGeneralErrors$.subscribe((error) => {
      error.error="Error en la llamada al backend"
      const ref = this.modalService.open(
        NgIamModalErrorComponent,
        {data:  error},
        {size: 'md', centered: true}
      );

      ref.afterClosed.subscribe(res => {
        console.log(res);
      })
    }));
   this.subscriptions.add( this.errorInterceptService.getAuthenticationErrors$.subscribe((error) => {
      const ref = this.modalService.open(
        NgIamModalErrorComponent,
        {data: "Se produjo un error de autorización. Se realizará un cierre de sesión y se inicirá de nuevo el ciclo de login"},
        {size: 'md', centered: true}
      );
      ref.afterClosed.subscribe(res => {
        /*  sessionStorage.clear();
         window.location.reload(); */
      })
    }));
  }
}

