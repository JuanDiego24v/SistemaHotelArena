import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home';
import { RoomsComponent } from './pages/rooms/rooms';
import { Servicios } from './pages/servicios/servicios';
import { LoginComponent } from './pages/login/login';
import { PanelUsuarioComponent } from './pages/panelusuario/panelusuario';
import { PerfilComponent } from './pages/panelusuario/perfil/perfil';
import { MisReservasComponent } from './pages/panelusuario/reservas/reservas';
import { HistorialPagosComponent } from './pages/panelusuario/pagos/pagos';
import { MisServiciosComponent } from './pages/panelusuario/servicios/servicios';
import { InicioUsuarioComponent } from './pages/panelusuario/inicio/inicio';

import { PanelRecepcionistaComponent } from './pages/panelrecepcionista/panelrecepcionista';
import { RecepcionistaDashboardComponent } from './pages/panelrecepcionista/dashboard/dashboard';
import { RecepcionistaReservasComponent } from './pages/panelrecepcionista/reservas/reservas';
import { RecepcionistaClientesComponent } from './pages/panelrecepcionista/clientes/clientes';
import { RecepcionistaHabitacionesComponent } from './pages/panelrecepcionista/habitaciones/habitaciones';

import { PanelAdminComponent } from './pages/paneladmin/paneladmin';
import { AdminUsuariosComponent } from './pages/paneladmin/usuarios/usuarios';
import { AdminHabitacionesComponent } from './pages/paneladmin/habitaciones/habitaciones';
import { AdminTiposComponent } from './pages/paneladmin/tipos/tipos';
import { AdminReportesComponent } from './pages/paneladmin/reportes/reportes';

import { userGuard, receptionistGuard, adminGuard } from './services/role.guard';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'rooms', component: RoomsComponent },
  { path: 'servicios', component: Servicios },
  { path: 'login', component: LoginComponent },
  {
    path: 'panelusuario',
    component: PanelUsuarioComponent,
    canActivate: [userGuard],
    children: [
      { path: '', redirectTo: 'inicio', pathMatch: 'full' },
      { path: 'inicio', component: InicioUsuarioComponent },
      { path: 'perfil', component: PerfilComponent },
      { path: 'reservas', component: MisReservasComponent },
      { path: 'pagos', component: HistorialPagosComponent },
      { path: 'servicios', component: MisServiciosComponent }
    ]
  },
  {
    path: 'panelrecepcionista',
    component: PanelRecepcionistaComponent,
    canActivate: [receptionistGuard],
    children: [
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
      { path: 'dashboard', component: RecepcionistaDashboardComponent },
      { path: 'reservas', component: RecepcionistaReservasComponent },
      { path: 'clientes', component: RecepcionistaClientesComponent },
      { path: 'habitaciones', component: RecepcionistaHabitacionesComponent }
    ]
  },
  {
    path: 'paneladmin',
    component: PanelAdminComponent,
    canActivate: [adminGuard],
    children: [
      { path: '', redirectTo: 'reportes', pathMatch: 'full' },
      { path: 'reportes', component: AdminReportesComponent },
      { path: 'usuarios', component: AdminUsuariosComponent },
      { path: 'habitaciones', component: AdminHabitacionesComponent },
      { path: 'tipos', component: AdminTiposComponent }
    ]
  },
  {
    path: 'tour-virtual',

    loadChildren: () =>
      import('./virtual-tour/virtual-tour.routes')
        .then(m => m.VIRTUAL_TOUR_ROUTES)
  },
  { path: '**', redirectTo: '' }
];
