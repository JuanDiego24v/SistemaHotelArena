import { Component } from '@angular/core';

@Component({
  selector: 'app-servicios',
  template: `
    <div class="panel-section">
      <h1 class="section-title">Mis Servicios</h1>
      <p class="section-desc">Solicita y gestiona servicios adicionales durante tu estadía.</p>
      <div class="card">
        <p>Servicios a la habitación, spa y más, próximamente.</p>
      </div>
    </div>
  `,
  styles: [`
    .panel-section { max-width: 800px; }
    .section-title { font-family: 'Cormorant Garamond', serif; font-size: 32px; color: #1a1209; margin-bottom: 10px; }
    .section-desc { color: #666; margin-bottom: 30px; font-size: 16px; }
    .card { background: white; border-radius: 8px; padding: 30px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); }
  `]
})
export class MisServiciosComponent {}
