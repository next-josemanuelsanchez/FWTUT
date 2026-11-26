import { FtcompseguridadService } from '@es-iam/fwiam_ftcompseguridad';
import { FtCompRequestService } from '@es-iam/fwiam_ftcomprequestserv';
import { environment } from 'src/environments/environment';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Saludos } from '../models/saludos.model';

@Injectable()
export class SaludosService {
  constructor(
    private requestService: FtCompRequestService,
    private ftcompseguridadService: FtcompseguridadService
  ) {
    this.requestService.setSeguridadService(this.ftcompseguridadService);
    this.requestService.authenticationActive = true;
  }

  getSaludos(): Observable<Saludos[]> {
    return this.requestService.get(`${environment.urlBackend}/saludos`);
  }

  getSaludo(id: number): Observable<Saludos> {
    return this.requestService.get(`${environment.urlBackend}/saludos/${id}`);
  }

  addDataForm(saludo: Saludos): Observable<Saludos> {
    return this.requestService.post(
      `${environment.urlBackend}/saludos`,
      saludo
    );
  }
}
