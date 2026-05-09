import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: false,
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
  tasks: any[] = [];
  completedTasks: any[] = [];
  newTask: string = '';

  addTask() {
    if (!this.newTask.trim()) return;

    const task = {
      id: Date.now(),
      title: this.newTask,
      completed: false
    };

    this.tasks.push(task);
    this.newTask = '';
  }

  completeTask(taskId: number) {
    const task = this.tasks.find(t => t.id === taskId);
    if (!task) return;

    this.tasks = this.tasks.filter(t => t.id !== taskId);

    task.completed = true;
    this.completedTasks.push(task);
  }

  deleteTask(taskId: number, isCompleted: boolean) {
    if (isCompleted) {
      this.completedTasks = this.completedTasks.filter(t => t.id !== taskId);
    } else {
      this.tasks = this.tasks.filter(t => t.id !== taskId);
    }
  }
}