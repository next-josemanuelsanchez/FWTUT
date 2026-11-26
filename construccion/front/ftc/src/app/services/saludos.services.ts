import { Injectable } from '@angular/core';
import { FtCompRequestService } from '@es-iam/fwiam_ftcomprequestserv';
import { FtcompseguridadService } from '@es-iam/fwiam_ftcompseguridad';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';
import { Saludos } from '../models/saludos.model';

@Injectable()
export class SaludosService {
  private saludo = {} as Saludos;

  constructor(
    private requestService: FtCompRequestService,
    private ftcompseguridadService: FtcompseguridadService
  ) {
    this.requestService.authenticationActive = true;
    this.requestService.setSeguridadService(this.ftcompseguridadService);
  }

  getSaludos(): Observable<Saludos[]> {
    return this.requestService.get(`${environment.urlBackend}/saludos`);
  }

  getSaludo(id: number): Observable<Saludos> {
    return this.requestService.get(`${environment.urlBackend}/saludos/${id}`);
  }

  addDataForm(saludo: Saludos): Observable<any> {
    return this.requestService.post(
      `${environment.urlBackend}/saludos`,
      saludo
    );
  }

  setDataform(saludo: Saludos) {
    this.saludo = saludo;
  }

  getDataForm(): Saludos {
    return this.saludo;
  }
}
