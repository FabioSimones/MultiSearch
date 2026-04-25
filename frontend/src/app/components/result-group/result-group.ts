import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { SearchGroup } from '../../models/search-response.model';

@Component({
  selector: 'app-result-group',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './result-group.html',
  styleUrl: './result-group.css'
})
export class ResultGroupComponent {
  @Input() group!: SearchGroup;
}
