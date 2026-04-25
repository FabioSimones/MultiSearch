import { Component } from '@angular/core';
import { SearchPageComponent } from './components/search-page/search-page';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [SearchPageComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class AppComponent {}
