import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AdminService, ReporteOcupacion } from '../../../services/admin.service';

@Component({
  selector: 'app-admin-reportes',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-info">
          <span class="label">Ocupación Actual</span>
          <span class="value">{{ ocupacion?.porcentaje | number:'1.0-1' }}%</span>
        </div>
        <div class="progress-bar">
          <div class="fill" [style.width.%]="ocupacion?.porcentaje"></div>
        </div>
        <span class="subtext">{{ ocupacion?.ocupadas }} de {{ ocupacion?.total }} habitaciones</span>
      </div>

      <div class="stat-card">
        <div class="stat-info">
          <span class="label">Ingresos (30 días)</span>
          <span class="value">\${{ ingresos || 0 }}</span>
        </div>
        <div class="trend positive">↑ 12% vs mes anterior</div>
      </div>

      <div class="stat-card">
        <div class="stat-info">
          <span class="label">Reservas Totales</span>
          <span class="value">{{ reservasPorFecha.length }}</span>
        </div>
        <div class="trend">En periodo seleccionado</div>
      </div>
    </div>

    <div class="charts-container mt-4">
      <div class="chart-card">
        <h4 class="card-title">Tendencia de Reservas</h4>
        <div class="placeholder-chart">
          <!-- Aquí iría un componente de Chart.js o similar -->
          <div class="bars">
            <div class="bar" *ngFor="let r of reservasPorFecha" [style.height.px]="r.cantidad * 20" [title]="r.fecha"></div>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 2rem; }
    .stat-card { background: white; padding: 2rem; border-radius: 20px; box-shadow: 0 4px 20px rgba(0,0,0,0.03); display: flex; flex-direction: column; gap: 1rem; }
    .stat-info { display: flex; flex-direction: column; }
    .label { font-size: 0.85rem; color: #7f8c8d; text-transform: uppercase; letter-spacing: 1px; }
    .value { font-size: 2.5rem; font-weight: 800; color: #2c3e50; }
    .progress-bar { height: 8px; background: #ecf0f1; border-radius: 4px; overflow: hidden; }
    .fill { height: 100%; background: #d4af37; transition: width 1s ease-in-out; }
    .subtext { font-size: 0.8rem; color: #95a5a6; }
    .trend { font-size: 0.8rem; font-weight: 600; color: #7f8c8d; }
    .trend.positive { color: #2ecc71; }
    .mt-4 { margin-top: 2rem; }
    .chart-card { background: white; padding: 2rem; border-radius: 20px; box-shadow: 0 4px 20px rgba(0,0,0,0.03); }
    .card-title { margin-bottom: 2rem; color: #2c3e50; }
    .placeholder-chart { height: 200px; display: flex; align-items: flex-end; justify-content: center; border-bottom: 2px solid #ecf0f1; padding-bottom: 10px; }
    .bars { display: flex; gap: 1rem; align-items: flex-end; height: 100%; }
    .bar { width: 30px; background: #d4af37; border-radius: 4px 4px 0 0; transition: height 0.5s; cursor: pointer; }
    .bar:hover { background: #2c3e50; }
  `]
})
export class AdminReportesComponent implements OnInit {
  ocupacion?: ReporteOcupacion;
  ingresos: number = 0;
  reservasPorFecha: any[] = [];

  constructor(private service: AdminService) {}

  ngOnInit() {
    this.service.obtenerOcupacion().subscribe(res => this.ocupacion = res);
    
    // Simular rango de 30 días
    const hoy = new Date().toISOString().split('T')[0];
    const haceMes = new Date(Date.now() - 30 * 24 * 60 * 60 * 1000).toISOString().split('T')[0];
    
    this.service.obtenerIngresos(haceMes, hoy).subscribe((res: any) => this.ingresos = res.total);
    this.service.obtenerReservasPorFecha().subscribe(res => this.reservasPorFecha = res);
  }
}
