import { Injectable, PLATFORM_ID, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { isPlatformBrowser } from '@angular/common';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class RoomService {
  private http = inject(HttpClient);
  private platformId = inject(PLATFORM_ID);
  private apiUrl = `${environment.apiBaseUrl}/habitaciones`;

  private isBrowser(): boolean {
    return isPlatformBrowser(this.platformId);
  }

  getHabitaciones(): Observable<any[]> {
    if (!this.isBrowser()) return of([]);
    return this.http.get<any[]>(this.apiUrl);
  }

  getTiposHabitacion(): Observable<any[]> {
    if (!this.isBrowser()) return of([]);
    return this.http.get<any[]>(`${environment.apiBaseUrl}/tipos-habitacion`);
  }

  getHabitacionesDisponibles(checkin: string, checkout: string): Observable<any[]> {
    if (!this.isBrowser()) return of([]);
    const url = `${this.apiUrl}/disponibles?fecha_inicio=${checkin}&fecha_fin=${checkout}`;
    return this.http.get<any[]>(url);
  }

  crearReserva(reservaData: any): Observable<any> {
    return this.http.post<any>(`${environment.apiBaseUrl}/reservas`, reservaData);
  }
}
