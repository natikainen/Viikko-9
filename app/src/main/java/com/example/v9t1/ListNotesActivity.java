package com.example.v9t1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListNotesActivity extends AppCompatActivity {
    private NoteStorage storage;
    private RecyclerView ListNotesRV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_notes);

        storage = NoteStorage.getInstance();

        ListNotesRV = findViewById(R.id.ListNotesRV);
        ListNotesRV.setLayoutManager(new LinearLayoutManager(this));
        ListNotesRV.setAdapter(new NoteListAdapter(getApplicationContext(), storage.getNotes()));
    }
}