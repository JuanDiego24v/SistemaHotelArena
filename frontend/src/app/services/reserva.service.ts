import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface ReservaResponse {
  idReserva: number;
  fechaInicio: string;
  fechaFin: string;
  estado: string;
  costoTotal: number;
  idCliente: number;
  idHabitacion: number;
}

@Injectable({
  providedIn: 'root'
})
export class ReservaService {
  private apiUrl = `${environment.apiBaseUrl}/reservas`;

  constructor(private http: HttpClient) {}

  obtenerMisReservas(): Observable<ReservaResponse[]> {
    return this.http.get<ReservaResponse[]>(`${this.apiUrl}/mis-reservas`);
  }

  cancelarReserva(id: number): Observable<ReservaResponse> {
    return this.http.put<ReservaResponse>(`${this.apiUrl}/${id}/cancelar`, {});
  }
}
