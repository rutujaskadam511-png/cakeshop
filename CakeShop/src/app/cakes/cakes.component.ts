import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ProductService } from '../services/product.service';
import { Product } from '../models/product';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-cakes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './cakes.component.html',
  styleUrl: './cakes.component.css'
})
export class CakesComponent implements OnInit  {
    p: Product[] = []
  semail = localStorage.getItem('semailid')
  constructor(private ps: ProductService, private router: Router) { }

  ngOnInit(): void {
    this.ps.getallemps().subscribe(data => {
      if (data.length > 0) {
        this.p = data
        console.log(this.p)


      }
    })
  }
  gotocart(product: Product) {
    const emailid = localStorage.getItem('semailid') || '';

    // Create a new object combining product + emailid
    const productWithEmail = { ...product, emailid };

    this.router.navigate(['/cart'], { state: { product: productWithEmail } });

  }
}


