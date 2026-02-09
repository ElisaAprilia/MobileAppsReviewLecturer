package com.example.mobileappsreviewlecturer;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.Arrays;

import javax.security.auth.Subject;

public class MainActivity extends AppCompatActivity {
    private ListView courseListView;
    private LinearLayout courseDetailLayout;
    private TextView courseTitleTextView;
    private EditText lecturerNameEditText;
    private RatingBar courseRatingBar;
    private EditText reviewEditText;
    private Button submitReviewButton;

    private DatabaseReference databaseReference;
    private DatabaseReference courseReference;
    private ArrayList<String> courseList;
    private ArrayList<String> SubjectList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        courseListView = findViewById(R.id.course);
        courseDetailLayout = findViewById(R.id.courseDetailLayout);
        courseTitleTextView = findViewById(R.id.courseTitleTextView);
        lecturerNameEditText = findViewById(R.id.lecturerNameEditText);
        courseRatingBar = findViewById(R.id.courseRatingBar);
        reviewEditText = findViewById(R.id.reviewEditText);
        submitReviewButton = findViewById(R.id.submitReviewButton);

        databaseReference = FirebaseDatabase.getInstance().getReference().child("Reviews");
        courseReference = FirebaseDatabase.getInstance().getReference().child("course");

        courseList = new ArrayList<>(Arrays.asList("Programming Concepts", "Web Programming", "Calculus", "Computer Organization and Architecture",
                "Discrete Mathematics", "Linear Algebra", "Economic Survival Business Creation", "Database SystNameem", "Probability and Statistic",
                "Object Oriented and Visual Programming", "Server Side Internet Programming", "Religion", "Pancasila", "Citizenship",
                "Indonesian Language", "Network Security", "Data Structure and algorithm", "Microcontroller", "Computer Graphics and Animation",
                "IoT Programming", "Wireless and Mobile Programming" ));

        SubjectList = new ArrayList<>(courseList);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, courseList);
        courseListView.setAdapter(adapter);

        courseListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String selectedCourse = courseList.get(i);
                showCourseDetail(selectedCourse, " ");
            }
        });
        submitReviewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                float rating = courseRatingBar.getRating();
                String review = reviewEditText.getText().toString();
                String lecturerName = lecturerNameEditText.getText().toString();
                String courseName = courseTitleTextView.getText().toString();

                saveReviewAndCourseToFirebase(courseName, lecturerName, rating, review);

                Toast.makeText(MainActivity.this, "Review saved", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showCourseDetail(String courseName, String lecturerName) {
        courseDetailLayout.setVisibility(View.VISIBLE);
        courseTitleTextView.setText(courseName);
        lecturerNameEditText.setText(lecturerName);
        courseRatingBar.setRating(0);
        reviewEditText.setText("");
    }

    private void saveReviewAndCourseToFirebase(String SubjectList, String lecturerName, float rating, String review) {
        DatabaseReference reviewRef = databaseReference.push();
        reviewRef.child("course").setValue(SubjectList);
        reviewRef.child("lecturerName").setValue(lecturerName);
        reviewRef.child("rating").setValue(rating);
        reviewRef.child("review").setValue(review);

        DatabaseReference courseRef = courseReference.child(SubjectList);
        courseRef.child("lecturerName").setValue(lecturerName);
    }
}