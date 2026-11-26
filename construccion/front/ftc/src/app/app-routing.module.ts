import { LayoutComponent } from './layout/layout.component';
import { NgModule } from '@angular/core';
import { ExtraOptions, RouterModule, Routes } from '@angular/router';
import { HomePageComponent } from './pages/home/home.page.component';
import { ConfirmacionSaludoComponent } from './page/confirmacion-saludo/confirmacion-saludo.component';
import { DetalleSaludoComponent } from './componentes/detalle-saludo/detalle-saludo.component';

export const routes: Routes = [
  {
    path: '',
    component: LayoutComponent,
    children: [
      {
        path: '',
        component: HomePageComponent,
      },
      { path: 'dataForm', component: ConfirmacionSaludoComponent },
      { path: 'detalleSaludo/:id', component: DetalleSaludoComponent },
    ],
  },
];

export const routesExtraOptions: ExtraOptions = {
  useHash: true,
  onSameUrlNavigation: "reload",
  anchorScrolling: "enabled",
  scrollOffset: [0, 55],
  scrollPositionRestoration: "top",
};

@NgModule({
  imports: [RouterModule.forRoot(routes, routesExtraOptions)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
