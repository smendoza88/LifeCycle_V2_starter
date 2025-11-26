package com.daclink.lifecycle_v2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnLongClickListener;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.daclink.lifecycle_v2.databinding.ActivityChildBinding;

public class ChildActivity extends AppCompatActivity {

  public static final String SHOW_MESSAGE_ONE = "com.daclink.lifecycle_v2.messageOneValue";
  private static final String TAG = "LifeCycleDemo_ChildActivity";
  ActivityChildBinding binding;
  boolean messageOne = false;
  Button childActivity_btn;
  TextView textView;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityChildBinding.inflate(getLayoutInflater());
    View view = binding.getRoot();
    setContentView(view);

    Log.d(TAG, "onCreate(Bundle) savedInstanceState");

    // get the bool being passed from the MainActivity
    messageOne = getIntent().getBooleanExtra(SHOW_MESSAGE_ONE, true);
    // Set the button and text view.
    childActivity_btn = binding.childActivityNextBtn;
    textView = binding.childActivityTextView;

    // get the message again
    getMessage();

    childActivity_btn.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        messageOne = !messageOne;
        getMessage();
      }
    });
    childActivity_btn.setOnLongClickListener(new OnLongClickListener() {
      @Override
      public boolean onLongClick(View v) {
        // call the MainActivity with the intent factory
        Intent intent = MainActivity.MainActivityIntentFactory(getApplicationContext(), messageOne);
        startActivity(intent);
        return false;
      }
    });
  }

  private void getMessage() {
    if (messageOne) {
      textView.setText(R.string.message2);
    } else {
      textView.setText(R.string.message1);
    }
  }

  public static Intent intentFactory(Context context, boolean extraValue) {
    Intent intent = new Intent(context, ChildActivity.class);
    intent.putExtra(SHOW_MESSAGE_ONE, extraValue);
    return intent;
  }
}