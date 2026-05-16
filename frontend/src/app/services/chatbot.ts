import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ChatbotService {
  private http = inject(HttpClient);

  ask(prompt: string): Observable<string> {
    return this.http.get(`/api/v1/chatbot/ask?prompt=${encodeURIComponent(prompt)}`, { responseType: 'text' });
  }
}
