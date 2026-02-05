package com.example.organise.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.organise.R;
import com.example.organise.database.DatabaseHelper;

public class ViewTaskActivity extends AppCompatActivity {

    private TextView tvTitle, tvDesc, tvDate;
    private Button btnDelete;
    private DatabaseHelper databaseHelper;
    private int taskId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_task);

        databaseHelper = new DatabaseHelper(this);

        // Ánh xạ
        tvTitle = findViewById(R.id.tvDetailTitle);
        tvDesc = findViewById(R.id.tvDetailDescription);
        tvDate = findViewById(R.id.tvDetailDate);
        btnDelete = findViewById(R.id.btnDelete);

        // Hiển thị nút Back (Giải quyết vấn đề của bạn)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Task Details");
        }

        // Nhận dữ liệu từ Intent
        if (getIntent() != null) {
            taskId = getIntent().getIntExtra("id", -1);
            tvTitle.setText(getIntent().getStringExtra("title"));
            tvDesc.setText(getIntent().getStringExtra("desc"));
            tvDate.setText(getIntent().getStringExtra("date"));
        }

        // Xử lý Xóa
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmDelete();
            }
        });
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Task")
                .setMessage("Are you sure you want to delete this task?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        if (taskId != -1) {
                            databaseHelper.deleteTask(taskId);
                            Toast.makeText(ViewTaskActivity.this, "Deleted!", Toast.LENGTH_SHORT).show();
                            finish(); // Đóng màn hình, quay về danh sách
                        }
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    // Xử lý sự kiện bấm nút Back trên Toolbar
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}