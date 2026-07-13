import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { EscenaTourResponse } from '../dto/escena-tour-response';

@Injectable({
  providedIn: 'root'
})
export class TourService {
  private http = inject(HttpClient);
  private apiUrl = '/api/v1/tour';

  obtenerRecorridoCompleto(): Observable<EscenaTourResponse[]> {
    return this.http.get<EscenaTourResponse[]>(this.apiUrl);
  }
}
