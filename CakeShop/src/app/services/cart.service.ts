import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import url from './serverurl';
import { Cart } from '../models/cart';

@Injectable({
  providedIn: 'root'
})
export class CartService {

  constructor(private http:HttpClient) { }

  getallemps():Observable<Cart[]>
  {
    return this.http.get<Cart[]>(url+"/Cart")
  
  }
  addem(ad:Cart):Observable<Cart>
  {
    return this.http.post<Cart>(url+"/Cart",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(url+"/Cart/"+id)
  }
  update(id:any,ad:Cart):Observable<Cart>
  {
    return this.http.put<Cart>(url+"/Cart/"+id,ad)
  }
  search(id:any):Observable<Cart>
  {
    return this.http.get<Cart>(url+"/Cart/"+id)
  }
  login(em:any,ps:any):Observable<Cart[]>
  {
    return this.http.get<Cart[]>(url+"/Cart/"+em+"/"+ps)
  }
}
