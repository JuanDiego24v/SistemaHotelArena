import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home';
import { RoomsComponent } from './pages/rooms/rooms';
import { LoginComponent } from './pages/login/login';
import { PanelUsuarioComponent } from './pages/panelusuario/panelusuario';
import { PerfilComponent } from './pages/panelusuario/perfil/perfil';
import { MisReservasComponent } from './pages/panelusuario/reservas/reservas';
import { HistorialPagosComponent } from './pages/panelusuario/pagos/pagos';
import { MisServiciosComponent } from './pages/panelusuario/servicios/servicios';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'rooms', component: RoomsComponent },
  { path: 'login', component: LoginComponent },
  { 
    path: 'panelusuario', 
    component: PanelUsuarioComponent,
    children: [
      { path: '', redirectTo: 'perfil', pathMatch: 'full' },
      { path: 'perfil', component: PerfilComponent },
      { path: 'reservas', component: MisReservasComponent },
      { path: 'pagos', component: HistorialPagosComponent },
      { path: 'servicios', component: MisServiciosComponent }
    ]
  },
  { path: '**', redirectTo: '' }
];
