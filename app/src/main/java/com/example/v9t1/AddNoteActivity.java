package com.example.v9t1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
    }

    public void addNote(View view) {
        EditText TitleEdit = findViewById(R.id.TitleEdit);
        EditText ContentEdit = findViewById(R.id.ContentEdit);
        String title = TitleEdit.getText().toString();
        String content = ContentEdit.getText().toString();
        Note note = new Note(title, content);
        NoteStorage.getInstance().addNote(note);
        TitleEdit.setText("");
        ContentEdit.setText("");
    }
}