import { Injectable } from '@angular/core';
import { AbstractControl, FormArray, FormBuilder, FormGroup, ValidationErrors, Validators } from '@angular/forms';

@Injectable({
  providedIn: 'root',
})
export class StudentFormService {
  constructor(private fb: FormBuilder) {}

  hobbyList = [
    { name: 'Reading' },
    { name: 'Traveling' },
    { name: 'Gaming' },
    { name: 'Sports' }
  ];

  genders: string[] = ['Male', 'Female'];

  hobbyValidator(control: AbstractControl): ValidationErrors | null {
    const selected = control.value.some((v: boolean) => v === true);
    return selected ? null : { required: true };
  }

  createForm(): FormGroup {
    return this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      country: ['', Validators.required],
      gender: ['', Validators.required],
      hobbies: this.fb.array(
        this.hobbyList.map(() => this.fb.control(false)),
        this.hobbyValidator
      )
    });
  }

  getHobbies(form: FormGroup): FormArray {
    return form.get('hobbies') as FormArray;
  }

  getSelectedHobbies(form: FormGroup): string[] {
    const hobbiesArray = this.getHobbies(form).value;

    return hobbiesArray
      .map((checked: boolean, i: number) =>
        checked ? this.hobbyList[i].name : null
      )
      .filter(Boolean);
  }

  resetForm(form: FormGroup): void {
    form.reset({
      name: '',
      email: '',
      country: '',
      gender: '',
      hobbies: this.hobbyList.map(() => false)
    });
  }
}
