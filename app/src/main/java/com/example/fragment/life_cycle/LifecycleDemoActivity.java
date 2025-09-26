package com.example.fragment.life_cycle;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.fragment.R;

public class LifecycleDemoActivity extends AppCompatActivity {

    private static final String TAG = "LifecycleDemoActivity";

    // Called when the activity is first created.
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Activity created");
        // Real-world use cases:
        // - Set the content view: setContentView(R.layout.activity_lifecycle_demo);
        // - Initialize UI elements like Toolbar, NavController.
        // - Initialize essential components: adapters, ViewModel instances.
        // - Restore saved state: if (savedInstanceState != null) { score = savedInstanceState.getInt("player_score"); }
        // - Load initial data for the activity, possibly from a ViewModel or local/remote data source.
        setContentView(R.layout.activity_lifecycle_demo);

        if (savedInstanceState == null) {
            Log.d(TAG, "onCreate: Adding LifecycleDemoFragment for the first time");
            // This is where the Activity tells the FragmentManager to add our fragment.
            // This will trigger Fragment's onAttach, onCreate, onCreateView, onViewCreated, onActivityCreated (deprecated), onStart, onResume.
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            LifecycleDemoFragment fragment = new LifecycleDemoFragment();
            fragmentTransaction.add(R.id.fragment_container_view, fragment, "LifecycleDemoFragmentTag");
            fragmentTransaction.commit();
        } else {
            Log.d(TAG, "onCreate: Activity is being recreated, Fragment should be restored by FragmentManager if it was added with a tag or ID.");
            // Example: LifecycleDemoFragment fragment = (LifecycleDemoFragment) getSupportFragmentManager().findFragmentByTag("LifecycleDemoFragmentTag");
        }
    }

    // Called when the activity is becoming visible to the user.
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Activity is now visible");
        // Real-world use cases:
        // - Register BroadcastReceivers that should only be active while the activity is visible.
        // - Start animations or UI updates that should run when the activity is visible.
        // - Check for necessary permissions or system settings required for the activity to function.
        // - Refresh data if it's likely to be stale (e.g., location updates, social media feed).
    }

    // Called when the activity will start interacting with the user.
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Activity is active and can interact");
        // Real-world use cases:
        // - Start or resume media playback (e.g., music, video) that was paused in onPause().
        // - Begin listening for sensor data (e.g., accelerometer, GPS) if not already started in onStart().
        // - Acquire exclusive resources (e.g., camera, microphone).
        // - Start any services that need to run while the activity is in the foreground.
    }

    // Called when the system is about to pause the activity.
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Activity is being paused");
        // Real-world use cases:
        // - Release exclusive resources (e.g., camera.release(), stop sensor listeners).
        // - Pause or stop media playback.
        // - Save any unsaved data or user input that should be persisted (e.g., draft email, form data).
        //   (Note: onSaveInstanceState is better for UI state that needs to survive process death).
        // - Unregister BroadcastReceivers or listeners that are not needed when the activity is not in the foreground.
        // - Commit any pending SharedPreferences edits.
    }

    // Called when the activity is no longer visible to the user.
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Activity is no longer visible");
        // Real-world use cases:
        // - Perform more significant resource cleanup than in onPause().
        // - Stop animations or CPU-intensive tasks that don't need to run when the activity is not visible.
        // - Persist application state that should be saved before the activity might be killed.
        // - Unregister any listeners/callbacks that were set up in onStart().
    }

    // Called before the activity is destroyed.
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Activity is being destroyed");
        // Real-world use cases:
        // - Perform final cleanup of all resources (e.g., close database connections, release long-held references).
        // - Terminate background threads or services started by the activity.
        // - Unregister from any global event buses or services.
        // - This is the last chance to clean up; if isFinishing() is true, the Activity is gone for good.
        //   If it's due to a configuration change, onCreate will be called again.
    }

    // Called by the system when the activity is started or restarted after being stopped.
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart: Activity is being restarted");
        // Real-world use cases:
        // - Restore specific state or re-initialize components that were explicitly torn down in onStop(),
        //   but are needed again now that the activity is coming back to the foreground.
        // - Typically followed by onStart() and onResume().
    }

    // Called to retrieve per-instance state from an activity before it is killed
    // so that the state can be restored in onCreate(Bundle) or onRestoreInstanceState(Bundle).
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState: Saving Activity's dynamic state");
        // Real-world use cases:
        // - Save UI state like text in EditTexts (though often handled by framework), scroll positions, selected items.
        // - Save any dynamic data that is crucial for restoring the user's current interaction state.
        //   outState.putString("user_query", currentSearchQuery);
        //   outState.putInt("current_tab_index", viewPager.getCurrentItem());
    }

    // This method is called after onStart() when the activity is being re-initialized from a previously saved state.
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Log.d(TAG, "onRestoreInstanceState: Restoring Activity's dynamic state");
        // Real-world use cases:
        // - Restore the state saved in onSaveInstanceState.
        //   currentSearchQuery = savedInstanceState.getString("user_query");
        //   viewPager.setCurrentItem(savedInstanceState.getInt("current_tab_index"));
        // This is an alternative to restoring state in onCreate(Bundle), often used for clarity or if logic depends on onStart having run.
    }
}
