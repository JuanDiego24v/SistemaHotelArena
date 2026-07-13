export interface HotspotTourResponse {

  idHotspot: number;

  texto: string;

  pitch: number;

  yaw: number;

  tipo: string;

  idEscenaDestino: number;

  nombreEscenaDestino: string;

}

export interface EscenaTourResponse {
  idEscena: number;
  nombre: string;
  imagen360: string;
  piso: number;
  hotspots: HotspotTourResponse[];
}