import { Component, HostListener, computed, inject, signal } from '@angular/core';
import { Router, NavigationEnd, RouterLink, RouterLinkActive } from '@angular/router';
import { filter } from 'rxjs/operators';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css'
})
export class NavbarComponent {
  private router = inject(Router);
  public authService = inject(AuthService);
  
  isScrolled = signal(false);
  currentRoute = signal('/');
  isDropdownOpen = signal(false);

  toggleDropdown() {
    this.isDropdownOpen.update(v => !v);
  }

  logout() {
    this.authService.clearSession();
    this.isDropdownOpen.set(false);
    this.router.navigate(['/']);
  }

  constructor() {
    this.router.events.pipe(
      filter(event => event instanceof NavigationEnd)
    ).subscribe((event: any) => {
      this.currentRoute.set(event.urlAfterRedirects);
    });
  }

  @HostListener('window:scroll', [])
  onWindowScroll() {
    this.isScrolled.set(window.scrollY > 50);
  }

  navClass = computed(() => {
    let classes = '';
    const route = this.currentRoute();
    
    if (route === '/' || route === '') {
      classes += 'is-home ';
      if (this.isScrolled()) {
        classes += 'scrolled';
      }
    } else if (route.includes('/rooms')) {
      classes += 'is-rooms';
    } else if (route.includes('/login')) {
      classes += 'is-login';
    }
    
    return classes.trim();
  });
}
