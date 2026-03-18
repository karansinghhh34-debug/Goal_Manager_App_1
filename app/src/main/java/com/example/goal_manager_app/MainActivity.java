package com.example.goal_manager_app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private GoalViewModel goalViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Goal Manager");
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        final GoalAdapter adapter = new GoalAdapter();
        recyclerView.setAdapter(adapter);

        goalViewModel = new ViewModelProvider(this).get(GoalViewModel.class);
        goalViewModel.getAllGoals().observe(this, goals -> {
            adapter.submitList(goals);
        });

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v -> showGoalDialog(null));

        adapter.setOnItemClickListener(new GoalAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Goal goal) {
                showGoalDialog(goal);
            }

            @Override
            public void onDeleteClick(Goal goal) {
                goalViewModel.delete(goal);
                Toast.makeText(MainActivity.this, "Goal deleted", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onStatusChanged(Goal goal) {
                goalViewModel.update(goal);
            }
        });
    }

    private void showGoalDialog(final Goal goal) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_goal, null);
        builder.setView(view);

        final EditText editTextTitle = view.findViewById(R.id.edit_text_title);
        final EditText editTextDescription = view.findViewById(R.id.edit_text_description);

        if (goal != null) {
            builder.setTitle("Edit Goal");
            editTextTitle.setText(goal.getTitle());
            editTextDescription.setText(goal.getDescription());
        } else {
            builder.setTitle("Add Goal");
        }

        builder.setPositiveButton("Save", (dialog, which) -> {
            String title = editTextTitle.getText().toString().trim();
            String description = editTextDescription.getText().toString().trim();

            if (title.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter a title", Toast.LENGTH_SHORT).show();
                return;
            }

            if (goal != null) {
                goal.setTitle(title);
                goal.setDescription(description);
                goalViewModel.update(goal);
            } else {
                Goal newGoal = new Goal(title, description, false);
                goalViewModel.insert(newGoal);
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        builder.create().show();
    }
}
