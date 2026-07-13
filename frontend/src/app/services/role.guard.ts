import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from './auth';

export const userGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.isAuthenticated()) {
    return true;
  }
  router.navigate(['/login']);
  return false;
};

export const receptionistGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);
  const role = authService.userRole();

  if (authService.isAuthenticated() && (role === 'RECEPCIONISTA' || role === 'ADMIN')) {
    return true;
  }
  router.navigate(['/']);
  return false;
};

export const adminGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);
  const role = authService.userRole();

  if (authService.isAuthenticated() && role === 'ADMIN') {
    return true;
  }
  router.navigate(['/']);
  return false;
};
