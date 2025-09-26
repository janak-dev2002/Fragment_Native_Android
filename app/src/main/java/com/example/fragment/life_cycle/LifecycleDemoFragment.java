package com.example.fragment.life_cycle;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.fragment.R;

public class LifecycleDemoFragment extends Fragment {

    private static final String TAG = "LifecycleDemoFragment";
    // Example: A reference to a listener in the hosting Activity.
    // private OnItemSelectedListener listener;

    // Called when the fragment is first attached to its context (Activity).
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d(TAG, "onAttach: Fragment attached to Activity");
        // Real-world use cases:
        // - Cast the context to an interface type to communicate with the Activity:
        //   if (context instanceof OnItemSelectedListener) {
        //       listener = (OnItemSelectedListener) context;
        //   } else {
        //       throw new RuntimeException(context.toString() + " must implement OnItemSelectedListener");
        //   }
        // - Get arguments passed from the Activity.
        // - Initialize dependencies that require a Context (e.g., SharedPreferences, databases).
    }

    // Called to do initial creation of the fragment.
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Fragment created");
        // Real-world use cases:
        // - Initialize non-view related members (e.g., Adapters, ViewModels, Presenters).
        // - Retain instance for configuration changes: setRetainInstance(true) (Use with caution, ViewModels are preferred).
        // - Restore saved state: if (savedInstanceState != null) { myData = savedInstanceState.getString("data_key"); }
        // - Start background tasks that don't interact with the UI directly.
    }

    // Called to create the view hierarchy associated with the fragment.
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateView: Fragment view being created");
        // Real-world use cases:
        // - Inflate the XML layout: View view = inflater.inflate(R.layout.fragment_lifecycle_demo, container, false);
        // - Initialize UI elements: TextView myTextView = view.findViewById(R.id.my_text_view);
        // - Setup ViewBinding: FragmentLifecycleDemoBinding binding = FragmentLifecycleDemoBinding.inflate(inflater, container, false); return binding.getRoot();
        return inflater.inflate(R.layout.fragment_lifecycle_demo, container, false);
    }

    // Called after the fragment's view has been created and inflated.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d(TAG, "onViewCreated: Fragment view is now created and available");
        // Real-world use cases:
        // - Find and configure views: myTextView.setText("Hello"); button.setOnClickListener(v -> {});
        // - Setup RecyclerView adapters and item click listeners.
        // - Observe LiveData from ViewModels to update UI: viewModel.getUser().observe(getViewLifecycleOwner(), user -> { updateUI(user); });
        // - Restore view state: if (savedInstanceState != null) { myRecyclerView.getLayoutManager().onRestoreInstanceState(savedInstanceState.getParcelable("recycler_state")); }
        // - Start animations for views.
    }

    // Called when the fragment's activity has completed its own onCreate() method.
    // Deprecated: Use onViewCreated for view setup and onStart for tasks that need the view to be visible.
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Log.d(TAG, "onActivityCreated: Host Activity's onCreate() completed");
        // Generally, avoid using this. Prefer onViewCreated for view-related logic or onStart for other initializations.
    }

    // Called when the fragment becomes visible to the user.
    @Override
    public void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Fragment is now visible");
        // Real-world use cases:
        // - Register listeners for sensors (e.g., GPS, accelerometer) that should only run when the UI is visible.
        // - Start animations or video playback that were stopped in onStop().
        // - Refresh data from a remote server if it might have changed while the fragment was not visible.
        // - Start observing data sources that are only relevant when the fragment is visible.
    }

    // Called when the fragment is visible and interacting with the user.
    @Override
    public void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Fragment is active and can interact with the user");
        // Real-world use cases:
        // - Acquire exclusive resources like the camera or microphone.
        // - Resume tasks that were paused in onPause (e.g., animations, media playback, sensor listening).
        // - Start foreground services that require user interaction.
    }

    // Called when the fragment is no longer interacting with the user.
    @Override
    public void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Fragment is no longer interacting with the user");
        // Real-world use cases:
        // - Release exclusive resources (e.g., camera: camera.release()).
        // - Pause ongoing operations that should not continue if the fragment is not active (e.g., video playback: mediaPlayer.pause()).
        // - Save any persistent state: SharedPreferences.Editor editor = prefs.edit(); editor.putString("draft_text", editText.getText().toString()); editor.apply();
        //   (Note: onSaveInstanceState is better for UI state that needs to survive process death).
        // - Unregister broadcast receivers or listeners that are not needed when the fragment is not in the foreground.
    }

    // Called when the fragment is no longer visible to the user.
    @Override
    public void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Fragment is no longer visible");
        // Real-world use cases:
        // - Perform more significant resource cleanup than in onPause().
        // - Unregister sensor listeners or other system services that were registered in onStart().
        // - Stop animations or other visual tasks.
        // - Cancel long-running background tasks if they are no longer needed (e.g., network requests that are tied to this specific UI instance).
    }

    // Called to ask the fragment to save its current dynamic state.
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState: Saving fragment's dynamic state");
        // Real-world use cases:
        // - Save UI state not automatically handled by the framework (e.g., current search query in a text field, scroll position of a custom view).
        //   outState.putString("current_query", searchQuery);
        //   outState.putParcelable("recycler_state", myRecyclerView.getLayoutManager().onSaveInstanceState());
        // This method is called when the fragment is about to be destroyed and recreated (e.g., due to configuration change or low memory).
    }

    // Called when the view previously created by onCreateView() has been detached from the fragment.
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Log.d(TAG, "onDestroyView: Fragment's view is being destroyed");
        // Real-world use cases:
        // - Clean up resources associated specifically with the fragment's view.
        // - Remove listeners set on views to prevent memory leaks: button.setOnClickListener(null);
        // - Nullify references to views to allow them to be garbage collected: myTextView = null;
        // - If using ViewBinding, set the binding variable to null: binding = null;
        // - Stop any observers tied to getViewLifecycleOwner().
    }

    // Called when the fragment is no longer in use. This is the final call.
    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Fragment is being destroyed");
        // Real-world use cases:
        // - Release resources that were acquired in onCreate() or onAttach() and not released elsewhere.
        // - Clean up any long-running background tasks or threads started by the fragment.
        // - Unregister from event buses or other global listeners.
        // - If setRetainInstance(true) was used, this is where you clean up those retained resources if the fragment is truly being destroyed (not just for config change).
    }

    // Called when the fragment is detached from its context (Activity).
    @Override
    public void onDetach() {
        super.onDetach();
        Log.d(TAG, "onDetach: Fragment detached from Activity");
        // Real-world use cases:
        // - Nullify references to the Activity or Context to prevent memory leaks: listener = null;
        // - Perform any final cleanup related to the Activity-Fragment interaction.
    }
}
