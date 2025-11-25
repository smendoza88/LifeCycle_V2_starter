package com.daclink.lifecycle_v2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.daclink.lifecycle_v2.databinding.ActivityChildBinding;

public class ChildActivity extends AppCompatActivity {
  public static final String SHOW_MESSAGE_ONE = "com.daclink.lifecycle_v2.messageOneValue";
  ActivityChildBinding binding;
  boolean messageOne = false;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityChildBinding.inflate(getLayoutInflater());
    View view = binding.getRoot();
    setContentView(view);
    messageOne = getIntent().getBooleanExtra(SHOW_MESSAGE_ONE, true);

    binding.childActivityTextView.setText("Value passed in was: " + messageOne );
  }

  public static Intent intentFactory(Context context, boolean extraValue){
    Intent intent = new Intent(context, ChildActivity.class);
    intent.putExtra(SHOW_MESSAGE_ONE, extraValue);
    return intent;
  }
}