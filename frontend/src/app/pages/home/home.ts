import { Component, inject, signal, OnInit } from '@angular/core';
import { RouterLink, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { RoomService } from '../../services/room';

@Component({
  selector: 'app-home',
  imports: [RouterLink, FormsModule],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class HomeComponent implements OnInit {
  private router = inject(Router);
  private roomService = inject(RoomService);

  checkin = '';
  checkout = '';
  huespedes = '2';

  tiposHabitacionPreview = signal<any[]>([]);

  ngOnInit() {
    this.cargarPreviewHabitaciones();
  }

  buscarDisponibilidad() {
    if (!this.checkin || !this.checkout) {
      alert('Por favor selecciona las fechas de estancia.');
      return;
    }
    this.router.navigate(['/rooms'], {
      queryParams: {
        checkin: this.checkin,
        checkout: this.checkout
      }
    });
  }

  cargarPreviewHabitaciones() {
    this.roomService.getTiposHabitacion().subscribe({
      next: (data) => {
        this.tiposHabitacionPreview.set(data.slice(0, 3));
      },
      error: (err) => {
        console.error('Error al cargar preview de habitaciones', err);
      }
    });
  }

  obtenerImagen(nombre: string): string {
    const n = (nombre || '').toLowerCase();
    if (n.includes('simple')) return 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=700&q=80';
    if (n.includes('doble')) return 'https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=700&q=80';
    if (n.includes('suite') || n.includes('premium')) return 'https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=700&q=80';
    return 'https://images.unsplash.com/photo-1566073771259-6a8506099945?w=700&q=80';
  }

  goToRooms() {
    this.router.navigate(['/rooms']);
  }
}
