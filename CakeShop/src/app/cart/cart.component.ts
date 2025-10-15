import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css']
})
export class CartComponent {
  cake = {
    email: '',
    productName: '',
    price: 0,
    quantity: 1
  };

  cakeCart: any[] = [];

  addCakeToCart() {
    this.cakeCart.push({ ...this.cake });
    this.resetForm();
  }

  resetForm() {
    this.cake = {
      email: '',
      productName: '',
      price: 0,
      quantity: 1
    };
  }
}