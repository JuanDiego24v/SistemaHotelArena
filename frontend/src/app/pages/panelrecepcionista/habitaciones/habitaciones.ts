import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RecepcionistaService } from '../../../services/recepcionista.service';

@Component({
  selector: 'app-recepcionista-habitaciones',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="status-legend">
      <div class="legend-item"><span class="dot disponible"></span> Disponible</div>
      <div class="legend-item"><span class="dot ocupada"></span> Ocupada</div>
      <div class="legend-item"><span class="dot mantenimiento"></span> Mantenimiento</div>
    </div>

    <div class="habitaciones-grid">
      <div class="room-card" *ngFor="let hab of habitaciones" [ngClass]="hab.estado.toLowerCase()">
        <div class="room-number">{{ hab.numero }}</div>
        <div class="room-type">{{ hab.tipoHabitacionNombre }}</div>
        <div class="room-status">{{ hab.estado }}</div>
        
        <div class="room-actions">
          <button (click)="cambiarEstado(hab.idHabitacion, 'DISPONIBLE')" *ngIf="hab.estado !== 'DISPONIBLE'">Liberar</button>
          <button (click)="cambiarEstado(hab.idHabitacion, 'MANTENIMIENTO')" *ngIf="hab.estado === 'DISPONIBLE'">Mantenimiento</button>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .status-legend { display: flex; gap: 2rem; margin-bottom: 2rem; background: white; padding: 1rem 2rem; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); }
    .legend-item { display: flex; align-items: center; gap: 0.5rem; font-size: 0.9rem; color: #555; }
    .dot { width: 12px; height: 12px; border-radius: 50%; }
    .dot.disponible { background: #2ecc71; }
    .dot.ocupada { background: #e74c3c; }
    .dot.mantenimiento { background: #f1c40f; }

    .habitaciones-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(180px, 1fr)); gap: 1.5rem; }
    .room-card { background: white; border-radius: 15px; padding: 1.5rem; text-align: center; border: 1px solid #f0f0f0; transition: all 0.3s; position: relative; overflow: hidden; }
    .room-card::before { content: ''; position: absolute; top: 0; left: 0; width: 100%; height: 5px; }
    
    .room-card.disponible::before { background: #2ecc71; }
    .room-card.ocupada::before { background: #e74c3c; }
    .room-card.mantenimiento::before { background: #f1c40f; }

    .room-number { font-size: 2rem; font-weight: 700; color: #1a1a1a; margin-bottom: 0.5rem; }
    .room-type { font-size: 0.8rem; color: #888; text-transform: uppercase; margin-bottom: 1rem; }
    .room-status { font-size: 0.75rem; font-weight: 700; text-transform: uppercase; margin-bottom: 1.5rem; }

    .room-actions { display: flex; flex-direction: column; gap: 0.5rem; }
    .room-actions button { padding: 0.5rem; border-radius: 6px; border: 1px solid #ddd; background: #fafafa; cursor: pointer; font-size: 0.75rem; transition: all 0.2s; }
    .room-actions button:hover { background: #1a1a1a; color: white; }
  `]
})
export class RecepcionistaHabitacionesComponent implements OnInit {
  habitaciones: any[] = [];

  constructor(private service: RecepcionistaService) {}

  ngOnInit() {
    this.cargar();
  }

  cargar() {
    this.service.obtenerHabitaciones().subscribe(res => {
      this.habitaciones = res;
    });
  }

  cambiarEstado(id: number, estado: string) {
    this.service.cambiarEstadoHabitacion(id, estado).subscribe(() => {
      this.cargar();
    });
  }
}
