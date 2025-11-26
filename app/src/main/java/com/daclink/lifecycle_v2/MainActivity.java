package com.daclink.lifecycle_v2;


import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnLongClickListener;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.daclink.lifecycle_v2.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

  private static final String TAG = "LifeCycleDemo";
  // A label for our button state.
  private static final String BUTTON_STATE = "ButtonState";
  ActivityMainBinding binding;
  Button button;
  TextView mTextView;
  boolean messageOne = true;


  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    Log.d(TAG, "onCreate(Bundle) called");
    binding = ActivityMainBinding.inflate(getLayoutInflater());

    setContentView(binding.getRoot());

    messageOne = getIntent().getBooleanExtra(BUTTON_STATE, true);
    // we are supplying a default value of true in the getBoolean()
    // This should only be null during the app start up.
    if (savedInstanceState != null) {
      Log.d(TAG, "onCreate(Bundle) savedInstanceState != null");
      messageOne = savedInstanceState.getBoolean(BUTTON_STATE, true);
    }

    button = binding.button;
    mTextView = binding.textView;
    // get the message again
    getMessage();
    button.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        messageOne = !messageOne;
        getMessage();
      }
    });

    button.setOnLongClickListener(new OnLongClickListener() {
      @Override
      public boolean onLongClick(View v) {
        Intent intent = ChildActivity.intentFactory(getApplicationContext(), messageOne);
        startActivity(intent);
        return false;
      }
    });

  }

  public static Intent MainActivityIntentFactory(Context context, boolean extraValue) {
    Intent intent = new Intent(context, MainActivity.class);
    intent.putExtra(BUTTON_STATE, extraValue);
    return intent;
  }

  private void getMessage() {
    if (messageOne) {
      mTextView.setText(R.string.message2);
    } else {
      mTextView.setText(R.string.message1);
    }
  }

  @Override
  public void onStart() {
    super.onStart();
    Log.d(TAG, "onStart() called");
  }

  @Override
  public void onResume() {
    super.onResume();
    Log.d(TAG, "onResume() called");
  }

  @Override
  public void onPause() {
    super.onPause();
    Log.d(TAG, "onPause() called");
  }

  // Override onSaveInstanceState here.
  @Override
  protected void onSaveInstanceState(@NonNull Bundle outState) {
    super.onSaveInstanceState(outState);
    Log.i(TAG, "OnSaveInstanceState: storing button");
    // settings the BUTTON_STATE to messageOne.
    // When the state is change we saving the messageOne and storing the value in BUTTON_STATE
    outState.putBoolean(BUTTON_STATE, messageOne);
  }

  @Override
  public void onStop() {
    super.onStop();
    Log.d(TAG, "onStop() called");
  }

  @Override
  public void onDestroy() {
    super.onDestroy();
    Log.d(TAG, "onDestroy() called");
  }
}