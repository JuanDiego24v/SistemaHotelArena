import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { forkJoin } from 'rxjs';
import {
  DetalleSolicitudRequest,
  ServicioHotelService,
  ServicioHotel,
  SolicitudServicioResponse,
  TipoDetalleSolicitud
} from '../../../services/servicio-hotel.service';
import { ReservaService, ReservaResponse } from '../../../services/reserva.service';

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
  BAR: { tipoServicio: 'BAR', campos: CAMPOS_FECHA_HORA_PERSONAS },
  DESAYUNO: { tipoServicio: 'DESAYUNO', campos: CAMPOS_FECHA_HORA_PERSONAS },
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
  GIMNASIO: { tipoServicio: 'GIMNASIO', campos: CAMPOS_FECHA_HORA_PERSONAS },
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
  PISCINA: { tipoServicio: 'PISCINA', campos: CAMPOS_FECHA_HORA_PERSONAS },
  PLANCHADO: {
    tipoServicio: 'PLANCHADO',
    campos: [
      { key: 'fecha', label: 'Fecha', type: 'date' },
      { key: 'hora', label: 'Hora', type: 'time' },
      { key: 'cantidadPrendas', label: 'Cantidad de prendas', type: 'number', placeholder: 'Ej. 3' }
    ]
  },
  RESTAURANTE: { tipoServicio: 'RESTAURANTE', campos: CAMPOS_FECHA_HORA_PERSONAS },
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
  styleUrl: './servicios.css'
})
export class MisServiciosComponent implements OnInit {
  serviciosDisponibles: ServicioHotel[] = [];
  misSolicitudes: SolicitudServicioResponse[] = [];
  misReservas: ReservaResponse[] = [];
  loading = true;
  error: string | null = null;

  modalAbierto = false;
  servicioSeleccionado: ServicioHotel | null = null;
  reservaIdSeleccionada: number | null = null;
  observaciones = '';
  detalleForm: Record<string, string> = {};
  solicitudError: string | null = null;
  enviando = false;

  constructor(
    private servicioHotelService: ServicioHotelService,
    private reservaService: ReservaService
  ) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    forkJoin({
      servicios: this.servicioHotelService.listarServicios(),
      solicitudes: this.servicioHotelService.obtenerMisSolicitudes(),
      reservas: this.reservaService.obtenerMisReservas()
    }).subscribe({
      next: ({ servicios, solicitudes, reservas }) => {
        this.serviciosDisponibles = servicios.filter(s => s.disponible);
        this.misSolicitudes = solicitudes;
        this.misReservas = reservas.filter(r => r.estado === 'CONFIRMADA' || r.estado === 'HOSPEDADO');
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudo cargar la información de servicios.';
        this.loading = false;
      }
    });
  }

  abrirModal(servicio: ServicioHotel): void {
    this.servicioSeleccionado = servicio;
    this.reservaIdSeleccionada = this.misReservas.length === 1 ? this.misReservas[0].idReserva : null;
    this.observaciones = '';
    this.detalleForm = {};
    this.solicitudError = null;
    this.modalAbierto = true;
  }

  cerrarModal(): void {
    this.modalAbierto = false;
    this.servicioSeleccionado = null;
    this.reservaIdSeleccionada = null;
    this.solicitudError = null;
  }

  getDetalleConfig(): ConfigDetalle | null {
    const tipo = this.obtenerTipoDetalle(this.servicioSeleccionado);
    return tipo ? DETALLE_CONFIG[tipo] : null;
  }

  getDetalleCampos(): CampoDetalle[] {
    return this.getDetalleConfig()?.campos ?? [];
  }

  getTiempoInfo(): string | null {
    const tipo = this.obtenerTipoDetalle(this.servicioSeleccionado);
    if (!tipo) return null;
    const t = TIEMPOS_CONFIG[tipo];
    if (!t) return null;
    const fmt = (m: number) =>
      m >= 1440 ? `${m / 1440}d` : m >= 60 && m % 60 === 0 ? `${m / 60}h` : m >= 60 ? `${Math.floor(m / 60)}h ${m % 60}min` : `${m} min`;
    const minPart = t.min === 0 ? 'en cualquier momento' : `con al menos ${fmt(t.min)} de anticipación`;
    return `Programa ${minPart} · máximo ${fmt(t.max)} antes del servicio`;
  }

  solicitarServicio(): void {
    if (!this.servicioSeleccionado || !this.reservaIdSeleccionada) return;

    const detalle = this.crearDetalleSolicitud();
    if (!detalle) return;

    this.enviando = true;
    this.solicitudError = null;

    this.servicioHotelService.crearSolicitud({
      idServicio: this.servicioSeleccionado.idServicio,
      idReserva: this.reservaIdSeleccionada,
      observaciones: this.observaciones || null,
      detalle
    }).subscribe({
      next: () => {
        this.enviando = false;
        this.cerrarModal();
        this.cargar();
      },
      error: (err) => {
        this.enviando = false;
        this.solicitudError = err.error?.message || 'No se pudo registrar la solicitud.';
      }
    });
  }

  private obtenerTipoDetalle(servicio: ServicioHotel | null): TipoDetalleSolicitud | null {
    const texto = `${servicio?.nombre || ''} ${servicio?.categoria || ''}`
      .normalize('NFD')
      .replace(/[̀-ͯ]/g, '')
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

  private crearDetalleSolicitud(): DetalleSolicitudRequest | null {
    const config = this.getDetalleConfig();

    if (!config) {
      this.solicitudError = 'No se pudo identificar el tipo de servicio seleccionado.';
      return null;
    }

    const detalle: DetalleSolicitudRequest = { tipoServicio: config.tipoServicio };

    for (const campo of config.campos) {
      const rawValue = this.detalleForm[campo.key]?.trim();

      if (!rawValue) {
        this.solicitudError = `Complete el campo ${campo.label.toLowerCase()}.`;
        return null;
      }

      detalle[campo.key] = campo.type === 'number' ? Number(rawValue) : rawValue;

      if (campo.type === 'number' && !Number.isFinite(detalle[campo.key] as number)) {
        this.solicitudError = `Ingrese un valor válido para ${campo.label.toLowerCase()}.`;
        return null;
      }
    }

    return detalle;
  }
}
