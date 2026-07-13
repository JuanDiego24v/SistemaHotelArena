import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RecepcionistaService, ReservaResponse } from '../../../services/recepcionista.service';
import { AdminService, ReporteOcupacion } from '../../../services/admin.service';
import { ServicioHotelService, SolicitudServicioResponse } from '../../../services/servicio-hotel.service';
import { forkJoin } from 'rxjs';

@Component({
  selector: 'app-recepcionista-dashboard',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="dash-header">
      <h2 class="dash-title">Panel de Recepción</h2>
      <span class="dash-date">{{ hoy }}</span>
    </div>

    <div class="stats-grid">
      <div class="stat-card accent-blue">
        <div class="card-icon">📥</div>
        <span class="stat-label">Llegadas hoy</span>
        <span class="stat-value">{{ checkinsHoy.length }}</span>
      </div>
      <div class="stat-card accent-gold">
        <div class="card-icon">📤</div>
        <span class="stat-label">Salidas hoy</span>
        <span class="stat-value">{{ checkoutsHoy.length }}</span>
      </div>
      <div class="stat-card accent-green">
        <div class="card-icon">🏨</div>
        <span class="stat-label">Ocupación</span>
        <span class="stat-value">{{ ocupacion ? (ocupacion.porcentaje | number:'1.0-1') + '%' : '--' }}</span>
        <span class="stat-sub" *ngIf="ocupacion">{{ ocupacion.ocupadas }} de {{ ocupacion.total }} hab.</span>
      </div>
      <div class="stat-card accent-orange">
        <div class="card-icon">🔔</div>
        <span class="stat-label">Solicitudes pendientes</span>
        <span class="stat-value">{{ solicitudesPendientes.length }}</span>
      </div>
    </div>

    <div class="sections-row mt-4">
      <div class="section-container">
        <h3 class="section-title">Llegadas del día</h3>
        <div class="table-wrapper">
          <table class="dash-table">
            <thead>
              <tr>
                <th>Reserva</th>
                <th>Cliente</th>
                <th>Habitación</th>
                <th>Estado</th>
                <th>Acción</th>
              </tr>
            </thead>
            <tbody>
              <tr *ngFor="let res of checkinsHoy">
                <td>#{{ res.idReserva }}</td>
                <td>{{ res.nombreCliente || 'ID ' + res.idCliente }}</td>
                <td>{{ res.idHabitacion }}</td>
                <td><span class="badge" [ngClass]="badgeClass(res.estado)">{{ res.estado }}</span></td>
                <td>
                  <button
                    class="btn-action"
                    [class.btn-primary]="!checkinDone.has(res.idReserva)"
                    [class.btn-done]="checkinDone.has(res.idReserva)"
                    [disabled]="checkinDone.has(res.idReserva)"
                    (click)="doCheckIn(res.idReserva)"
                  >
                    {{ checkinDone.has(res.idReserva) ? '✓ Hospedado' : 'Check-in' }}
                  </button>
                </td>
              </tr>
              <tr *ngIf="checkinsHoy.length === 0">
                <td colspan="5" class="empty-row">No hay llegadas programadas para hoy.</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <div class="section-container">
        <h3 class="section-title">Salidas del día</h3>
        <div class="table-wrapper">
          <table class="dash-table">
            <thead>
              <tr>
                <th>Reserva</th>
                <th>Cliente</th>
                <th>Habitación</th>
                <th>Estado</th>
                <th>Acción</th>
              </tr>
            </thead>
            <tbody>
              <tr *ngFor="let res of checkoutsHoy">
                <td>#{{ res.idReserva }}</td>
                <td>{{ res.nombreCliente || 'ID ' + res.idCliente }}</td>
                <td>{{ res.idHabitacion }}</td>
                <td><span class="badge" [ngClass]="badgeClass(res.estado)">{{ res.estado }}</span></td>
                <td>
                  <button
                    class="btn-action"
                    [class.btn-secondary]="!checkoutDone.has(res.idReserva)"
                    [class.btn-done]="checkoutDone.has(res.idReserva)"
                    [disabled]="checkoutDone.has(res.idReserva)"
                    (click)="doCheckOut(res.idReserva)"
                  >
                    {{ checkoutDone.has(res.idReserva) ? '✓ Completado' : 'Check-out' }}
                  </button>
                </td>
              </tr>
              <tr *ngIf="checkoutsHoy.length === 0">
                <td colspan="5" class="empty-row">No hay salidas pendientes para hoy.</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <div class="section-container mt-4">
      <h3 class="section-title">Solicitudes de servicio pendientes</h3>
      <div class="table-wrapper">
        <table class="dash-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Servicio</th>
              <th>Reserva</th>
              <th>Costo</th>
              <th>Fecha</th>
              <th>Acciones</th>
            </tr>
          </thead>
          <tbody>
            <tr *ngFor="let s of solicitudesPendientes">
              <td>#{{ s.idSolicitud }}</td>
              <td>{{ s.servicio.nombre }}</td>
              <td>#{{ s.idReserva }}</td>
              <td>{{ s.costoTotal != null ? 'S/ ' + (s.costoTotal | number:'1.2-2') : '—' }}</td>
              <td>{{ formatFecha(s.fechaSolicitud) }}</td>
              <td class="actions-cell">
                <button
                  class="btn-action btn-primary"
                  [disabled]="procesando === s.idSolicitud"
                  (click)="aceptar(s.idSolicitud)"
                >
                  Aceptar
                </button>
                <button
                  class="btn-action btn-danger"
                  [disabled]="procesando === s.idSolicitud"
                  (click)="rechazar(s.idSolicitud)"
                >
                  Rechazar
                </button>
              </td>
            </tr>
            <tr *ngIf="solicitudesPendientes.length === 0">
              <td colspan="6" class="empty-row">No hay solicitudes pendientes de revisión.</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  `,
  styles: [`
    .dash-header { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 2rem; }
    .dash-title { font-family: 'Cormorant Garamond', serif; font-size: 2rem; color: #2c3e50; margin: 0; }
    .dash-date { font-size: 0.85rem; color: #95a5a6; }

    .stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(180px, 1fr)); gap: 1.25rem; }
    .stat-card { background: white; padding: 1.5rem; border-radius: 16px; box-shadow: 0 4px 20px rgba(0,0,0,0.04); display: flex; flex-direction: column; gap: 0.4rem; border-top: 4px solid transparent; }
    .accent-blue { border-top-color: #3498db; }
    .accent-gold { border-top-color: #d4af37; }
    .accent-green { border-top-color: #2ecc71; }
    .accent-orange { border-top-color: #e67e22; }
    .card-icon { font-size: 1.4rem; }
    .stat-label { font-size: 0.75rem; color: #7f8c8d; text-transform: uppercase; letter-spacing: 1px; font-weight: 600; }
    .stat-value { font-size: 2rem; font-weight: 800; color: #2c3e50; line-height: 1.1; }
    .stat-sub { font-size: 0.78rem; color: #95a5a6; }

    .mt-4 { margin-top: 2rem; }
    .sections-row { display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem; }
    @media (max-width: 900px) { .sections-row { grid-template-columns: 1fr; } }

    .section-container { background: white; padding: 1.75rem; border-radius: 16px; box-shadow: 0 4px 20px rgba(0,0,0,0.04); }
    .section-title { font-family: 'Cormorant Garamond', serif; font-size: 1.4rem; margin: 0 0 1.25rem 0; color: #2c3e50; }

    .table-wrapper { overflow-x: auto; }
    .dash-table { width: 100%; border-collapse: collapse; }
    .dash-table th { text-align: left; padding: 0.75rem 1rem; border-bottom: 2px solid #f0f0f0; color: #7f8c8d; font-size: 0.75rem; text-transform: uppercase; font-weight: 600; white-space: nowrap; }
    .dash-table td { padding: 0.85rem 1rem; border-bottom: 1px solid #f5f5f5; font-size: 0.9rem; color: #2c3e50; }
    .dash-table tr:last-child td { border-bottom: none; }

    .badge { padding: 0.2rem 0.65rem; border-radius: 20px; font-size: 0.72rem; font-weight: 700; text-transform: uppercase; }
    .badge-pendiente { background: #fff8e1; color: #f57f17; }
    .badge-confirmada { background: #e8f5e9; color: #2e7d32; }
    .badge-hospedado { background: #e3f2fd; color: #1565c0; }
    .badge-cancelada { background: #fce4ec; color: #c62828; }

    .actions-cell { display: flex; gap: 0.5rem; }
    .btn-action { border: none; padding: 0.35rem 0.85rem; border-radius: 8px; cursor: pointer; font-size: 0.8rem; font-weight: 600; transition: opacity 0.2s; }
    .btn-action:disabled { opacity: 0.5; cursor: not-allowed; }
    .btn-primary { background: #2c3e50; color: white; }
    .btn-primary:hover:not(:disabled) { background: #1a252f; }
    .btn-secondary { background: #d4af37; color: white; }
    .btn-secondary:hover:not(:disabled) { background: #b8972e; }
    .btn-danger { background: #e74c3c; color: white; }
    .btn-danger:hover:not(:disabled) { background: #c0392b; }
    .btn-done { background: #2ecc71; color: white; cursor: default; }

    .empty-row { text-align: center; color: #bdc3c7; padding: 2rem !important; font-size: 0.9rem; }
  `]
})
export class RecepcionistaDashboardComponent implements OnInit {
  checkinsHoy: ReservaResponse[] = [];
  checkoutsHoy: ReservaResponse[] = [];
  solicitudesPendientes: SolicitudServicioResponse[] = [];
  ocupacion?: ReporteOcupacion;
  procesando: number | null = null;
  checkinDone = new Set<number>();
  checkoutDone = new Set<number>();
  hoy: string = new Date().toLocaleDateString('es-PE', {
    weekday: 'long', year: 'numeric', month: 'long', day: 'numeric'
  });

  constructor(
    private service: RecepcionistaService,
    private adminService: AdminService,
    private servicioService: ServicioHotelService
  ) {}

  ngOnInit() {
    const fechaHoy = new Date().toISOString().split('T')[0];
    forkJoin({
      checkins: this.service.obtenerReservasHoy(),
      checkouts: this.service.buscarReservas({ estado: 'HOSPEDADO', fin: fechaHoy }),
      solicitudes: this.servicioService.obtenerSolicitudesPendientes(),
      ocupacion: this.adminService.obtenerOcupacion()
    }).subscribe(data => {
      this.checkinsHoy = data.checkins;
      this.checkoutsHoy = data.checkouts;
      this.solicitudesPendientes = data.solicitudes;
      this.ocupacion = data.ocupacion;
    });
  }

  doCheckIn(id: number) {
    this.checkinDone.add(id);
    this.service.checkIn(id).subscribe({
      next: () => {
        setTimeout(() => {
          this.checkinsHoy = this.checkinsHoy.filter(r => r.idReserva !== id);
          this.checkinDone.delete(id);
        }, 1200);
      },
      error: () => { this.checkinDone.delete(id); }
    });
  }

  doCheckOut(id: number) {
    this.checkoutDone.add(id);
    this.service.checkOut(id).subscribe({
      next: () => {
        setTimeout(() => {
          this.checkoutsHoy = this.checkoutsHoy.filter(r => r.idReserva !== id);
          this.checkoutDone.delete(id);
        }, 1200);
      },
      error: () => { this.checkoutDone.delete(id); }
    });
  }

  aceptar(id: number) {
    if (this.procesando) return;
    this.procesando = id;
    this.servicioService.aceptarSolicitud(id).subscribe({
      next: () => {
        this.solicitudesPendientes = this.solicitudesPendientes.filter(s => s.idSolicitud !== id);
        this.procesando = null;
      },
      error: () => { this.procesando = null; }
    });
  }

  rechazar(id: number) {
    if (this.procesando) return;
    this.procesando = id;
    this.servicioService.rechazarSolicitud(id).subscribe({
      next: () => {
        this.solicitudesPendientes = this.solicitudesPendientes.filter(s => s.idSolicitud !== id);
        this.procesando = null;
      },
      error: () => { this.procesando = null; }
    });
  }

  badgeClass(estado: string): string {
    return 'badge-' + estado.toLowerCase();
  }

  formatFecha(fecha: string): string {
    if (!fecha) return '';
    const d = new Date(fecha);
    return d.toLocaleDateString('es-PE', { day: 'numeric', month: 'short', hour: '2-digit', minute: '2-digit' });
  }
}
