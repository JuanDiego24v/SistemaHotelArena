import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { forkJoin, catchError, of } from 'rxjs';
import { ClienteService, ClienteResponse } from '../../../services/cliente.service';
import { ReservaService, ReservaResponse } from '../../../services/reserva.service';
import { ServicioHotelService, SolicitudServicioResponse } from '../../../services/servicio-hotel.service';

@Component({
  selector: 'app-inicio-usuario',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './inicio.html',
  styleUrls: ['./inicio.css']
})
export class InicioUsuarioComponent implements OnInit {
  cliente: ClienteResponse | null = null;
  reservaActiva: ReservaResponse | null = null;
  solicitudesRecientes: SolicitudServicioResponse[] = [];
  pagosPendientesCount: number = 0;
  loading: boolean = true;

  constructor(
    private clienteService: ClienteService,
    private reservaService: ReservaService,
    private servicioService: ServicioHotelService
  ) {}

  ngOnInit() {
    forkJoin({
      perfil: this.clienteService.obtenerMiPerfil().pipe(catchError(() => of(null))),
      reservas: this.reservaService.obtenerMisReservas().pipe(catchError(() => of([]))),
      solicitudes: this.servicioService.obtenerMisSolicitudes().pipe(catchError(() => of([])))
    }).subscribe(data => {
      this.cliente = data.perfil;

      const reservas = data.reservas as ReservaResponse[];
      this.reservaActiva = reservas.find(
        r => r.estado === 'CONFIRMADA' || r.estado === 'HOSPEDADO'
      ) ?? null;
      this.pagosPendientesCount = reservas.filter(r => r.estado === 'PENDIENTE').length;

      const solicitudes = data.solicitudes as SolicitudServicioResponse[];
      this.solicitudesRecientes = [...solicitudes]
        .sort((a, b) => new Date(b.fechaSolicitud).getTime() - new Date(a.fechaSolicitud).getTime())
        .slice(0, 4);

      const solicitudesPendientes = solicitudes.filter(
        s => (s.estado === 'PENDIENTE' || s.estado === 'ACEPTADA') && s.costoTotal != null && s.costoTotal > 0
      ).length;
      this.pagosPendientesCount += solicitudesPendientes;

      this.loading = false;
    });
  }

  get nombreCompleto(): string {
    if (!this.cliente) return '';
    return `${this.cliente.nombre} ${this.cliente.apellido}`;
  }

  estadoBadgeClass(estado: string): string {
    const map: Record<string, string> = {
      PENDIENTE: 'badge-pendiente',
      CONFIRMADA: 'badge-confirmada',
      HOSPEDADO: 'badge-hospedado',
      CANCELADA: 'badge-cancelada',
      COMPLETADA: 'badge-completada',
      ACEPTADA: 'badge-aceptada',
      RECHAZADA: 'badge-rechazada',
      EN_CURSO: 'badge-en-curso'
    };
    return map[estado] ?? 'badge-pendiente';
  }

  formatFecha(fecha: string): string {
    if (!fecha) return '';
    const d = new Date(fecha.includes('T') ? fecha : fecha + 'T00:00:00');
    return d.toLocaleDateString('es-PE', { day: 'numeric', month: 'long', year: 'numeric' });
  }

  noches(inicio: string, fin: string): number {
    const d1 = new Date(inicio + 'T00:00:00');
    const d2 = new Date(fin + 'T00:00:00');
    return Math.round((d2.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24));
  }
}
