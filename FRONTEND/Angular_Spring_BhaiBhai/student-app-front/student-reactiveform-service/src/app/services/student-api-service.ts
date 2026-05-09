import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class StudentApiService {
  private baseUrl = 'http://localhost:8080/api/students';

  constructor(private http: HttpClient) {}

  saveStudent(data: any): Observable<any> {
    return this.http.post(this.baseUrl, data);
  }

  getStudents(): Observable<any> {
    return this.http.get(this.baseUrl);
  }
}
