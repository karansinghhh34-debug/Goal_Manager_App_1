package com.example.goal_manager_app;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class GoalRepository {
    private GoalDao mGoalDao;
    private LiveData<List<Goal>> mAllGoals;

    GoalRepository(Application application) {
        GoalDatabase db = GoalDatabase.getDatabase(application);
        mGoalDao = db.goalDao();
        mAllGoals = mGoalDao.getAllGoals();
    }

    LiveData<List<Goal>> getAllGoals() {
        return mAllGoals;
    }

    void insert(Goal goal) {
        GoalDatabase.databaseWriteExecutor.execute(() -> {
            mGoalDao.insert(goal);
        });
    }

    void update(Goal goal) {
        GoalDatabase.databaseWriteExecutor.execute(() -> {
            mGoalDao.update(goal);
        });
    }

    void delete(Goal goal) {
        GoalDatabase.databaseWriteExecutor.execute(() -> {
            mGoalDao.delete(goal);
        });
    }
}
