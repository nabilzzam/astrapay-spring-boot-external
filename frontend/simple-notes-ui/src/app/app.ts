import { Component, OnInit } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NoteService, Note } from './services/note.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, NgFor, NgIf],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App implements OnInit {

  notes: Note[] = [];
  title = '';
  content = '';

  constructor(private noteService: NoteService) {}

  ngOnInit() {
    this.loadNotes();
  }

  loadNotes() {
    this.noteService.getAll().subscribe(res => {
      this.notes = res;
    });
  }

  createNote() {
    if (!this.title.trim() || !this.content.trim()) {
      return;
    }

    const note: Note = {
      title: this.title,
      content: this.content
    };

    this.noteService.create(note).subscribe(() => {
      this.title = '';
      this.content = '';
      this.loadNotes();
    });
  }

  deleteNote(id: number) {
    this.noteService.delete(id).subscribe(() => {
      this.loadNotes();
    });
  }
}