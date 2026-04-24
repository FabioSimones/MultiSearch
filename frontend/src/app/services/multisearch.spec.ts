import { TestBed } from '@angular/core/testing';

import { Multisearch } from './multisearch';

describe('Multisearch', () => {
  let service: Multisearch;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Multisearch);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
