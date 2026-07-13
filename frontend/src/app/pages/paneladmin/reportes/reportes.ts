import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AdminService, ReporteOcupacion } from '../../../services/admin.service';

@Component({
  selector: 'app-admin-reportes',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="dash-header">
      <h2 class="dash-title">Panel de Control</h2>
      <span class="dash-date">{{ hoy }}</span>
    </div>

    <div class="stats-grid">
      <div class="stat-card accent-gold">
        <div class="card-icon">🏨</div>
        <div class="stat-info">
          <span class="label">Ocupación Actual</span>
          <span class="value">{{ ocupacion ? (ocupacion.porcentaje | number:'1.0-1') + '%' : '—' }}</span>
        </div>
        <div class="progress-bar">
          <div class="fill" [style.width.%]="ocupacion?.porcentaje ?? 0"></div>
        </div>
        <span class="subtext">{{ ocupacion?.ocupadas ?? 0 }} ocupadas · {{ disponibles }} disponibles</span>
      </div>

      <div class="stat-card accent-green">
        <div class="card-icon">💰</div>
        <div class="stat-info">
          <span class="label">Ingresos (30 días)</span>
          <span class="value">S/ {{ ingresos | number:'1.0-0' }}</span>
        </div>
        <div class="trend" [ngClass]="tendencia >= 0 ? 'positive' : 'negative'">
          {{ tendencia >= 0 ? '↑' : '↓' }} {{ tendencia | number:'1.0-1' }}% vs mes anterior
        </div>
      </div>

      <div class="stat-card accent-blue">
        <div class="card-icon">📋</div>
        <div class="stat-info">
          <span class="label">Reservas del Periodo</span>
          <span class="value">{{ totalReservas }}</span>
        </div>
        <div class="trend">Últimos 30 días</div>
      </div>

      <div class="stat-card accent-teal">
        <div class="card-icon">🛏</div>
        <div class="stat-info">
          <span class="label">Habitaciones Totales</span>
          <span class="value">{{ ocupacion?.total ?? '—' }}</span>
        </div>
        <div class="trend">{{ disponibles }} disponibles ahora</div>
      </div>
    </div>

    <div class="chart-card mt-4">
      <div class="chart-header">
        <h4 class="card-title">Reservas por día (últimos 30 días)</h4>
        <span class="chart-legend">Cada barra = cantidad de reservas ese día</span>
      </div>

      <div *ngIf="reservasPorFecha.length === 0" class="chart-empty">Sin datos de reservas en el periodo.</div>

      <div *ngIf="reservasPorFecha.length > 0" class="chart-area">
        <div class="chart-bars">
          <div class="bar-wrap" *ngFor="let r of reservasPorFecha" [title]="r.fecha + ': ' + r.cantidad + ' reservas'">
            <div class="bar" [style.height.%]="barHeight(r.cantidad)">
              <span class="bar-val" *ngIf="r.cantidad > 0">{{ r.cantidad }}</span>
            </div>
            <span class="bar-label">{{ formatFecha(r.fecha) }}</span>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .dash-header { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 2rem; }
    .dash-title { font-family: 'Cormorant Garamond', serif; font-size: 2rem; color: #2c3e50; margin: 0; }
    .dash-date { font-size: 0.85rem; color: #95a5a6; }

    .stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 1.5rem; }
    .stat-card { background: white; padding: 1.75rem; border-radius: 16px; box-shadow: 0 4px 20px rgba(0,0,0,0.04); display: flex; flex-direction: column; gap: 0.75rem; border-top: 4px solid transparent; }
    .accent-gold { border-top-color: #d4af37; }
    .accent-green { border-top-color: #2ecc71; }
    .accent-blue { border-top-color: #3498db; }
    .accent-teal { border-top-color: #1abc9c; }
    .card-icon { font-size: 1.5rem; }
    .stat-info { display: flex; flex-direction: column; }
    .label { font-size: 0.75rem; color: #7f8c8d; text-transform: uppercase; letter-spacing: 1px; font-weight: 600; }
    .value { font-size: 2.2rem; font-weight: 800; color: #2c3e50; line-height: 1.1; }
    .progress-bar { height: 6px; background: #ecf0f1; border-radius: 3px; overflow: hidden; }
    .fill { height: 100%; background: #d4af37; border-radius: 3px; transition: width 0.8s ease; }
    .subtext { font-size: 0.78rem; color: #95a5a6; }
    .trend { font-size: 0.8rem; font-weight: 600; color: #95a5a6; }
    .trend.positive { color: #2ecc71; }
    .trend.negative { color: #e74c3c; }

    .mt-4 { margin-top: 2rem; }
    .chart-card { background: white; padding: 2rem; border-radius: 16px; box-shadow: 0 4px 20px rgba(0,0,0,0.04); }
    .chart-header { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 1.5rem; }
    .card-title { margin: 0; color: #2c3e50; font-size: 1rem; font-weight: 700; }
    .chart-legend { font-size: 0.75rem; color: #95a5a6; }
    .chart-empty { color: #bdc3c7; text-align: center; padding: 2rem; font-size: 0.9rem; }
    .chart-area { overflow-x: auto; padding-bottom: 0.5rem; }
    .chart-bars { display: flex; align-items: flex-end; gap: 6px; height: 160px; min-width: min-content; border-bottom: 2px solid #f0f0f0; padding-bottom: 0; }
    .bar-wrap { display: flex; flex-direction: column; align-items: center; gap: 4px; flex: 1; min-width: 28px; max-width: 48px; height: 100%; justify-content: flex-end; }
    .bar { width: 100%; background: #d4af37; border-radius: 4px 4px 0 0; transition: height 0.5s ease; position: relative; min-height: 4px; display: flex; align-items: flex-start; justify-content: center; }
    .bar:hover { background: #2c3e50; }
    .bar-val { font-size: 9px; font-weight: 700; color: white; padding-top: 3px; }
    .bar-label { font-size: 9px; color: #aaa; text-align: center; white-space: nowrap; }
  `]
})
export class AdminReportesComponent implements OnInit {
  ocupacion?: ReporteOcupacion;
  ingresos: number = 0;
  tendencia: number = 0;
  reservasPorFecha: any[] = [];
  hoy: string = new Date().toLocaleDateString('es-PE', {
    weekday: 'long', year: 'numeric', month: 'long', day: 'numeric'
  });

  get disponibles(): number {
    return this.ocupacion ? this.ocupacion.total - this.ocupacion.ocupadas : 0;
  }

  get totalReservas(): number {
    return this.reservasPorFecha.reduce((acc: number, r: any) => acc + (r.cantidad ?? 0), 0);
  }

  constructor(private service: AdminService) {}

  ngOnInit() {
    this.service.obtenerOcupacion().subscribe(res => this.ocupacion = res);

    const fechaHoy = new Date().toISOString().split('T')[0];
    const haceMes = new Date(Date.now() - 30 * 24 * 60 * 60 * 1000).toISOString().split('T')[0];
    const haceDosMeses = new Date(Date.now() - 60 * 24 * 60 * 60 * 1000).toISOString().split('T')[0];

    this.service.obtenerIngresos(haceMes, fechaHoy).subscribe((res: any) => {
      this.ingresos = res.total ?? 0;
      this.service.obtenerIngresos(haceDosMeses, haceMes).subscribe((prev: any) => {
        const anterior = prev.total ?? 0;
        this.tendencia = anterior > 0 ? ((this.ingresos - anterior) / anterior) * 100 : 0;
      });
    });

    this.service.obtenerReservasPorFecha().subscribe(res => this.reservasPorFecha = res);
  }

  barHeight(cantidad: number): number {
    const max = Math.max(...this.reservasPorFecha.map((r: any) => r.cantidad ?? 0), 1);
    return Math.round((cantidad / max) * 100);
  }

  formatFecha(fecha: string): string {
    if (!fecha) return '';
    const d = new Date(fecha + 'T00:00:00');
    return d.toLocaleDateString('es-PE', { month: 'short', day: 'numeric' });
  }
}
