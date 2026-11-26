import { SaludosService } from './services/saludos.services';
import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { FtcompseguridadModule } from '@es-iam/fwiam_ftcompseguridad';
import { environment } from './../environments/environment';
import { LayoutComponent } from './layout/layout.component';

import { UiAccordionModule } from '@es-iam/fwiam_ftcompacordeon';
import { UiAlertModule } from '@es-iam/fwiam_ftcompalert';
import { LayoutUserAvatarInfoModule } from '@es-iam/fwiam_ftcompavatarinfo';
import { ButtonModule } from '@es-iam/fwiam_ftcompbutton';
import { LayoutFooterModule } from '@es-iam/fwiam_ftcompfooter';
import { LayoutHeaderModule } from '@es-iam/fwiam_ftcompheader';
import { UiLayoutNavigationModule } from '@es-iam/fwiam_ftcompnavigation';
import { UiPaginationModule } from '@es-iam/fwiam_ftcomppaginacion';
import { UiPopoverModule } from '@es-iam/fwiam_ftcomppopover';
import { UiTableModule } from '@es-iam/fwiam_ftcomptabla';
import { InputModule } from '@es-iam/fwiam_ftcomptext';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HomePageComponent } from "./pages/home/home.page.component";
import { UiHintModule } from '@es-iam/fwiam_ftcomphint';
import { SelectModule } from '@es-iam/fwiam_ftcompselect';
import { TextAreaModule } from '@es-iam/fwiam_ftcomptextarea';
import { ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { FtCompRequestService, NgIamErrorInterceptorService, NgIamLoaderInterceptorService } from '@es-iam/fwiam_ftcomprequestserv';
import { SpinnerModule } from '@es-iam/fwiam_ftcompspinner';
import { ModalService } from '@es-iam/fwiam_ftcompmodal';
import { ModalBasicComponent } from './componentes/modal-basic/modal-basic.component';
import { ConfirmacionSaludo } from './pages/confirmacion-saludo/confirmacion-saludo.component';
import { ConfirmacionSaludoService } from './services/confirmacion-saludo.services';
import { DatePipe } from '@angular/common';
import { UiSummaryCardModule } from '@es-iam/fwiam_ftcompsumarycard';
import { DetalleSaludoComponent } from './componentes/detalle-saludo/detalle-saludo.component';
import { NgIamRadioButtonModule } from '@es-iam/fwiam_ftcompradiobutton';

@NgModule({
  declarations: [
    AppComponent,
    LayoutComponent,
    HomePageComponent,
    ModalBasicComponent,
    ConfirmacionSaludo,
    DetalleSaludoComponent,
  ],
  imports: [
    BrowserModule,
    ReactiveFormsModule,
    BrowserAnimationsModule,
    AppRoutingModule,
    FtcompseguridadModule.forRoot(environment.seguridad),
    UiLayoutNavigationModule,
    LayoutHeaderModule,
    LayoutUserAvatarInfoModule,
    LayoutFooterModule,
    UiAccordionModule,
    UiAlertModule,
    ButtonModule,
    InputModule,
    UiTableModule,
    UiPopoverModule,
    UiPaginationModule,
    UiHintModule,
    SelectModule,
    TextAreaModule,
    SpinnerModule,
    UiSummaryCardModule,
    HttpClientModule,
    UiAlertModule,
    NgIamRadioButtonModule
  ],
  providers: [
    DatePipe,
    FtCompRequestService,
    SaludosService,
    ModalService,
    ConfirmacionSaludoService,
    /**
     * Intercetor de carga de llamadas HTTP.
     *
     * Este se encarga de activar un spinner que tendremos
     * declarar en la clase principal de nuestra aplicación
     * una vez detecte este una solicitud emitirá un evento
     * al componente Spinner y este se activará automáticamente
     * sin previa configuración.
     */
    {
      provide: HTTP_INTERCEPTORS,
      useClass: NgIamLoaderInterceptorService,
      multi: true,
    },

    /**
     * Interceptor de errores HTTP.
     *
     * Se encargará de emitir eventos a un servicio de gestión
     * de errores en los cuales tendremos un control por observadores,
     * dicho servicio estará inyectado en la clase principal de
     * la aplicación.
     */
    {
      provide: HTTP_INTERCEPTORS,
      useClass: NgIamErrorInterceptorService,
      multi: true,
    },
  ],
  bootstrap: [AppComponent],
})
export class AppModule {}
