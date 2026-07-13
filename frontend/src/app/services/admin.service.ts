import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface UsuarioResponse {
  id: number;
  nombre: string;
  email: string;
  rol: string;
  activo: boolean;
}

export interface TipoHabitacionResponse {
  id: number;
  nombre: string;
  descripcion: string;
  capacidad: number;
}

export interface ReporteOcupacion {
  ocupadas: number;
  total: number;
  porcentaje: number;
}

@Injectable({
  providedIn: 'root'
})
export class AdminService {
  constructor(private http: HttpClient) {}

  // GESTIÓN DE USUARIOS
  obtenerUsuarios(): Observable<UsuarioResponse[]> {
    return this.http.get<UsuarioResponse[]>(`${environment.apiBaseUrl}/usuarios`);
  }

  crearUsuario(usuario: any): Observable<void> {
    return this.http.post<void>(`${environment.apiBaseUrl}/usuarios`, usuario);
  }

  actualizarUsuario(id: number, usuario: any): Observable<UsuarioResponse> {
    return this.http.put<UsuarioResponse>(`${environment.apiBaseUrl}/usuarios/${id}`, usuario);
  }

  eliminarUsuario(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiBaseUrl}/usuarios/${id}`);
  }

  cambiarEstadoUsuario(id: number, activo: boolean): Observable<UsuarioResponse> {
    return this.http.patch<UsuarioResponse>(`${environment.apiBaseUrl}/usuarios/${id}/estado`, null, {
      params: new HttpParams().set('activo', activo)
    });
  }

  resetPassword(id: number, nuevaContrasena: string): Observable<void> {
    return this.http.patch<void>(`${environment.apiBaseUrl}/usuarios/${id}/password`, { nuevaContrasena });
  }

  // GESTIÓN DE TIPOS DE HABITACIÓN
  obtenerTipos(): Observable<TipoHabitacionResponse[]> {
    return this.http.get<TipoHabitacionResponse[]>(`${environment.apiBaseUrl}/tipos-habitacion`);
  }

  crearTipo(tipo: any): Observable<TipoHabitacionResponse> {
    return this.http.post<TipoHabitacionResponse>(`${environment.apiBaseUrl}/tipos-habitacion`, tipo);
  }

  actualizarTipo(id: number, tipo: any): Observable<TipoHabitacionResponse> {
    return this.http.put<TipoHabitacionResponse>(`${environment.apiBaseUrl}/tipos-habitacion/${id}`, tipo);
  }

  eliminarTipo(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiBaseUrl}/tipos-habitacion/${id}`);
  }

  // GESTIÓN DE HABITACIONES
  crearHabitacion(habitacion: any): Observable<any> {
    return this.http.post<any>(`${environment.apiBaseUrl}/habitaciones`, habitacion);
  }

  actualizarHabitacion(id: number, habitacion: any): Observable<any> {
    return this.http.put<any>(`${environment.apiBaseUrl}/habitaciones/${id}`, habitacion);
  }

  eliminarHabitacion(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiBaseUrl}/habitaciones/${id}`);
  }

  obtenerHistorialHabitacion(id: number): Observable<any[]> {
    return this.http.get<any[]>(`${environment.apiBaseUrl}/habitaciones/${id}/historial`);
  }

  // REPORTES
  obtenerOcupacion(): Observable<ReporteOcupacion> {
    return this.http.get<ReporteOcupacion>(`${environment.apiBaseUrl}/reportes/ocupacion`);
  }

  obtenerIngresos(inicio: string, fin: string): Observable<any> {
    return this.http.get(`${environment.apiBaseUrl}/reportes/ingresos`, {
      params: new HttpParams().set('inicio', inicio).set('fin', fin)
    });
  }

  obtenerReservasPorFecha(): Observable<any[]> {
    return this.http.get<any[]>(`${environment.apiBaseUrl}/reportes/reservas-por-fecha`);
  }
}
