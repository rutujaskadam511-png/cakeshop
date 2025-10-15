import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Customerorder } from '../models/customerorder';
import url from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class CustomerorderService {

  constructor(private http:HttpClient) { }

  getallemps():Observable<Customerorder[]>
  {
    return this.http.get<Customerorder[]>(url+"/Customerorder")
  
  }
  addem(ad:Customerorder):Observable<Customerorder>
  {
    return this.http.post<Customerorder>(url+"/Customerorder",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(url+"/Customerorder/"+id)
  }
  update(id:any,ad:Customerorder):Observable<Customerorder>
  {
    return this.http.put<Customerorder>(url+"/Customerorder/"+id,ad)
  }
  search(id:any):Observable<Customerorder>
  {
    return this.http.get<Customerorder>(url+"/Customerorder/"+id)
  }
  login(em:any,ps:any):Observable<Customerorder[]>
  {
    return this.http.get<Customerorder[]>(url+"/Customerorder/"+em+"/"+ps)
  }
}
