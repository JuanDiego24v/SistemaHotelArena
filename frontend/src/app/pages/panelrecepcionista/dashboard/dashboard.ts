import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RecepcionistaService, ReservaResponse } from '../../../services/recepcionista.service';

@Component({
  selector: 'app-recepcionista-dashboard',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="dashboard-grid">
      <div class="stat-card">
        <span class="stat-label">Check-ins Hoy</span>
        <span class="stat-value">{{ checkinsHoy.length }}</span>
      </div>
      <div class="stat-card">
        <span class="stat-label">Check-outs Hoy</span>
        <span class="stat-value">--</span>
      </div>
      <div class="stat-card">
        <span class="stat-label">Ocupación</span>
        <span class="stat-value">--%</span>
      </div>
    </div>

    <div class="section-container mt-4">
      <h3 class="section-title">Llegadas del Día</h3>
      <div class="table-wrapper">
        <table class="admin-table">
          <thead>
            <tr>
              <th>Reserva</th>
              <th>Cliente</th>
              <th>Habitación</th>
              <th>Estado</th>
              <th>Acciones</th>
            </tr>
          </thead>
          <tbody>
            <tr *ngFor="let res of checkinsHoy">
              <td>#{{ res.idReserva }}</td>
              <td>{{ res.nombreCliente || 'Cliente ID: ' + res.idCliente }}</td>
              <td>{{ res.idHabitacion }}</td>
              <td><span class="badge" [ngClass]="res.estado.toLowerCase()">{{ res.estado }}</span></td>
              <td>
                <button (click)="doCheckIn(res.idReserva)" class="btn-small">Check-in</button>
              </td>
            </tr>
            <tr *ngIf="checkinsHoy.length === 0">
              <td colspan="5" class="text-center">No hay check-ins programados para hoy.</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  `,
  styles: [`
    .dashboard-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 1.5rem; }
    .stat-card { background: white; padding: 1.5rem; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); display: flex; flex-direction: column; }
    .stat-label { color: #888; font-size: 0.85rem; text-transform: uppercase; letter-spacing: 1px; }
    .stat-value { font-size: 2rem; font-weight: 700; color: #1a1a1a; }
    .section-container { background: white; padding: 2rem; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); }
    .section-title { font-family: 'Cormorant Garamond', serif; font-size: 1.5rem; margin-bottom: 1.5rem; }
    .admin-table { width: 100%; border-collapse: collapse; }
    .admin-table th { text-align: left; padding: 1rem; border-bottom: 2px solid #f0f0f0; color: #888; font-size: 0.8rem; text-transform: uppercase; }
    .admin-table td { padding: 1rem; border-bottom: 1px solid #f0f0f0; }
    .badge { padding: 0.25rem 0.75rem; border-radius: 20px; font-size: 0.75rem; font-weight: 600; }
    .badge.pendiente { background: #fff8e1; color: #f57f17; }
    .badge.confirmada { background: #e8f5e9; color: #2e7d32; }
    .btn-small { background: #1a1a1a; color: white; border: none; padding: 0.4rem 0.8rem; border-radius: 6px; cursor: pointer; font-size: 0.8rem; }
    .mt-4 { margin-top: 2rem; }
    .text-center { text-align: center; color: #888; padding: 2rem; }
  `]
})
export class RecepcionistaDashboardComponent implements OnInit {
  checkinsHoy: ReservaResponse[] = [];

  constructor(private service: RecepcionistaService) {}

  ngOnInit() {
    this.cargarHoy();
  }

  cargarHoy() {
    this.service.obtenerReservasHoy().subscribe(res => {
      this.checkinsHoy = res;
    });
  }

  doCheckIn(id: number) {
    this.service.checkIn(id).subscribe(() => {
      alert('Check-in realizado con éxito');
      this.cargarHoy();
    });
  }
}
