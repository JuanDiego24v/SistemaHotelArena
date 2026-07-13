import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ReservaService, ReservaResponse } from '../../../services/reserva.service';

@Component({
  selector: 'app-reservas',
  templateUrl: './reservas.html',
  styleUrls: ['./reservas.css'],
  standalone: true,
  imports: [CommonModule, RouterModule]
})
export class MisReservasComponent implements OnInit {
  reservas: ReservaResponse[] = [];
  loading: boolean = true;
  error: string | null = null;

  constructor(private reservaService: ReservaService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.reservaService.obtenerMisReservas().subscribe({
      next: (data) => {
        this.reservas = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar tus reservas. Intenta nuevamente más tarde.';
        this.loading = false;
      }
    });
  }

  cancelar(id: number): void {
    if (!confirm('¿Seguro que deseas cancelar esta reserva?')) return;
    this.reservaService.cancelarReserva(id).subscribe({
      next: () => this.cargar(),
      error: () => alert('No se pudo cancelar la reserva.')
    });
  }

  puedeCanc(estado: string): boolean {
    return estado === 'PENDIENTE' || estado === 'CONFIRMADA';
  }
}
