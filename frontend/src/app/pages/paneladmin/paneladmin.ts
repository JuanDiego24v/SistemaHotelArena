import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet, RouterLink, RouterLinkActive, Router } from '@angular/router';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-paneladmin',
  standalone: true,
  imports: [CommonModule, RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './paneladmin.html',
  styleUrls: ['./paneladmin.css']
})
export class PanelAdminComponent {
  constructor(public authService: AuthService, public router: Router) {}

  logout() {
    this.authService.clearSession();
    this.router.navigate(['/login']);
  }
}
