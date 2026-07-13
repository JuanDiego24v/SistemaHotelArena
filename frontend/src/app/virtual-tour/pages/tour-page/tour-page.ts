import { CommonModule } from '@angular/common';
import { Component, CUSTOM_ELEMENTS_SCHEMA } from '@angular/core';
import { PanoramaViewer } from '../../components/panorama-viewer/panorama-viewer';

@Component({
  selector: 'app-tour-page',
  standalone: true,
  imports: [CommonModule, PanoramaViewer],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
  templateUrl: './tour-page.html',
  styleUrl: './tour-page.css',
})
export class TourPage { }
