package com.lautaro.todoapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;



public class MainActivity extends AppCompatActivity {

    private List<Task> taskList;
    private TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etTask = findViewById(R.id.etTask);
        Button btnAdd = findViewById(R.id.btnAdd);
        RecyclerView recycler = findViewById(R.id.recyclerTasks);

        taskList = new ArrayList<>();
        adapter = new TaskAdapter(taskList);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String text = etTask.getText().toString().trim();
            if (!text.isEmpty()) {
                taskList.add(new Task(text));
                adapter.notifyItemInserted(taskList.size() - 1);
                etTask.setText("");
            }
        });
        Button btnDeleteCompleted = findViewById(R.id.btnDeleteCompleted);
        btnDeleteCompleted.setOnClickListener(v -> {

            Iterator<Task> iterator = taskList.iterator();

            while (iterator.hasNext()) {
                Task task = iterator.next();
                if (task.isCompleted()) {
                    iterator.remove();
                }
            }

            adapter.notifyDataSetChanged();
        });

    }
}
