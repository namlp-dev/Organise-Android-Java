package com.example.organise.activity; // Hoặc package com.example.organise

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.organise.R;
import com.example.organise.database.DatabaseHelper;
import com.example.organise.model.Task;

import java.util.Calendar;

public class NewTaskActivity extends AppCompatActivity {

    private EditText etTitle, etDescription, etDate;
    private Button btnCalendar, btnSaveTask;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_task);

        // Khởi tạo DB Helper
        databaseHelper = new DatabaseHelper(this);

        // Ánh xạ View
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etDate = findViewById(R.id.etDate);
        btnCalendar = findViewById(R.id.btnCalendar);
        btnSaveTask = findViewById(R.id.btnSaveTask);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("New Task"); // Đặt tên tiêu đề
        }

        // 1. Sự kiện chọn ngày (DatePicker)
        btnCalendar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        // 2. Sự kiện Lưu Task
        btnSaveTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTask();
            }
        });
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int selectedYear, int selectedMonth, int selectedDay) {
                        // Lưu ý: month bắt đầu từ 0
                        String dateString = selectedDay + "-" + (selectedMonth + 1) + "-" + selectedYear;
                        etDate.setText(dateString);
                    }
                },
                year, month, day
        );
        datePickerDialog.show();
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String date = etDate.getText().toString().trim();

        // Validate cơ bản
        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Please enter Title and Date", Toast.LENGTH_SHORT).show();
            return;
        }

        // Tạo object Task và lưu vào DB
        Task newTask = new Task(title, description, date);
        long result = databaseHelper.addTask(newTask);

        if (result > 0) {
            Toast.makeText(this, "Task Saved!", Toast.LENGTH_SHORT).show();
            finish(); // Đóng màn hình này để quay về trang trước
        } else {
            Toast.makeText(this, "Save Failed!", Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Đóng màn hình hiện tại để quay về màn hình trước
        return true;
    }
}