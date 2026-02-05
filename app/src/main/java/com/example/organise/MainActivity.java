package com.example.organise;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.organise.activity.NewTaskActivity;
import com.example.organise.activity.TaskListActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnViewTodos;
    private Button btnNewTodo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        btnViewTodos = findViewById(R.id.btnViewTodos);
        btnNewTodo = findViewById(R.id.btnNewTodo);

        // Sự kiện click nút VIEW TO-DO'S -> Chuyển sang TaskListActivity
        btnViewTodos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TaskListActivity.class);
                startActivity(intent);
            }
        });

        // Sự kiện click nút NEW TO-DO -> Chuyển sang NewTaskActivity
        btnNewTodo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, NewTaskActivity.class);
                startActivity(intent);
            }
        });
    }
}