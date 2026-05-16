import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RecepcionistaService, ClienteResponse } from '../../../services/recepcionista.service';

@Component({
  selector: 'app-recepcionista-clientes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="search-bar">
      <input type="text" [(ngModel)]="searchQuery" placeholder="Buscar por nombre, DNI o correo..." (keyup.enter)="buscar()">
      <button class="btn-primary" (click)="buscar()">Buscar</button>
    </div>

    <div class="clientes-grid">
      <div class="cliente-card" *ngFor="let cli of clientes">
        <div class="cliente-header">
          <div class="avatar">{{ cli.nombre.charAt(0) }}</div>
          <div class="info">
            <h4>{{ cli.nombre }} {{ cli.apellido }}</h4>
            <p>{{ cli.correo }}</p>
          </div>
        </div>
        <div class="cliente-body">
          <div class="detail"><span>DNI:</span> {{ cli.documento }}</div>
          <div class="detail"><span>Tel:</span> {{ cli.telefono }}</div>
        </div>
        <div class="cliente-footer">
          <button class="btn-outline" (click)="verHistorial(cli.id)">Historial de Reservas</button>
        </div>
      </div>
    </div>

    <div class="modal" *ngIf="historial.length > 0">
      <div class="modal-content">
        <div class="modal-header">
          <h3>Historial de Reservas</h3>
          <button class="close-btn" (click)="historial = []">×</button>
        </div>
        <table class="admin-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Fechas</th>
              <th>Estado</th>
              <th>Total</th>
            </tr>
          </thead>
          <tbody>
            <tr *ngFor="let res of historial">
              <td>#{{ res.idReserva }}</td>
              <td>{{ res.fechaInicio }} a {{ res.fechaFin }}</td>
              <td><span class="badge" [ngClass]="res.estado.toLowerCase()">{{ res.estado }}</span></td>
              <td>\${{ res.costoTotal }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  `,
  styles: [`
    .search-bar { display: flex; gap: 1rem; margin-bottom: 2.5rem; }
    .search-bar input { flex: 1; padding: 1rem; border: 1px solid #ddd; border-radius: 12px; font-size: 1rem; }
    .btn-primary { background: #d4af37; color: #1a1a1a; border: none; padding: 0 2.5rem; border-radius: 12px; font-weight: 600; cursor: pointer; }
    .clientes-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 1.5rem; }
    .cliente-card { background: white; border-radius: 15px; padding: 1.5rem; box-shadow: 0 4px 15px rgba(0,0,0,0.05); border: 1px solid #f0f0f0; }
    .cliente-header { display: flex; gap: 1rem; align-items: center; margin-bottom: 1.5rem; }
    .avatar { width: 50px; height: 50px; background: #f0f0f0; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-weight: 700; color: #d4af37; font-size: 1.2rem; }
    .info h4 { margin: 0; font-size: 1.1rem; color: #1a1a1a; }
    .info p { margin: 0; font-size: 0.85rem; color: #888; }
    .cliente-body { margin-bottom: 1.5rem; }
    .detail { font-size: 0.9rem; margin-bottom: 0.5rem; color: #555; }
    .detail span { font-weight: 600; color: #1a1a1a; width: 40px; display: inline-block; }
    .btn-outline { width: 100%; padding: 0.75rem; background: transparent; border: 1px solid #d4af37; color: #d4af37; border-radius: 8px; cursor: pointer; font-weight: 600; transition: all 0.3s; }
    .btn-outline:hover { background: #d4af37; color: #1a1a1a; }
    .modal { position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); display: flex; align-items: center; justify-content: center; z-index: 1000; }
    .modal-content { background: white; width: 90%; max-width: 700px; border-radius: 20px; padding: 2rem; position: relative; }
    .modal-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 2rem; }
    .close-btn { background: none; border: none; font-size: 2rem; cursor: pointer; color: #888; }
    .admin-table { width: 100%; border-collapse: collapse; }
    .admin-table th { text-align: left; padding: 1rem; border-bottom: 2px solid #f0f0f0; color: #888; }
    .admin-table td { padding: 1rem; border-bottom: 1px solid #f0f0f0; }
    .badge { padding: 0.2rem 0.6rem; border-radius: 20px; font-size: 0.7rem; font-weight: 700; }
    .badge.confirmada { background: #e8f5e9; color: #2e7d32; }
  `]
})
export class RecepcionistaClientesComponent implements OnInit {
  clientes: ClienteResponse[] = [];
  searchQuery: string = '';
  historial: any[] = [];

  constructor(private service: RecepcionistaService) {}

  ngOnInit() {
    this.buscar();
  }

  buscar() {
    this.service.buscarClientes(this.searchQuery).subscribe(res => {
      this.clientes = res;
    });
  }

  verHistorial(id: number) {
    this.service.obtenerHistorialCliente(id).subscribe(res => {
      this.historial = res;
      if (res.length === 0) alert('Este cliente no tiene reservas registradas.');
    });
  }
}
