import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PagoService, PagoResponse } from '../../../services/pago.service';
import { ReservaService, ReservaResponse } from '../../../services/reserva.service';
import { ServicioHotelService, SolicitudServicioResponse } from '../../../services/servicio-hotel.service';
import { forkJoin } from 'rxjs';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-pagos',
  templateUrl: './pagos.html',
  styleUrls: ['./pagos.css'],
  standalone: true,
  imports: [CommonModule, RouterModule]
})
export class HistorialPagosComponent implements OnInit {
  pagosHistorial: PagoResponse[] = [];
  reservasPendientes: ReservaResponse[] = [];
  solicitudesPendientesPago: SolicitudServicioResponse[] = [];
  procesandoPagoId: number | null = null;
  procesandoSolicitudId: number | null = null;
  loading: boolean = true;
  error: string | null = null;

  constructor(
    private pagoService: PagoService,
    private reservaService: ReservaService,
    private servicioHotelService: ServicioHotelService
  ) {}

  ngOnInit(): void {
    forkJoin({
      pagos: this.pagoService.obtenerMisPagos(),
      reservas: this.reservaService.obtenerMisReservas(),
      solicitudes: this.servicioHotelService.obtenerMisSolicitudes()
    }).subscribe({
      next: (data) => {
        this.pagosHistorial = data.pagos;
        this.reservasPendientes = data.reservas.filter(r => r.estado === 'PENDIENTE');
        this.solicitudesPendientesPago = data.solicitudes.filter(
          s => (s.estado === 'PENDIENTE' || s.estado === 'ACEPTADA') && s.costoTotal != null && s.costoTotal > 0
        );
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar tus pagos. Intenta nuevamente más tarde.';
        this.loading = false;
      }
    });
  }

  iniciarPago(reservaId: number): void {
    if (this.procesandoPagoId) return;
    this.procesandoPagoId = reservaId;
    this.pagoService.procesarPagoStripe(reservaId).subscribe({
      next: () => {
        this.procesandoPagoId = null;
        this.ngOnInit();
      },
      error: () => {
        alert('Error al procesar el pago con Stripe. Intenta nuevamente.');
        this.procesandoPagoId = null;
      }
    });
  }

  iniciarPagoSolicitud(solicitudId: number): void {
    if (this.procesandoSolicitudId) return;
    this.procesandoSolicitudId = solicitudId;
    this.pagoService.procesarPagoSolicitud(solicitudId).subscribe({
      next: () => {
        this.procesandoSolicitudId = null;
        this.ngOnInit();
      },
      error: (err) => {
        alert(err.error?.message || 'Error al procesar el pago del servicio.');
        this.procesandoSolicitudId = null;
      }
    });
  }
}

