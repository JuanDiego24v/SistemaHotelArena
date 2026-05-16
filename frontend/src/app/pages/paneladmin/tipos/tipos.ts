import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminService, TipoHabitacionResponse } from '../../../services/admin.service';

@Component({
  selector: 'app-admin-tipos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="admin-view-header">
      <h3 class="view-title">Configuración de Habitaciones</h3>
      <button class="btn-primary" (click)="abrirModal()">+ Nuevo Tipo</button>
    </div>

    <div class="tipos-grid mt-4">
      <div class="tipo-card" *ngFor="let t of tipos">
        <div class="card-header">
          <h4>{{ t.nombre }}</h4>
          <div class="cap-badge">Cap: {{ t.capacidad }}</div>
        </div>
        <p class="desc">{{ t.descripcion }}</p>
        <div class="card-footer">
          <button class="btn-icon" (click)="editar(t)"><i class="icon-edit"></i></button>
          <button class="btn-icon delete" (click)="eliminar(t.idTipo)"><i class="icon-trash"></i></button>
        </div>
      </div>
    </div>

    <div class="modal" *ngIf="mostrarModal">
      <div class="modal-content">
        <h3>{{ editando ? 'Editar' : 'Nuevo' }} Tipo de Habitación</h3>
        <form (ngSubmit)="guardar()">
          <div class="form-group">
            <label>Nombre</label>
            <input type="text" [(ngModel)]="form.nombre" name="nombre" placeholder="Ej: Suite Deluxe" required>
          </div>
          <div class="form-group">
            <label>Capacidad</label>
            <input type="number" [(ngModel)]="form.capacidad" name="capacidad" min="1" required>
          </div>
          <div class="form-group">
            <label>Descripción</label>
            <textarea [(ngModel)]="form.descripcion" name="descripcion" rows="3"></textarea>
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
    .mt-4 { margin-top: 2rem; }
    .tipos-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 1.5rem; }
    .tipo-card { background: white; padding: 1.5rem; border-radius: 15px; box-shadow: 0 4px 15px rgba(0,0,0,0.03); border: 1px solid #f0f0f0; }
    .card-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 1rem; }
    .card-header h4 { margin: 0; color: #2c3e50; font-size: 1.1rem; }
    .cap-badge { background: #fdf2f2; color: #9b1c1c; padding: 0.2rem 0.5rem; border-radius: 4px; font-size: 0.75rem; font-weight: 700; }
    .desc { font-size: 0.85rem; color: #7f8c8d; line-height: 1.5; height: 3rem; overflow: hidden; }
    .card-footer { display: flex; justify-content: flex-end; gap: 0.5rem; margin-top: 1rem; border-top: 1px solid #f0f0f0; padding-top: 1rem; }
    
    /* Reuse Modal styles from usuarios.ts or extract to common */
    .modal { position: fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.5); display:flex; align-items:center; justify-content:center; z-index:2000; }
    .modal-content { background:white; padding:2.5rem; border-radius:20px; width:400px; }
    .form-group { margin-bottom: 1rem; }
    .form-group label { display:block; margin-bottom:0.5rem; font-size:0.8rem; }
    .form-group input, .form-group textarea { width:100%; padding:0.75rem; border:1px solid #ddd; border-radius:8px; }
    .modal-actions { display:flex; justify-content:flex-end; gap:1rem; margin-top:1.5rem; }
    .btn-primary { background: #d4af37; color: #2c3e50; border: none; padding: 0.75rem 1.5rem; border-radius: 8px; cursor: pointer; font-weight: 700; }
    .btn-icon { background: none; border: none; cursor: pointer; color: #95a5a6; padding: 0.4rem; }
    .btn-icon:hover { color: #2c3e50; }
    .btn-icon.delete:hover { color: #e74c3c; }

    [class^="icon-"] { display: inline-block; width: 18px; height: 18px; background: currentColor; -webkit-mask-size: contain; -webkit-mask-repeat: no-repeat; mask-size: contain; }
    .icon-edit { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04c.39-.39.39-1.02 0-1.41l-2.34-2.34c-.39-.39-1.02-.39-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z'/%3E%3C/svg%3E"); }
    .icon-trash { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z'/%3E%3C/svg%3E"); }
  `]
})
export class AdminTiposComponent implements OnInit {
  tipos: TipoHabitacionResponse[] = [];
  mostrarModal = false;
  editando = false;
  form = { idTipo: 0, nombre: '', capacidad: 1, descripcion: '' };

  constructor(private service: AdminService) {}

  ngOnInit() { this.cargar(); }

  cargar() { this.service.obtenerTipos().subscribe(res => this.tipos = res); }

  abrirModal() {
    this.editando = false;
    this.form = { idTipo: 0, nombre: '', capacidad: 1, descripcion: '' };
    this.mostrarModal = true;
  }

  editar(t: TipoHabitacionResponse) {
    this.editando = true;
    this.form = { ...t };
    this.mostrarModal = true;
  }

  eliminar(id: number) {
    if (confirm('¿Eliminar este tipo? No debe estar en uso.')) {
      this.service.eliminarTipo(id).subscribe({
        next: () => this.cargar(),
        error: (err) => alert(err.error?.message || 'Error al eliminar')
      });
    }
  }

  guardar() {
    if (this.editando) {
      this.service.actualizarTipo(this.form.idTipo, this.form).subscribe(() => {
        this.mostrarModal = false;
        this.cargar();
      });
    } else {
      this.service.crearTipo(this.form).subscribe(() => {
        this.mostrarModal = false;
        this.cargar();
      });
    }
  }
}
