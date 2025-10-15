import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Adminlogin } from '../models/adminlogin';
@Injectable({
  providedIn: 'root'
})
export class AdminloginService {

  constructor(private http:HttpClient) { }

  getallemps():Observable<Adminlogin[]>
  {
    return this.http.get<Adminlogin[]>(url+"/Adminlogin")
  
  }
  addem(ad:Adminlogin):Observable<Adminlogin>
  {
    return this.http.post<Adminlogin>(url+"/Adminlogin",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(url+"/Adminlogin/"+id)
  }
  update(id:any,ad:Adminlogin):Observable<Adminlogin>
  {
    return this.http.put<Adminlogin>(url+"/Adminlogin/"+id,ad)
  }
  search(id:any):Observable<Adminlogin>
  {
    return this.http.get<Adminlogin>(url+"/Adminlogin/"+id)
  }
  login(em:any,ps:any):Observable<Adminlogin[]>
  {
    return this.http.get<Adminlogin[]>(url+"/Adminlogin/"+em+"/"+ps)
  }
}
