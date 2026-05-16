import { Component, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [CommonModule, FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class LoginComponent {
  private authService = inject(AuthService);
  private router = inject(Router);

  activeTab = signal<'login' | 'register' | 'admin'>('login');
  toastMsg = signal<string>('');

  loginForm = { email: '', password: '' };
  regForm = { nombre: '', apellido: '', email: '', password: '', confirmPassword: '' };
  adminForm = { user: '', password: '' };

  getSubtitle(): string {
    switch(this.activeTab()) {
      case 'login': return 'Inicia sesión para gestionar tus reservas.';
      case 'register': return 'Crea tu cuenta de huésped gratis.';
      case 'admin': return 'Ingreso exclusivo para personal autorizado.';
      default: return '';
    }
  }

  switchTab(tab: 'login' | 'register' | 'admin') {
    this.activeTab.set(tab);
  }

  showToast(msg: string) {
    this.toastMsg.set(msg);
    setTimeout(() => this.toastMsg.set(''), 3000);
  }

  handleLogin() {
    if (!this.loginForm.email || !this.loginForm.password) {
      this.showToast('Por favor completa todos los campos');
      return;
    }
    
    this.authService.login(this.loginForm.email, this.loginForm.password).subscribe({
      next: () => {
        this.showToast('Inicio de sesión exitoso');
        setTimeout(() => {
          this.router.navigate(['/']);
        }, 1000);
      },
      error: (err) => {
        this.showToast('Error al iniciar sesión. Verifica tus credenciales.');
        console.error(err);
      }
    });
  }

  handleRegister() {
    if (!this.regForm.nombre || !this.regForm.email || !this.regForm.password) {
      this.showToast('Completa los campos obligatorios');
      return;
    }
    if (this.regForm.password !== this.regForm.confirmPassword) {
      this.showToast('Las contraseñas no coinciden');
      return;
    }
    
    const req = {
      nombre: this.regForm.nombre,
      email: this.regForm.email,
      password: this.regForm.password,
      rol: 'CLIENTE'
    };

    this.authService.register(req).subscribe({
      next: () => {
        this.showToast('Cuenta creada con éxito. Inicia sesión.');
        this.switchTab('login');
      },
      error: (err) => {
        this.showToast('Error al registrar usuario.');
        console.error(err);
      }
    });
  }

  handleAdmin() {
    if (!this.adminForm.user || !this.adminForm.password) {
      this.showToast('Ingresa las credenciales de administrador');
      return;
    }
    
    this.authService.login(this.adminForm.user, this.adminForm.password).subscribe({
      next: () => {
        this.showToast('Bienvenido, Administrador');
        setTimeout(() => {
          this.router.navigate(['/']); 
        }, 1000);
      },
      error: (err) => {
        this.showToast('Error de credenciales de administrador.');
        console.error(err);
      }
    });
  }
}
