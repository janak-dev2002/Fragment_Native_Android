package com.example.fragment.viewmodel_demo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DemoViewModel extends ViewModel {

    // MutableLiveData that can be observed for changes.
    // Private MutableLiveData to control write access from within ViewModel.
    private final MutableLiveData<String> _data = new MutableLiveData<>();

    // Public LiveData that is immutable from outside, used for observation.
    public final LiveData<String> data = _data;

    private int counter = 0;

    public DemoViewModel() {
        // Initialize with some default data
        _data.setValue("Initial data from ViewModel");
    }

    // Method to update the data. This would typically be triggered by user interaction or other events.
    public void updateData() {
        counter++;
        _data.setValue("Updated data - Count: " + counter);
    }

    // ViewModels are cleared when the owner (Activity/Fragment) is finished.
    // This is a good place to clean up any resources if needed, though for LiveData it's often not necessary
    // as it respects the lifecycle of its observers.
    @Override
    protected void onCleared() {
        super.onCleared();
        // Example: cancel long-running operations, release resources.
        System.out.println("DemoViewModel onCleared");
    }
}
