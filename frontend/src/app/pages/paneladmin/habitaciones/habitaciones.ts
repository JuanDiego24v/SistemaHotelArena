import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminService, TipoHabitacionResponse } from '../../../services/admin.service';
import { RecepcionistaService } from '../../../services/recepcionista.service';

@Component({
  selector: 'app-admin-habitaciones',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="admin-view-header">
      <h3 class="view-title">Gestión de Habitaciones</h3>
      <button class="btn-primary" (click)="abrirModal()">+ Nueva Habitación</button>
    </div>

    <div class="table-card mt-4">
      <table class="admin-table">
        <thead>
          <tr>
            <th>Número</th>
            <th>Tipo</th>
            <th>Precio</th>
            <th>Estado</th>
            <th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          <tr *ngFor="let hab of habitaciones">
            <td><strong>#{{ hab.numero }}</strong></td>
            <td>{{ hab.tipoHabitacionNombre }}</td>
            <td>\${{ hab.precio }}</td>
            <td>
              <select class="status-select" [ngModel]="hab.estado" (ngModelChange)="cambiarEstado(hab.idHabitacion, $event)">
                <option value="DISPONIBLE">Disponible</option>
                <option value="OCUPADA">Ocupada</option>
                <option value="MANTENIMIENTO">Mantenimiento</option>
              </select>
            </td>
            <td class="actions">
              <button class="btn-icon" (click)="verHistorial(hab.idHabitacion)" title="Ver Historial"><i class="icon-history"></i></button>
              <button class="btn-icon" (click)="editar(hab)" title="Editar"><i class="icon-edit"></i></button>
              <button class="btn-icon delete" (click)="eliminar(hab.idHabitacion)" title="Eliminar"><i class="icon-trash"></i></button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Modal Historial -->
    <div class="modal" *ngIf="historial.length > 0">
      <div class="modal-content large">
        <h3>Historial de Reservas - Habitación</h3>
        <table class="admin-table">
          <thead>
            <tr>
              <th>Reserva</th>
              <th>Cliente</th>
              <th>Periodo</th>
              <th>Costo</th>
              <th>Estado</th>
            </tr>
          </thead>
          <tbody>
            <tr *ngFor="let res of historial">
              <td>#{{ res.idReserva }}</td>
              <td>{{ res.nombreCliente }}</td>
              <td>{{ res.fechaInicio }} - {{ res.fechaFin }}</td>
              <td>\${{ res.costoTotal }}</td>
              <td>{{ res.estado }}</td>
            </tr>
          </tbody>
        </table>
        <div class="modal-actions">
          <button class="btn-primary" (click)="historial = []">Cerrar</button>
        </div>
      </div>
    </div>

    <!-- Modal Crear/Editar -->
    <div class="modal" *ngIf="mostrarModal">
      <div class="modal-content">
        <h3>{{ editando ? 'Editar' : 'Nueva' }} Habitación</h3>
        <form (ngSubmit)="guardar()">
          <div class="form-group">
            <label>Número</label>
            <input type="text" [(ngModel)]="form.numero" name="numero" required>
          </div>
          <div class="form-group">
            <label>Tipo</label>
            <select [(ngModel)]="form.tipoHabitacionId" name="tipoId" required>
              <option *ngFor="let t of tipos" [value]="t.idTipo">{{ t.nombre }}</option>
            </select>
          </div>
          <div class="form-group">
            <label>Precio por Noche</label>
            <input type="number" [(ngModel)]="form.precio" name="precio" required>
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
    .admin-table th { background: #fafafa; padding: 1.2rem; text-align: left; font-size: 0.75rem; text-transform: uppercase; color: #7f8c8d; border-bottom: 2px solid #f0f0f0; }
    .admin-table td { padding: 1.2rem; border-bottom: 1px solid #f0f0f0; }
    .status-select { padding: 0.4rem; border-radius: 6px; border: 1px solid #ddd; font-size: 0.8rem; font-weight: 600; }
    .actions { display: flex; gap: 0.5rem; }
    .btn-icon { background: none; border: none; cursor: pointer; color: #95a5a6; padding: 0.4rem; border-radius: 6px; transition: all 0.2s; }
    .btn-icon:hover { background: #f4f7f6; color: #2c3e50; }
    .btn-icon.delete:hover { color: #e74c3c; }
    .modal { position: fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.5); display:flex; align-items:center; justify-content:center; z-index:2000; }
    .modal-content { background:white; padding:2.5rem; border-radius:20px; width:400px; }
    .modal-content.large { width: 800px; max-height: 80vh; overflow-y: auto; }
    .form-group { margin-bottom: 1rem; }
    .form-group label { display:block; margin-bottom:0.5rem; font-size:0.8rem; }
    .form-group input, .form-group select { width:100%; padding:0.75rem; border:1px solid #ddd; border-radius:8px; }
    .modal-actions { display:flex; justify-content:flex-end; gap:1rem; margin-top:2rem; }
    .btn-primary { background: #d4af37; color: #2c3e50; border: none; padding: 0.8rem 1.5rem; border-radius: 10px; font-weight: 700; cursor: pointer; }
    .mt-4 { margin-top: 2rem; }

    [class^="icon-"] { display: inline-block; width: 18px; height: 18px; background: currentColor; -webkit-mask-size: contain; -webkit-mask-repeat: no-repeat; mask-size: contain; }
    .icon-history { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M13 3c-4.97 0-9 4.03-9 9H1l3.89 3.89.07.14L9 12H6c0-3.87 3.13-7 7-7s7 3.13 7 7-3.13 7-7 7c-1.93 0-3.68-.79-4.94-2.06l-1.42 1.42C8.27 19.99 10.51 21 13 21c4.97 0 9-4.03 9-9s-4.03-9-9-9zm-1 5v5l4.28 2.54.72-1.21-3.5-2.08V8H12z'/%3E%3C/svg%3E"); }
    .icon-edit { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04c.39-.39.39-1.02 0-1.41l-2.34-2.34c-.39-.39-1.02-.39-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z'/%3E%3C/svg%3E"); }
    .icon-trash { -webkit-mask-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24'%3E%3Cpath d='M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z'/%3E%3C/svg%3E"); }
  `]
})
export class AdminHabitacionesComponent implements OnInit {
  habitaciones: any[] = [];
  tipos: TipoHabitacionResponse[] = [];
  historial: any[] = [];
  mostrarModal = false;
  editando = false;
  form = { idHabitacion: 0, numero: '', precio: 0, tipoHabitacionId: 0 };

  constructor(
    private adminService: AdminService,
    private recepService: RecepcionistaService
  ) {}

  ngOnInit() {
    this.cargar();
    this.adminService.obtenerTipos().subscribe(res => this.tipos = res);
  }

  cargar() {
    this.recepService.obtenerHabitaciones().subscribe(res => this.habitaciones = res);
  }

  cambiarEstado(id: number, estado: string) {
    this.recepService.cambiarEstadoHabitacion(id, estado).subscribe(() => this.cargar());
  }

  verHistorial(id: number) {
    this.adminService.obtenerHistorialHabitacion(id).subscribe(res => {
      this.historial = res;
      if (this.historial.length === 0) alert('No hay historial para esta habitación');
    });
  }

  abrirModal() {
    this.editando = false;
    this.form = { idHabitacion: 0, numero: '', precio: 0, tipoHabitacionId: this.tipos[0]?.idTipo || 0 };
    this.mostrarModal = true;
  }

  editar(hab: any) {
    this.editando = true;
    this.form = { 
        idHabitacion: hab.idHabitacion, 
        numero: hab.numero, 
        precio: hab.precio, 
        tipoHabitacionId: hab.tipoHabitacionId 
    };
    this.mostrarModal = true;
  }

  eliminar(id: number) {
    if (confirm('¿Seguro que desea eliminar esta habitación?')) {
      this.adminService.eliminarHabitacion(id).subscribe(() => this.cargar());
    }
  }

  guardar() {
    if (this.editando) {
      this.adminService.actualizarHabitacion(this.form.idHabitacion, this.form).subscribe(() => {
        this.mostrarModal = false;
        this.cargar();
      });
    } else {
      this.adminService.crearHabitacion(this.form).subscribe(() => {
        this.mostrarModal = false;
        this.cargar();
      });
    }
  }
}
