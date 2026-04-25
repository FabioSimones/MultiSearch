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
  showErrorToast = false;

  private errorTimeout?: ReturnType<typeof setTimeout>;

  constructor(
    private multisearchService: MultisearchService,
    private cdr: ChangeDetectorRef
  ) {}

  search(): void {
    this.loading = true;
    this.errorMessage = '';
    this.showErrorToast = false;
    this.response = undefined;

    if (this.errorTimeout) {
      clearTimeout(this.errorTimeout);
    }

    this.multisearchService.search(this.term).subscribe({
      next: (data) => {
        this.response = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.errorMessage = err.status === 0
          ? 'Servidor indisponível. Verifique se a API está rodando.'
          : 'Não foi possível realizar a busca.';

        this.loading = false;
        this.showErrorToast = true;
        this.cdr.detectChanges();

        this.errorTimeout = setTimeout(() => {
          this.closeErrorToast();
        }, 5000);
      }
    });
  }

  closeErrorToast(): void {
    this.showErrorToast = false;
    this.errorMessage = '';
    this.cdr.detectChanges();
  }
}
