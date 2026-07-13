import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {
  DetalleSolicitudRequest,
  ServicioHotel,
  ServicioHotelService,
  SolicitudServicioRequest,
  TipoDetalleSolicitud
} from '../../services/servicio-hotel.service';
import { ReservaService, ReservaResponse } from '../../services/reserva.service';
import { AuthService } from '../../services/auth';

type CampoDetalle = {
  key: string;
  label: string;
  type: 'text' | 'number' | 'date' | 'time';
  placeholder?: string;
};

type ConfigDetalle = {
  tipoServicio: TipoDetalleSolicitud;
  campos: CampoDetalle[];
};

type SolicitudForm = {
  idReserva: string;
  observaciones: string;
  detalle: Record<string, string>;
};

const CAMPOS_FECHA_HORA_PERSONAS: CampoDetalle[] = [
  { key: 'fecha', label: 'Fecha', type: 'date' },
  { key: 'hora', label: 'Hora', type: 'time' },
  { key: 'cantidadPersonas', label: 'Cantidad de personas', type: 'number', placeholder: 'Ej. 2' }
];

type TiempoServicio = { min: number; max: number };

const TIEMPOS_CONFIG: Partial<Record<TipoDetalleSolicitud, TiempoServicio>> = {
  AEROPUERTO:   { min: 20,  max: 60   },
  BAR:          { min: 60,  max: 300  },
  DESAYUNO:     { min: 15,  max: 1440 },
  ESTACIONAMIENTO: { min: 0, max: 60  },
  GIMNASIO:     { min: 0,   max: 60   },
  LAVANDERIA:   { min: 15,  max: 60   },
  LIMPIEZA:     { min: 15,  max: 60   },
  PISCINA:      { min: 0,   max: 60   },
  PLANCHADO:    { min: 15,  max: 60   },
  RESTAURANTE:  { min: 60,  max: 300  },
  ROOM_SERVICE: { min: 15,  max: 30   },
  SPA:          { min: 15,  max: 60   },
  TAXI:         { min: 15,  max: 60   },
};

const DETALLE_CONFIG: Record<TipoDetalleSolicitud, ConfigDetalle> = {
  AEROPUERTO: {
    tipoServicio: 'AEROPUERTO',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'tipoTraslado', label: 'Tipo de traslado', type: 'text', placeholder: 'Recojo o traslado al aeropuerto' },
      { key: 'aeropuerto', label: 'Aeropuerto', type: 'text', placeholder: 'Ej. Jorge Chavez' },
      { key: 'cantidadPersonas', label: 'Cantidad de personas', type: 'number', placeholder: 'Ej. 2' },
      { key: 'cantidadEquipaje', label: 'Cantidad de equipaje', type: 'text', placeholder: 'Ej. 2 maletas grandes' }
    ]
  },
  BAR: {
    tipoServicio: 'BAR',
    campos: CAMPOS_FECHA_HORA_PERSONAS
  },
  DESAYUNO: {
    tipoServicio: 'DESAYUNO',
    campos: CAMPOS_FECHA_HORA_PERSONAS
  },
  ESTACIONAMIENTO: {
    tipoServicio: 'ESTACIONAMIENTO',
    campos: [
      { key: 'fechaInicio', label: 'Fecha de inicio', type: 'date' },
      { key: 'fechaFin', label: 'Fecha de fin', type: 'date' },
      { key: 'tipoVehiculo', label: 'Tipo de vehiculo', type: 'text', placeholder: 'Auto, camioneta, moto' },
      { key: 'placaVehiculo', label: 'Placa del vehiculo', type: 'text', placeholder: 'Ej. ABC-123' }
    ]
  },
  EVENTO: {
    tipoServicio: 'EVENTO',
    campos: [
      { key: 'evento', label: 'Evento', type: 'text', placeholder: 'Ej. reunion ejecutiva' },
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'cantidadPersonas', label: 'Cantidad de personas', type: 'number', placeholder: 'Ej. 20' }
    ]
  },
  GIMNASIO: {
    tipoServicio: 'GIMNASIO',
    campos: CAMPOS_FECHA_HORA_PERSONAS
  },
  LAVANDERIA: {
    tipoServicio: 'LAVANDERIA',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'cantidadPrendas', label: 'Cantidad de prendas', type: 'number', placeholder: 'Ej. 5' },
      { key: 'tipoRopa', label: 'Tipo de ropa', type: 'text', placeholder: 'Ej. camisas, vestidos, ternos' }
    ]
  },
  LIMPIEZA: {
    tipoServicio: 'LIMPIEZA',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'tipoLimpieza', label: 'Tipo de limpieza', type: 'text', placeholder: 'Ej. completa o rapida' }
    ]
  },
  PISCINA: {
    tipoServicio: 'PISCINA',
    campos: CAMPOS_FECHA_HORA_PERSONAS
  },
  PLANCHADO: {
    tipoServicio: 'PLANCHADO',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'cantidadPrendas', label: 'Cantidad de prendas', type: 'number', placeholder: 'Ej. 3' }
    ]
  },
  RESTAURANTE: {
    tipoServicio: 'RESTAURANTE',
    campos: CAMPOS_FECHA_HORA_PERSONAS
  },
  ROOM_SERVICE: {
    tipoServicio: 'ROOM_SERVICE',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'productos', label: 'Productos', type: 'text', placeholder: 'Ej. club sandwich y jugo' },
      { key: 'cantidad', label: 'Cantidad', type: 'number', placeholder: 'Ej. 2' }
    ]
  },
  SPA: {
    tipoServicio: 'SPA',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'cantidadPersonas', label: 'Cantidad de personas', type: 'number', placeholder: 'Ej. 2' }
    ]
  },
  TAXI: {
    tipoServicio: 'TAXI',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'destino', label: 'Destino', type: 'text', placeholder: 'Ej. Miraflores' },
      { key: 'cantidadPersonas', label: 'Cantidad de personas', type: 'number', placeholder: 'Ej. 2' }
    ]
  }
};

@Component({
  selector: 'app-servicios',
  imports: [CommonModule, FormsModule],
  templateUrl: './servicios.html',
  styleUrl: './servicios.css',
})
export class Servicios implements OnInit {
  private servicioHotelService = inject(ServicioHotelService);
  private reservaService = inject(ReservaService);
  private authService = inject(AuthService);

  servicios = signal<ServicioHotel[]>([]);
  misReservas = signal<ReservaResponse[]>([]);
  loading = signal<boolean>(true);
  errorMsg = signal<string | null>(null);
  filtroCategoria = signal<string>('all');
  selectedServicio = signal<ServicioHotel | null>(null);
  isModalOpen = signal<boolean>(false);
  isSuccessOpen = signal<boolean>(false);
  isSubmitting = signal<boolean>(false);
  solicitudIdStr = signal<string>('');
  solicitudError = signal<string | null>(null);

  solicitudForm: SolicitudForm = {
    idReserva: '',
    observaciones: '',
    detalle: {}
  };

  categorias = computed(() => {
    const nombres = this.servicios()
      .map(servicio => servicio.categoria)
      .filter((categoria): categoria is string => !!categoria);

    return Array.from(new Set(nombres));
  });

  serviciosFiltrados = computed(() => {
    const categoria = this.filtroCategoria();
    const serviciosDisponibles = this.servicios().filter(servicio => servicio.disponible);

    if (categoria === 'all') return serviciosDisponibles;
    return serviciosDisponibles.filter(servicio => servicio.categoria === categoria);
  });

  ngOnInit(): void {
    this.cargarServicios();

    if (this.authService.isAuthenticated()) {
      this.reservaService.obtenerMisReservas().subscribe({
        next: reservas => {
          const activas = reservas.filter(r => r.estado === 'CONFIRMADA' || r.estado === 'HOSPEDADO');
          this.misReservas.set(activas);
        },
        error: () => {}
      });
    }
  }

  cargarServicios(): void {
    this.loading.set(true);
    this.errorMsg.set(null);

    this.servicioHotelService.listarServicios().subscribe({
      next: servicios => {
        this.servicios.set(servicios);
        this.loading.set(false);
      },
      error: err => {
        console.error('Error al cargar servicios:', err);
        this.errorMsg.set('No se pudieron cargar los servicios. Intente mas tarde.');
        this.loading.set(false);
      }
    });
  }

  filtrarCategoria(categoria: string): void {
    this.filtroCategoria.set(categoria);
  }

  openModal(servicio: ServicioHotel): void {
    this.selectedServicio.set(servicio);
    const primeraReserva = this.misReservas()[0];
    this.solicitudForm = {
      idReserva: primeraReserva ? String(primeraReserva.idReserva) : '',
      observaciones: '',
      detalle: {}
    };
    this.solicitudError.set(null);
    this.isModalOpen.set(true);
  }

  closeModal(): void {
    this.isModalOpen.set(false);
    this.selectedServicio.set(null);
    this.solicitudError.set(null);
  }

  crearSolicitud(): void {
    const servicio = this.selectedServicio();
    const idReserva = Number(this.solicitudForm.idReserva);

    if (!servicio) return;

    if (!Number.isInteger(idReserva) || idReserva <= 0) {
      this.solicitudError.set('Ingrese un codigo de reserva valido.');
      return;
    }

    this.isSubmitting.set(true);
    this.solicitudError.set(null);

    const detalle = this.crearDetalleSolicitud(servicio);

    if (!detalle) {
      this.isSubmitting.set(false);
      return;
    }

    const request: SolicitudServicioRequest = {
      idServicio: servicio.idServicio,
      idReserva,
      observaciones: this.solicitudForm.observaciones.trim() || null,
      detalle
    };

    this.servicioHotelService.crearSolicitud(request).subscribe({
      next: response => {
        this.isSubmitting.set(false);
        this.solicitudIdStr.set(String(response.idSolicitud || 0).padStart(5, '0'));
        this.closeModal();
        this.isSuccessOpen.set(true);
      },
      error: err => {
        this.isSubmitting.set(false);
        this.solicitudError.set(err.error?.message || err.message || 'Error al crear la solicitud.');
      }
    });
  }

  closeSuccess(): void {
    this.isSuccessOpen.set(false);
  }

  getDetalleConfig(servicio: ServicioHotel | null = this.selectedServicio()): ConfigDetalle | null {
    const tipo = this.obtenerTipoDetalle(servicio);
    return tipo ? DETALLE_CONFIG[tipo] : null;
  }

  getDetalleCampos(): CampoDetalle[] {
    return this.getDetalleConfig()?.campos ?? [];
  }

  getTiempoInfo(): string | null {
    const tipo = this.obtenerTipoDetalle(this.selectedServicio());
    if (!tipo) return null;
    const t = TIEMPOS_CONFIG[tipo];
    if (!t) return null;
    const fmt = (m: number) =>
      m >= 1440 ? `${m / 1440}d` : m >= 60 && m % 60 === 0 ? `${m / 60}h` : m >= 60 ? `${Math.floor(m / 60)}h ${m % 60}min` : `${m} min`;
    const minPart = t.min === 0 ? 'en cualquier momento' : `con al menos ${fmt(t.min)} de anticipación`;
    return `Programa ${minPart} · máximo ${fmt(t.max)} antes del servicio`;
  }

  private crearDetalleSolicitud(servicio: ServicioHotel): DetalleSolicitudRequest | null {
    const config = this.getDetalleConfig(servicio);

    if (!config) {
      this.solicitudError.set('No se pudo identificar el tipo de servicio seleccionado.');
      return null;
    }

    const detalle: DetalleSolicitudRequest = {
      tipoServicio: config.tipoServicio
    };

    for (const campo of config.campos) {
      const rawValue = this.solicitudForm.detalle[campo.key]?.trim();

      if (!rawValue) {
        this.solicitudError.set(`Complete el campo ${campo.label.toLowerCase()}.`);
        return null;
      }

      detalle[campo.key] = campo.type === 'number' ? Number(rawValue) : rawValue;

      if (campo.type === 'number' && !Number.isFinite(detalle[campo.key] as number)) {
        this.solicitudError.set(`Ingrese un valor valido para ${campo.label.toLowerCase()}.`);
        return null;
      }
    }

    return detalle;
  }

  private obtenerTipoDetalle(servicio: ServicioHotel | null): TipoDetalleSolicitud | null {
    const texto = `${servicio?.nombre || ''} ${servicio?.categoria || ''}`
      .normalize('NFD')
      .replace(/[\u0300-\u036f]/g, '')
      .toUpperCase();

    if (texto.includes('AEROPUERTO')) return 'AEROPUERTO';
    if (texto.includes('BAR')) return 'BAR';
    if (texto.includes('DESAYUNO')) return 'DESAYUNO';
    if (texto.includes('ESTACIONAMIENTO')) return 'ESTACIONAMIENTO';
    if (texto.includes('EVENTO')) return 'EVENTO';
    if (texto.includes('GIMNASIO')) return 'GIMNASIO';
    if (texto.includes('LAVANDERIA')) return 'LAVANDERIA';
    if (texto.includes('LIMPIEZA')) return 'LIMPIEZA';
    if (texto.includes('PISCINA')) return 'PISCINA';
    if (texto.includes('PLANCHADO')) return 'PLANCHADO';
    if (texto.includes('RESTAURANTE')) return 'RESTAURANTE';
    if (texto.includes('ROOM') || texto.includes('HABITACION')) return 'ROOM_SERVICE';
    if (texto.includes('SPA')) return 'SPA';
    if (texto.includes('TAXI')) return 'TAXI';

    return null;
  }

  getServicioImage(servicio: ServicioHotel | null): string {
    const nombre = `${servicio?.nombre || ''} ${servicio?.categoria || ''}`.toLowerCase();

    if (nombre.includes('spa')) return 'https://images.unsplash.com/photo-1540555700478-4be289fbecef?w=700&q=80';
    if (nombre.includes('restaurante') || nombre.includes('desayuno')) return 'https://images.unsplash.com/photo-1551218808-94e220e084d2?w=700&q=80';
    if (nombre.includes('bar')) return 'https://images.unsplash.com/photo-1514933651103-005eec06c04b?w=700&q=80';
    if (nombre.includes('taxi') || nombre.includes('aeropuerto')) return 'https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?w=700&q=80';
    if (nombre.includes('lavanderia') || nombre.includes('planchado')) return 'https://images.unsplash.com/photo-1517677208171-0bc6725a3e60?w=700&q=80';
    if (nombre.includes('piscina')) return 'https://images.unsplash.com/photo-1572331165267-854da2b10ccc?w=700&q=80';
    if (nombre.includes('gimnasio')) return 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=700&q=80';

    return 'https://images.unsplash.com/photo-1566073771259-6a8506099945?w=700&q=80';
  }

  getPrecioText(servicio: ServicioHotel | null): string {
    if (!servicio || servicio.precio === null || Number(servicio.precio) === 0) return 'Incluido';
    return `S/ ${Number(servicio.precio).toFixed(2)}`;
  }

  getProgramacionText(servicio: ServicioHotel): string {
    if (!servicio.requiereProgramacion) return 'Solicitud inmediata';

    if (servicio.minutosMinimos && servicio.minutosMaximos) {
      return `Reservar entre ${servicio.minutosMinimos} y ${servicio.minutosMaximos} min. antes`;
    }

    return 'Requiere programacion';
  }
}
