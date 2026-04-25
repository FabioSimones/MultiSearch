import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { SearchResponse } from '../models/search-response.model';

@Injectable({
  providedIn: 'root',
})
export class MultisearchService {
  private readonly apiUrl = 'http://localhost:8080/api/search';

  constructor(private http: HttpClient) {}

  search(term: string) {
    return this.http.get<SearchResponse>(this.apiUrl, {
      params: { term: term ?? '' },
    });
  }
}
