import { Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { AboutusComponent } from './aboutus/aboutus.component';
import { LoginComponent } from './login/login.component';
import { CartComponent } from './cart/cart.component';
import { RegisterComponent } from './register/register.component';
import { AdminloginComponent } from './adminlogin/adminlogin.component';
import { FeedbackComponent } from './feedback/feedback.component';
import { CakesComponent } from './cakes/cakes.component';
import { ProductComponent } from './product/product.component';
import { GalleryComponent } from './gallery/gallery.component';

export const routes: Routes = [
{path :'',component:HomeComponent},
{path:'about',component:AboutusComponent},
{path :'log',component:LoginComponent},
{path:'cart',component:CartComponent},
{path :'reg',component:RegisterComponent},
{path:'adminlog',component:AdminloginComponent},
{path:'feedback',component:FeedbackComponent},
{path:'cart',component:CartComponent},
{path:'cakes',component:CakesComponent},
{path:'product',component:ProductComponent},
{path:'gallery',component:GalleryComponent}
];