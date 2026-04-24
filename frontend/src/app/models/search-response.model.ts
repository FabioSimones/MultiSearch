export interface SearchResponse {
  term: string;
  total: number;
  groups: SearchGroup[];
}

export interface SearchGroup {
  type: string;
  label: string;
  count: number;
  items: SearchItem[];
}

export interface SearchItem {
  id: string;
  title: string;
  description: string;
  type: string;
}
