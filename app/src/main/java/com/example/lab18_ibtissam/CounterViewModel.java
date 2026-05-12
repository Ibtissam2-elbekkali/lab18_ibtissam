package com.example.lab18_ibtissam;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CounterViewModel extends ViewModel {

    // Nommé en l'honneur d'Ibtissam
    private final MutableLiveData<Integer> countIbtissamLiveData = new MutableLiveData<>();

    public CounterViewModel() {
        countIbtissamLiveData.setValue(0);
    }

    public void incrementerIbtissam() {
        Integer current = countIbtissamLiveData.getValue();
        if (current != null) {
            countIbtissamLiveData.setValue(current + 1);
        }
    }

    public void decrementerIbtissam() {
        Integer current = countIbtissamLiveData.getValue();
        if (current != null) {
            countIbtissamLiveData.setValue(current - 1);
        }
    }

    public void reinitialiserIbtissam() {
        countIbtissamLiveData.setValue(0);
    }

    public LiveData<Integer> getCountIbtissam() {
        return countIbtissamLiveData;
    }
}
