import {
  AfterViewInit,
  Component,
  Inject,
  PLATFORM_ID
} from '@angular/core';

import { isPlatformBrowser } from '@angular/common';
import { TourService } from '../../services/tour.service';
import { EscenaTourResponse } from '../../dto/escena-tour-response';

declare const pannellum: any;

@Component({
  selector: 'app-panorama-viewer',
  standalone: true,
  templateUrl: './panorama-viewer.html',
  styleUrl: './panorama-viewer.css',
})
export class PanoramaViewer implements AfterViewInit {

  constructor(
    @Inject(PLATFORM_ID)
    private platformId: Object,
    private tourService: TourService
  ) { }

  ngAfterViewInit(): void {

    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    this.cargarTour();

  }

  private cargarTour(): void {

    this.tourService
      .obtenerRecorridoCompleto()
      .subscribe({

        next: (escenas) => {

          console.log(escenas);

          this.crearViewer(escenas);

        },

        error: (error) => {

          console.error(
            'Error al cargar el recorrido',
            error);

        }

      });

  }

  private viewer: any;

  private crearViewer(
    escenas: EscenaTourResponse[]
  ): void {

    const scenes: any = {};

    escenas.forEach(escena => {

      const sceneId = `scene-${escena.idEscena}`;

      console.log(JSON.stringify(scenes, null, 2));

      scenes[sceneId] = {

        title: escena.nombre,

        panorama: `/360/${escena.imagen360}`,

        hotSpots: this.mapearHotspots(escena)

      };

    });

    const firstSceneKey = Object.keys(scenes)[0] || '';

    this.viewer = pannellum.viewer('panorama', {

      default: {

        firstScene: firstSceneKey,

        sceneFadeDuration: 1000

      },

      scenes: scenes

    });

  }

  private mapearHotspots(
    escena: EscenaTourResponse
  ): any[] {

    if (!escena.hotspots) {

      return [];

    }

    return escena.hotspots.map(h => ({
      pitch: h.pitch,
      yaw: h.yaw,
      type: h.tipo,

      text: h.texto,

      sceneId: `scene-${h.idEscenaDestino}`,

      createTooltipFunc: this.hotspotTooltip,

      createTooltipArgs: h.texto

    }));

  }

  private changeScene(hotSpotDiv: HTMLElement, targetSceneId: string): void {
    const viewer = (window as any).pannellum?.viewer('panorama');
    if (viewer && typeof viewer.loadScene === 'function') {
      viewer.loadScene(targetSceneId);
    }
  }

  hotspotTooltip(
    hotSpotDiv: HTMLElement,
    texto: string
  ): void {

    hotSpotDiv.classList.add(
      'custom-hotspot');

    hotSpotDiv.innerHTML = texto;

  }

}