import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ClienteService, ClienteResponse } from '../../../services/cliente.service';
import { AuthService } from '../../../services/auth';

@Component({
  selector: 'app-perfil',
  templateUrl: './perfil.html',
  styleUrls: ['./perfil.css'],
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class PerfilComponent implements OnInit {
  cliente: ClienteResponse | null = null;
  loading: boolean = true;
  error: string | null = null;
  editando: boolean = false;
  guardando: boolean = false;
  form: Partial<ClienteResponse> = {};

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
      error: () => {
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

  abrirEdicion(): void {
    this.form = { ...this.cliente };
    this.editando = true;
  }

  cancelarEdicion(): void {
    this.editando = false;
    this.form = {};
  }

  guardar(): void {
    this.guardando = true;
    this.clienteService.actualizarMiPerfil(this.form).subscribe({
      next: (data) => {
        this.cliente = data;
        this.editando = false;
        this.guardando = false;
        this.form = {};
      },
      error: () => {
        this.guardando = false;
        this.error = 'No se pudo guardar los cambios.';
      }
    });
  }
}
