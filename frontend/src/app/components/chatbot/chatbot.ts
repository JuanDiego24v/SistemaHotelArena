import { Component, ElementRef, ViewChild, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ChatbotService } from '../../services/chatbot';
import { DomSanitizer, SafeHtml } from '@angular/platform-browser';

declare const marked: any;

interface ChatMessage {
  sender: 'user' | 'bot';
  text: string;
  html: SafeHtml;
}

@Component({
  selector: 'app-chatbot',
  imports: [CommonModule, FormsModule],
  templateUrl: './chatbot.html',
  styleUrl: './chatbot.css'
})
export class ChatbotComponent {
  private chatbotService = inject(ChatbotService);
  private sanitizer = inject(DomSanitizer);

  @ViewChild('messagesContainer') private messagesContainer!: ElementRef;

  isOpen = signal<boolean>(false);
  isTyping = signal<boolean>(false);
  currentInput = '';
  
  messages = signal<ChatMessage[]>([
    {
      sender: 'bot',
      text: '¡Hola! Soy tu asistente del Hotel Arena. ¿En qué puedo ayudarte hoy? Puedo ayudarte a consultar disponibilidad o realizar una reserva.',
      html: this.sanitizer.bypassSecurityTrustHtml('¡Hola! Soy tu asistente del Hotel Arena. ¿En qué puedo ayudarte hoy? Puedo ayudarte a consultar disponibilidad o realizar una reserva.')
    }
  ]);

  toggleChat() {
    this.isOpen.update(v => !v);
  }

  sendMessage() {
    const text = this.currentInput.trim();
    if (!text) return;

    // Add user message
    this.messages.update(msgs => [...msgs, {
      sender: 'user',
      text: text,
      html: this.sanitizer.bypassSecurityTrustHtml(text)
    }]);

    this.currentInput = '';
    this.isTyping.set(true);
    this.scrollToBottom();

    this.chatbotService.ask(text).subscribe({
      next: (response) => {
        let htmlStr = response;
        try {
          if (typeof marked !== 'undefined') {
            htmlStr = marked.parse(response);
          }
        } catch (e) {
          console.warn('Marked not available or failed', e);
        }

        this.messages.update(msgs => [...msgs, {
          sender: 'bot',
          text: response,
          html: this.sanitizer.bypassSecurityTrustHtml(htmlStr)
        }]);
        this.isTyping.set(false);
        this.scrollToBottom();
      },
      error: (err) => {
        console.error('Chatbot error:', err);
        const errMsg = '[DEBUG ERROR]: No se pudo contactar con el asistente.';
        this.messages.update(msgs => [...msgs, {
          sender: 'bot',
          text: errMsg,
          html: this.sanitizer.bypassSecurityTrustHtml(errMsg)
        }]);
        this.isTyping.set(false);
        this.scrollToBottom();
      }
    });
  }

  private scrollToBottom() {
    setTimeout(() => {
      if (this.messagesContainer) {
        const el = this.messagesContainer.nativeElement;
        el.scrollTop = el.scrollHeight;
      }
    }, 50);
  }
}
