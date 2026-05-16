import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface PagoResponse {
  idPago: number;
  estadoPago: string;
  monto: number;
  fechaPago: string;
  idReserva: number;
}

@Injectable({
  providedIn: 'root'
})
export class PagoService {
  private apiUrl = `${environment.apiBaseUrl}/pagos`;

  constructor(private http: HttpClient) {}

  obtenerMisPagos(): Observable<PagoResponse[]> {
    return this.http.get<PagoResponse[]>(`${this.apiUrl}/mis-pagos`);
  }
}
