import {
  Component,
  AfterViewInit
} from '@angular/core';

import * as pannellum from 'pannellum';

@Component({
  selector: 'app-panorama-viewer',
  standalone: true,
  templateUrl: './panorama-viewer.html',
  styleUrl: './panorama-viewer.css'
})
export class PanoramaViewerComponent
  implements AfterViewInit {

  ngAfterViewInit(): void {

    pannellum.viewer('panorama', {

      type: 'equirectangular',

      panorama:
        'assets/360/habitacion-estandar-360.jpg',

      autoLoad: true,

      showZoomCtrl: true,

      compass: false

    });

  }
}