import { Injectable, signal, PLATFORM_ID, inject } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environments/environment';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  isAuthenticated = signal<boolean>(false);
  userRole = signal<string | null>(null);
  userName = signal<string | null>(null);
  private platformId = inject(PLATFORM_ID);
  private http = inject(HttpClient);

  constructor() {
    this.checkSession();
  }

  private isBrowser(): boolean {
    return isPlatformBrowser(this.platformId);
  }

  login(email: string, password: string): Observable<any> {
    return this.http.post<any>(`${environment.apiBaseUrl}/auth/login`, { email, password }).pipe(
      tap(response => {
        if (response && response.token) {
          this.setToken(response.token);
          this.setRole(response.rol);
          if (response.nombre) {
            this.setUserName(response.nombre);
          } else {
            // Fallback si el backend no devuelve nombre
            this.setUserName('Usuario');
          }
        }
      })
    );
  }

  register(data: any): Observable<any> {
    return this.http.post(`${environment.apiBaseUrl}/auth/register`, data);
  }

  getToken(): string | null {
    if (this.isBrowser()) {
      return localStorage.getItem('token');
    }
    return null;
  }

  setToken(token: string) {
    if (this.isBrowser()) {
      localStorage.setItem('token', token);
    }
    this.checkSession();
  }

  clearSession() {
    if (this.isBrowser()) {
      localStorage.removeItem('token');
      localStorage.removeItem('usuario');
      localStorage.removeItem('rol');
      localStorage.removeItem('nombre');
    }
    this.isAuthenticated.set(false);
    this.userRole.set(null);
    this.userName.set(null);
  }

  checkSession() {
    const token = this.getToken();
    if (token) {
      this.isAuthenticated.set(true);
      if (this.isBrowser()) {
        this.userRole.set(localStorage.getItem('rol'));
        const name = localStorage.getItem('nombre');
        this.userName.set(name ? name : 'Usuario');
      }
    } else {
      this.isAuthenticated.set(false);
      this.userRole.set(null);
      this.userName.set(null);
    }
  }

  setRole(role: string) {
    if (this.isBrowser()) {
      localStorage.setItem('rol', role);
    }
    this.userRole.set(role);
  }

  setUserName(name: string) {
    if (this.isBrowser()) {
      localStorage.setItem('nombre', name);
    }
    this.userName.set(name);
  }
}
