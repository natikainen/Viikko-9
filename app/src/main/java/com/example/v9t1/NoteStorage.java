package com.example.v9t1;
import java.util.ArrayList;
public class NoteStorage {
    private ArrayList<Note> notes = new ArrayList<>();
    private static NoteStorage storage = null;

    private NoteStorage() {
    }
    public static NoteStorage getInstance() {
        if (storage == null) {
            storage = new NoteStorage();
        }
        return storage;
    }
    public ArrayList<Note> getNotes() {
        return notes;
    }
    public void addNote(Note note) {
        notes.add(note);
    }

}
