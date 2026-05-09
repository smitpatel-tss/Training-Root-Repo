import { Component, signal } from '@angular/core';
import { FormArray, FormGroup } from '@angular/forms';
import { StudentFormService } from './services/student-form-service';
import { StudentApiService } from './services/student-api-service';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('StudentReactiveFormService');

  studentForm!: FormGroup;

  genders: string[] = [];
  hobbyList: any[] = [];
  students: any[] | null = null;

  constructor(private formService: StudentFormService, 
              private apiService: StudentApiService) {}

  ngOnInit(): void {
    this.studentForm = this.formService.createForm();

    this.genders = this.formService.genders;
    this.hobbyList = this.formService.hobbyList;

  }

  get hobbies(): FormArray {
    return this.formService.getHobbies(this.studentForm);
  }

  onSubmit(): void {
    if (this.studentForm.invalid) {
      this.studentForm.markAllAsTouched();
      return;
    }

    const selectedHobbies =
      this.formService.getSelectedHobbies(this.studentForm);

    const formData = {
      ...this.studentForm.value,
      hobbies: selectedHobbies
    };

    this.apiService.saveStudent(formData).subscribe({
      next: (res : any) => {
        console.log('SUCCESS:', res);

        this.formService.resetForm(this.studentForm);

      },
      error: (err : any) => {
        console.error('ERROR:', err);
      }
    });
 
  }

  loadStudents(): void {
  this.apiService.getStudents().subscribe({
    next: (res: any) => {
      console.log('STUDENTS:', res);
      this.students = res;
    },
    error: (err: any) => {
      console.error('ERROR:', err);
    }
  });
}
}