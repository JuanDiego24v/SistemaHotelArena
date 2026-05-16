import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminService, UsuarioResponse } from '../../../services/admin.service';

@Component({
  selector: 'app-admin-usuarios',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="admin-view-header">
      <h3 class="view-title">Gestión de Usuarios</h3>
      <button class="btn-primary" (click)="abrirModalCrear()">+ Nuevo Usuario</button>
    </div>

    <div class="table-card mt-4">
      <table class="admin-table">
        <thead>
          <tr>
            <th>Usuario</th>
            <th>Email</th>
            <th>Rol</th>
            <th>Estado</th>
            <th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          <tr *ngFor="let user of usuarios">
            <td>
              <div class="user-cell">
                <div class="avatar-small">{{ user.nombre.charAt(0) }}</div>
                <span>{{ user.nombre }}</span>
              </div>
            </td>
            <td>{{ user.email }}</td>
            <td><span class="role-badge" [ngClass]="user.rol.toLowerCase()">{{ user.rol }}</span></td>
            <td>
              <span class="status-indicator" [ngClass]="user.activo ? 'active' : 'inactive'">
                {{ user.activo ? 'Activo' : 'Inactivo' }}
              </span>
            </td>
            <td class="actions-cell">
              <button (click)="toggleEstado(user)" [title]="user.activo ? 'Desactivar' : 'Activar'" class="btn-icon">
                <i [ngClass]="user.activo ? 'icon-toggle-on' : 'icon-toggle-off'"></i>
              </button>
              <button (click)="editar(user)" title="Editar" class="btn-icon">
                <i class="icon-edit"></i>
              </button>
              <button (click)="resetPassword(user.id)" title="Reset Password" class="btn-icon">
                <i class="icon-key"></i>
              </button>
              <button (click)="eliminar(user.id)" title="Eliminar" class="btn-icon delete">
                <i class="icon-trash"></i>
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Modal Simple para crear/editar (Simulado) -->
    <div class="modal" *ngIf="mostrarModal">
      <div class="modal-content">
        <h3>{{ editando ? 'Editar' : 'Nuevo' }} Usuario</h3>
        <form (ngSubmit)="guardar()">
          <div class="form-group">
            <label>Nombre</label>
            <input type="text" [(ngModel)]="usuarioForm.nombre" name="nombre" required>
          </div>
          <div class="form-group">
            <label>Email</label>
            <input type="email" [(ngModel)]="usuarioForm.email" name="email" required>
          </div>
          <div class="form-group" *ngIf="!editando">
            <label>Password</label>
            <input type="password" [(ngModel)]="usuarioForm.password" name="password" required>
          </div>
          <div class="form-group">
            <label>Rol</label>
            <select [(ngModel)]="usuarioForm.rol" name="rol">
              <option value="CLIENTE">Cliente</option>
              <option value="RECEPCIONISTA">Recepcionista</option>
              <option value="ADMIN">Administrador</option>
            </select>
          </div>
          <div class="modal-actions">
            <button type="button" class="btn-link" (click)="mostrarModal = false">Cancelar</button>
            <button type="submit" class="btn-primary">Guardar</button>
          </div>
        </form>
      </div>
    </div>
  `,
  styles: [`
    .admin-view-header { display: flex; justify-content: space-between; align-items: center; }
    .view-title { font-family: 'Cormorant Garamond', serif; font-size: 1.8rem; margin: 0; color: #2c3e50; }
    .table-card { background: white; border-radius: 15px; box-shadow: 0 4px 20px rgba(0,0,0,0.05); overflow: hidden; }
    .admin-table { width: 100%; border-collapse: collapse; }
    .admin-table th { background: #fafafa; padding: 1.2rem; text-align: left; font-size: 0.75rem; text-transform: uppercase; color: #7f8c8d; letter-spacing: 1px; border-bottom: 2px solid #f0f0f0; }
    .admin-table td { padding: 1.2rem; border-bottom: 1px solid #f0f0f0; font-size: 0.9rem; }
    .user-cell { display: flex; align-items: center; gap: 0.8rem; }
    .avatar-small { width: 32px; height: 32px; background: #ecf0f1; border-radius: 6px; display: flex; align-items: center; justify-content: center; font-weight: bold; color: #d4af37; font-size: 0.8rem; }
    .role-badge { padding: 0.2rem 0.6rem; border-radius: 4px; font-size: 0.7rem; font-weight: 700; text-transform: uppercase; }
    .role-badge.admin { background: #eef2ff; color: #4338ca; }
    .role-badge.recepcionista { background: #fff7ed; color: #c2410c; }
    .role-badge.cliente { background: #f0fdf4; color: #15803d; }
    .status-indicator { font-size: 0.8rem; display: flex; align-items: center; gap: 0.4rem; }
    .status-indicator::before { content: ''; width: 8px; height: 8px; border-radius: 50%; }
    .status-indicator.active::before { background: #2ecc71; }
    .status-indicator.inactive::before { background: #e74c3c; }
    .actions-cell { display: flex; gap: 0.5rem; }
    .btn-icon { background: none; border: none; cursor: pointer; color: #95a5a6; font-size: 1.1rem; padding: 0.4rem; border-radius: 6px; transition: all 0.2s; }
    .btn-icon:hover { background: #f4f7f6; color: #2c3e50; }
    .btn-icon.delete:hover { color: #e74c3c; }
    .mt-4 { margin-top: 2rem; }
    .modal { position: fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.5); display:flex; align-items:center; justify-content:center; z-index:2000; }
    .modal-content { background:white; padding:2.5rem; border-radius:20px; width:400px; box-shadow: 0 10px 40px rgba(0,0,0,0.2); }
    .form-group { margin-bottom: 1.5rem; }
    .form-group label { display:block; margin-bottom:0.5rem; font-size:0.85rem; color:#7f8c8d; }
    .form-group input, .form-group select { width:100%; padding:0.8rem; border:1px solid #ddd; border-radius:10px; }
    .modal-actions { display:flex; justify-content:flex-end; gap:1rem; margin-top:2rem; }
    .btn-link { background:none; border:none; color:#7f8c8d; cursor:pointer; font-weight:600; }
    .btn-primary { background: #d4af37; color: #2c3e50; border: none; padding: 0.8rem 1.5rem; border-radius: 10px; font-weight: 700; cursor: pointer; transition: transform 0.2s; }
    .btn-primary:hover { transform: translateY(-2px); }

    /* Icons (Inline for this component context) */
    [class^="icon-"] { display: inline-block; width: 18px; height: 18px; background: currentColor; -webkit-mask-size: contain; -webkit-mask-repeat: no-repeat; mask-size: contain; }
    .icon-toggle-on { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M17 7H7c-2.76 0-5 2.24-5 5s2.24 5 5 5h10c2.76 0 5-2.24 5-5s-2.24-5-5-5zm0 8c-1.66 0-3-1.34-3-3s1.34-3 3-3 3 1.34 3 3-1.34 3-3 3z'/%3E%3C/svg%3E"); }
    .icon-toggle-off { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M17 7H7c-2.76 0-5 2.24-5 5s2.24 5 5 5h10c2.76 0 5-2.24 5-5s-2.24-5-5-5zM7 15c-1.66 0-3-1.34-3-3s1.34-3 3-3 3 1.34 3 3-1.34 3-3 3z'/%3E%3C/svg%3E"); }
    .icon-edit { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04c.39-.39.39-1.02 0-1.41l-2.34-2.34c-.39-.39-1.02-.39-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z'/%3E%3C/svg%3E"); }
    .icon-key { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M12.65 10C11.83 7.67 9.61 6 7 6c-3.31 0-6 2.69-6 6s2.69 6 6 6c2.61 0 4.83-1.67 5.65-4H17v4h4v-4h2v-4H12.65zM7 14c-1.1 0-2-.9-2-2s.9-2 2-2 2 .9 2 2-.9 2-2 2z'/%3E%3C/svg%3E"); }
    .icon-trash { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z'/%3E%3C/svg%3E"); }
  `]
})
export class AdminUsuariosComponent implements OnInit {
  usuarios: UsuarioResponse[] = [];
  mostrarModal = false;
  editando = false;
  usuarioForm = { nombre: '', email: '', password: '', rol: 'CLIENTE' };

  constructor(private service: AdminService) {}

  ngOnInit() {
    this.cargar();
  }

  cargar() {
    this.service.obtenerUsuarios().subscribe(res => this.usuarios = res);
  }

  abrirModalCrear() {
    this.editando = false;
    this.usuarioForm = { nombre: '', email: '', password: '', rol: 'CLIENTE' };
    this.mostrarModal = true;
  }

  toggleEstado(user: UsuarioResponse) {
    this.service.cambiarEstadoUsuario(user.id, !user.activo).subscribe(() => this.cargar());
  }

  resetPassword(id: number) {
    const nueva = prompt('Ingrese la nueva contraseña:');
    if (nueva) {
      this.service.resetPassword(id, nueva).subscribe(() => alert('Contraseña actualizada'));
    }
  }

  eliminar(id: number) {
    if (confirm('¿Seguro que desea eliminar este usuario?')) {
      this.service.eliminarUsuario(id).subscribe(() => this.cargar());
    }
  }

  editar(user: UsuarioResponse) {
    this.editando = true;
    this.usuarioForm = { ...user, password: '' };
    this.mostrarModal = true;
  }

  guardar() {
    if (this.editando) {
      // @ts-ignore
      this.service.actualizarUsuario(this.usuarioForm.id, this.usuarioForm).subscribe(() => {
        this.mostrarModal = false;
        this.cargar();
      });
    } else {
      this.service.crearUsuario(this.usuarioForm).subscribe(() => {
        this.mostrarModal = false;
        this.cargar();
      });
    }
  }
}
