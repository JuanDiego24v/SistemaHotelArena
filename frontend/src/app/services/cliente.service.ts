import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface ClienteResponse {
  id: number;
  nombre: string;
  apellido: string;
  correo: string;
  telefono: string;
  documento: string;
}

@Injectable({
  providedIn: 'root'
})
export class ClienteService {
  private apiUrl = `${environment.apiBaseUrl}/clientes`;

  constructor(private http: HttpClient) {}

  obtenerMiPerfil(): Observable<ClienteResponse> {
    return this.http.get<ClienteResponse>(`${this.apiUrl}/me`);
  }

  actualizarMiPerfil(data: Partial<ClienteResponse>): Observable<ClienteResponse> {
    return this.http.put<ClienteResponse>(`${this.apiUrl}/me`, data);
  }
}
