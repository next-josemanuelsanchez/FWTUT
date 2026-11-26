import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Saludos } from '../models/saludos.model';
import { FtCompRequestService } from '@es-iam/fwiam_ftcomprequestserv';
import { environment } from 'src/environments/environment';


@Injectable()
export class ConfirmacionSaludoService {
  private saludo = {} as Saludos;

  constructor(
    private requestService: FtCompRequestService
  ) {}


  addDataForm(saludo: Saludos): Observable<any> {
   return this.requestService.post(`${environment.urlBackend}/saludos`,saludo);
  }

  setDataform(saludo: Saludos) {
    this.saludo = saludo;
  }

  getDataForm(): Saludos {
    return this.saludo;
  }
}