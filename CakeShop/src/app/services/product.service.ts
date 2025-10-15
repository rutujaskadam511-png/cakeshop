import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Product } from '../models/product';
import url from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  constructor(private http:HttpClient) { }

  getallemps():Observable<Product[]>
  {
    return this.http.get<Product[]>(url+"/Product")
  
  }
  addem(ad:Product):Observable<Product>
  {
    return this.http.post<Product>(url+"/Product",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(url+"/Product/"+id)
  }
  update(id:any,ad:Product):Observable<Product>
  {
    return this.http.put<Product>(url+"/Product/"+id,ad)
  }
  search(id:any):Observable<Product>
  {
    return this.http.get<Product>(url+"/Product/"+id)
  }
 
}
