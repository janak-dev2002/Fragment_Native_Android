package com.example.fragment.viewmodel_demo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.fragment.R;

public class ViewModelDemoFragment extends Fragment {

    private DemoViewModel viewModel;
    private TextView textViewData;
    private Button buttonUpdateData;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Get the ViewModel.
        // Use requireActivity() as the ViewModelStoreOwner to scope the ViewModel to the Activity.
        // This means the ViewModel will be shared among all fragments of this Activity and will survive fragment recreation.
        // If you want a ViewModel scoped only to this fragment, use `this` instead of `requireActivity()`.
        viewModel = new ViewModelProvider(requireActivity()).get(DemoViewModel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_viewmodel_demo, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        textViewData = view.findViewById(R.id.textViewData);
        buttonUpdateData = view.findViewById(R.id.buttonUpdateData);

        // Observe the LiveData from the ViewModel.
        // The onChanged callback will be triggered when the data changes and also initially with the current data.
        // getViewLifecycleOwner() ensures that the observer is only active when the Fragment's view is alive,
        // preventing crashes and unnecessary updates.
        viewModel.data.observe(getViewLifecycleOwner(), newData -> {
            // Update the UI when data changes
            textViewData.setText(newData);
        });

        // Set a click listener for the button to update data in the ViewModel.
        buttonUpdateData.setOnClickListener(v -> {
            viewModel.updateData();
        });
    }
}
