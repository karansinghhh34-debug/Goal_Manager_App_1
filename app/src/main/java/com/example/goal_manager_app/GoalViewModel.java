package com.example.goal_manager_app;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class GoalViewModel extends AndroidViewModel {
    private GoalRepository mRepository;
    private final LiveData<List<Goal>> mAllGoals;

    public GoalViewModel(@NonNull Application application) {
        super(application);
        mRepository = new GoalRepository(application);
        mAllGoals = mRepository.getAllGoals();
    }

    public LiveData<List<Goal>> getAllGoals() {
        return mAllGoals;
    }

    public void insert(Goal goal) {
        mRepository.insert(goal);
    }

    public void update(Goal goal) {
        mRepository.update(goal);
    }

    public void delete(Goal goal) {
        mRepository.delete(goal);
    }
}
