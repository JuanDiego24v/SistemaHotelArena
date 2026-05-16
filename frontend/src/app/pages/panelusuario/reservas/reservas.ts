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
    this.reservaService.obtenerMisReservas().subscribe({
      next: (data) => {
        this.reservas = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error fetching reservations:', err);
        this.error = 'No se pudieron cargar tus reservas. Intenta nuevamente más tarde.';
        this.loading = false;
      }
    });
  }
}
