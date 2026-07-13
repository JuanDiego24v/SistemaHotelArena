import { Component, OnInit, inject, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RoomService } from '../../services/room';
import { AuthService } from '../../services/auth';
import { ClienteService } from '../../services/cliente.service';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-rooms',
  imports: [CommonModule, FormsModule],
  templateUrl: './rooms.html',
  styleUrl: './rooms.css'
})
export class RoomsComponent implements OnInit {
  private roomService = inject(RoomService);
  private authService = inject(AuthService);
  private clienteService = inject(ClienteService);
  private route = inject(ActivatedRoute);

  allRooms = signal<any[]>([]);
  filter = signal<string>('all');
  loading = signal<boolean>(true);
  errorMsg = signal<string | null>(null);

  isModalOpen = signal<boolean>(false);
  isSuccessOpen = signal<boolean>(false);
  selectedRoom = signal<any | null>(null);
  isSubmitting = signal<boolean>(false);
  reservaIdStr = signal<string>('');

  reservaForm = {
    nombre: '',
    apellido: '',
    dni: '',
    telefono: '',
    email: '',
    checkin: '',
    checkout: '',
    guestCount: '2'
  };

  filteredRooms = computed(() => {
    const f = this.filter();
    if (f === 'all') return this.allRooms();
    return this.allRooms().filter(r => r.tipoHabitacionNombre.toLowerCase().includes(f));
  });

  ngOnInit() {
    this.route.queryParams.subscribe(params => {
      if (params['checkin'] && params['checkout']) {
        this.reservaForm.checkin = params['checkin'];
        this.reservaForm.checkout = params['checkout'];
        // Podríamos filtrar habitaciones aquí usando un servicio diferente si existiera
        // this.roomService.getHabitacionesFiltradas(...)
      }
    });
    this.loadRooms();
  }

  loadRooms() {
    this.loading.set(true);
    this.errorMsg.set(null);
    this.roomService.getHabitaciones().subscribe({
      next: (rooms) => {
        this.allRooms.set(rooms);
        this.loading.set(false);
      },
      error: (err) => {
        this.errorMsg.set('No se pudieron cargar las habitaciones. Intente más tarde.');
        this.loading.set(false);
      }
    });
  }

  filterRooms(type: string) {
    this.filter.set(type);
  }

  getRoomImage(type: string): string {
    const n = (type || '').toLowerCase();
    if (n.includes('suite')) return 'https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=600&q=80';
    if (n.includes('deluxe')) return 'https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=600&q=80';
    if (n.includes('estandar')) return 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=600&q=80';
    return 'https://images.unsplash.com/photo-1566073771259-6a8506099945?w=600&q=80';
  }

  getCapacidadText(type: string): string {
    const n = (type || '').toLowerCase();
    if (n.includes('suite')) return '4 personas';
    if (n.includes('deluxe')) return '3 personas';
    return '2 personas';
  }

  getFeaturesHTML(type: string): string {
    const n = (type || '').toLowerCase();
    const features = n.includes('suite') ? ['King Bed', 'Vista Lima', 'Jacuzzi'] : ['WiFi', 'AC', 'TV'];
    return features.map(f => `<span class="feature-tag">${f}</span>`).join('');
  }

  openModal(room: any) {
    this.selectedRoom.set(room);
    this.isModalOpen.set(true);

    if (this.authService.isAuthenticated()) {
      this.clienteService.obtenerMiPerfil().subscribe(cliente => {
        this.reservaForm.nombre = cliente.nombre ?? '';
        this.reservaForm.apellido = cliente.apellido ?? '';
        this.reservaForm.email = cliente.correo ?? '';
        this.reservaForm.telefono = cliente.telefono ?? '';
        this.reservaForm.dni = cliente.documento ?? '';
      });
    }

    if (!this.reservaForm.checkin) {
      const today = new Date();
      const tomorrow = new Date(today);
      tomorrow.setDate(today.getDate() + 1);
      const fmt = (d: Date) => d.toISOString().split('T')[0];
      this.reservaForm.checkin = fmt(today);
      this.reservaForm.checkout = fmt(tomorrow);
    }
  }

  closeModal() {
    this.isModalOpen.set(false);
    this.selectedRoom.set(null);
  }

  confirmReservation() {
    if (!this.reservaForm.dni || !this.reservaForm.nombre || !this.reservaForm.apellido || !this.reservaForm.email || !this.reservaForm.checkin || !this.reservaForm.checkout) {
      alert('Por favor complete todos los campos obligatorios.');
      return;
    }

    this.isSubmitting.set(true);

    const reservaData = {
      dni: this.reservaForm.dni,
      nombre: this.reservaForm.nombre,
      apellido: this.reservaForm.apellido,
      email: this.reservaForm.email,
      telefono: this.reservaForm.telefono,
      idHabitacion: this.selectedRoom()?.id,
      fechaInicio: this.reservaForm.checkin,
      fechaFin: this.reservaForm.checkout
    };

    // Simulated API call flow based on original JS
    this.roomService.crearReserva(reservaData).subscribe({
      next: (res) => {
        this.isSubmitting.set(false);
        this.reservaIdStr.set(String(res.idReserva || 0).padStart(5, '0'));
        this.closeModal();
        this.isSuccessOpen.set(true);
      },
      error: (err) => {
        this.isSubmitting.set(false);
        alert('Error: ' + (err.error?.message || err.message || 'Error al crear la reserva'));
      }
    });
  }

  closeSuccess() {
    this.isSuccessOpen.set(false);
  }
}
