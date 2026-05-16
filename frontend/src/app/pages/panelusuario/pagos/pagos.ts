import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PagoService, PagoResponse } from '../../../services/pago.service';

@Component({
  selector: 'app-pagos',
  templateUrl: './pagos.html',
  styleUrls: ['./pagos.css'],
  standalone: true,
  imports: [CommonModule]
})
export class HistorialPagosComponent implements OnInit {
  pagos: PagoResponse[] = [];
  loading: boolean = true;
  error: string | null = null;

  constructor(private pagoService: PagoService) {}

  ngOnInit(): void {
    this.pagoService.obtenerMisPagos().subscribe({
      next: (data) => {
        this.pagos = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error fetching payments:', err);
        this.error = 'No se pudieron cargar tus pagos. Intenta nuevamente más tarde.';
        this.loading = false;
      }
    });
  }
}

