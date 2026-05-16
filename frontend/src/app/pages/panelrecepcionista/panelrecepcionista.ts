import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet, RouterLink, RouterLinkActive, Router } from '@angular/router';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-panelrecepcionista',
  standalone: true,
  imports: [CommonModule, RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './panelrecepcionista.html',
  styleUrls: ['./panelrecepcionista.css']
})
export class PanelRecepcionistaComponent {
  constructor(public authService: AuthService, private router: Router) {}

  logout() {
    this.authService.clearSession();
    this.router.navigate(['/login']);
  }
}
