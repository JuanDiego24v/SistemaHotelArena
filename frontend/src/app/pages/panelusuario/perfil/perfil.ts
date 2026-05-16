import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ClienteService, ClienteResponse } from '../../../services/cliente.service';
import { AuthService } from '../../../services/auth';

@Component({
  selector: 'app-perfil',
  templateUrl: './perfil.html',
  styleUrls: ['./perfil.css'],
  standalone: true,
  imports: [CommonModule]
})
export class PerfilComponent implements OnInit {
  cliente: ClienteResponse | null = null;
  loading: boolean = true;
  error: string | null = null;

  constructor(
    private clienteService: ClienteService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.clienteService.obtenerMiPerfil().subscribe({
      next: (data) => {
        this.cliente = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error fetching profile:', err);
        this.error = 'No se pudo cargar la información del perfil.';
        this.loading = false;
      }
    });
  }

  getInitials(): string {
    if (!this.cliente) return 'U';
    const first = this.cliente.nombre ? this.cliente.nombre.charAt(0) : '';
    const last = this.cliente.apellido ? this.cliente.apellido.charAt(0) : '';
    return (first + last).toUpperCase() || 'U';
  }
}
