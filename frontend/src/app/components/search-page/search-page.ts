import { Component, ChangeDetectorRef } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { MultisearchService } from '../../services/multisearch.service';
import { SearchResponse } from '../../models/search-response.model';
import { ResultGroupComponent } from '../result-group/result-group';

@Component({
  selector: 'app-search-page',
  standalone: true,
  imports: [CommonModule, FormsModule, ResultGroupComponent],
  templateUrl: './search-page.html',
  styleUrl: './search-page.css'
})
export class SearchPageComponent {
  term = '';
  response?: SearchResponse;
  loading = false;
  errorMessage = '';

  constructor(
    private multisearchService: MultisearchService,
    private cdr: ChangeDetectorRef
  ) {}

  search(): void {
    this.loading = true;
    this.errorMessage = '';
    this.response = undefined;

    this.multisearchService.search(this.term).subscribe({
      next: (data) => {
        this.response = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.errorMessage = 'Não foi possível realizar a busca.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }
}
