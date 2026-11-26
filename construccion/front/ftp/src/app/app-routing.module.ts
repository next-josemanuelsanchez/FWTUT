import { LayoutComponent } from './layout/layout.component';
import { NgModule } from '@angular/core';
import { ExtraOptions, RouterModule, Routes } from '@angular/router';
import { HomePageComponent } from './pages/home/home.page.component';

export const routes: Routes = [
  {
     path: "",
     component: LayoutComponent,
     children: [
        {
           path: "",
           component: HomePageComponent,
        },
     ],
  },
];

export const routesExtraOptions: ExtraOptions = {
  useHash: true,
  onSameUrlNavigation: "ignore",
  anchorScrolling: "enabled",
  scrollOffset: [0, 55],
  scrollPositionRestoration: "top",
};

@NgModule({
  imports: [RouterModule.forRoot(routes, routesExtraOptions)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
