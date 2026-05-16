import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RecepcionistaService, ReservaResponse } from '../../../services/recepcionista.service';

@Component({
  selector: 'app-recepcionista-reservas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="filter-bar">
      <div class="search-input">
        <input type="text" [(ngModel)]="filtros.cliente" placeholder="Buscar por cliente..." (keyup.enter)="buscar()">
      </div>
      <div class="date-input">
        <input type="date" [(ngModel)]="filtros.inicio" (change)="buscar()">
      </div>
      <select [(ngModel)]="filtros.estado" (change)="buscar()">
        <option value="">Todos los estados</option>
        <option value="PENDIENTE">Pendiente</option>
        <option value="CONFIRMADA">Confirmada</option>
        <option value="HOSPEDADO">Hospedado</option>
        <option value="COMPLETADA">Completada</option>
        <option value="CANCELADA">Cancelada</option>
      </select>
      <button class="btn-primary" (click)="buscar()">Filtrar</button>
    </div>

    <div class="table-container">
      <table class="admin-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Cliente</th>
            <th>Habitación</th>
            <th>Fechas</th>
            <th>Costo</th>
            <th>Estado</th>
            <th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          <tr *ngFor="let res of reservas">
            <td>#{{ res.idReserva }}</td>
            <td>{{ res.nombreCliente || 'ID: ' + res.idCliente }}</td>
            <td>{{ res.idHabitacion }}</td>
            <td>{{ res.fechaInicio }} - {{ res.fechaFin }}</td>
            <td>\${{ res.costoTotal }}</td>
            <td><span class="badge" [ngClass]="res.estado.toLowerCase()">{{ res.estado }}</span></td>
            <td class="actions">
              <button *ngIf="res.estado === 'CONFIRMADA' || res.estado === 'PENDIENTE'" (click)="doCheckIn(res.idReserva)" title="Check-in" class="action-btn">Check-in</button>
              <button *ngIf="res.estado === 'HOSPEDADO'" (click)="doCheckOut(res.idReserva)" title="Check-out" class="action-btn">Check-out</button>
              <button *ngIf="res.estado !== 'CANCELADA' && res.estado !== 'COMPLETADA'" (click)="cancelar(res.idReserva)" title="Cancelar" class="action-btn cancel">Cancelar</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  `,
  styles: [`
    .filter-bar { display: flex; gap: 1rem; margin-bottom: 2rem; background: #fdfdfd; padding: 1.5rem; border-radius: 10px; border: 1px solid #f0f0f0; }
    .filter-bar input, .filter-bar select { padding: 0.75rem; border: 1px solid #ddd; border-radius: 8px; font-size: 0.9rem; }
    .search-input { flex: 1; }
    .btn-primary { background: #d4af37; color: #1a1a1a; border: none; padding: 0 2rem; border-radius: 8px; font-weight: 600; cursor: pointer; }
    .table-container { background: white; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); overflow: hidden; }
    .admin-table { width: 100%; border-collapse: collapse; }
    .admin-table th { background: #fafafa; padding: 1.25rem; text-align: left; color: #888; font-size: 0.75rem; text-transform: uppercase; letter-spacing: 1px; }
    .admin-table td { padding: 1.25rem; border-bottom: 1px solid #f0f0f0; font-size: 0.9rem; }
    .badge { padding: 0.3rem 0.8rem; border-radius: 20px; font-size: 0.7rem; font-weight: 700; text-transform: uppercase; }
    .badge.pendiente { background: #fff8e1; color: #f57f17; }
    .badge.confirmada { background: #e8f5e9; color: #2e7d32; }
    .badge.hospedado { background: #e3f2fd; color: #1565c0; }
    .badge.completada { background: #f3e5f5; color: #7b1fa2; }
    .badge.cancelada { background: #ffebee; color: #c62828; }
    .actions { display: flex; gap: 0.5rem; }
    .action-btn { padding: 0.4rem 0.8rem; border-radius: 6px; border: 1px solid #ddd; background: white; cursor: pointer; font-size: 0.75rem; transition: all 0.2s; }
    .action-btn:hover { background: #1a1a1a; color: white; border-color: #1a1a1a; }
    .action-btn.cancel:hover { background: #e74c3c; border-color: #e74c3c; }
  `]
})
export class RecepcionistaReservasComponent implements OnInit {
  reservas: ReservaResponse[] = [];
  filtros = {
    cliente: '',
    inicio: '',
    estado: ''
  };

  constructor(private service: RecepcionistaService) {}

  ngOnInit() {
    this.buscar();
  }

  buscar() {
    this.service.buscarReservas(this.filtros).subscribe(res => {
      this.reservas = res;
    });
  }

  doCheckIn(id: number) {
    if (confirm('¿Confirmar Check-in?')) {
      this.service.checkIn(id).subscribe(() => {
        this.buscar();
      });
    }
  }

  doCheckOut(id: number) {
    if (confirm('¿Confirmar Check-out?')) {
      this.service.checkOut(id).subscribe(() => {
        this.buscar();
      });
    }
  }

  cancelar(id: number) {
    if (confirm('¿Seguro que desea cancelar esta reserva?')) {
      this.service.cancelarReserva(id).subscribe(() => {
        this.buscar();
      });
    }
  }
}
