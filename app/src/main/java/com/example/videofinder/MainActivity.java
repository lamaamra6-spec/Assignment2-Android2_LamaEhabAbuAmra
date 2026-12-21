package com.example.videofinder;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import com.example.videofinder.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;
import android.widget.ArrayAdapter;
public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        mainBinding.searchButton.setEnabled(false);
        textWatcher(mainBinding.editText, mainBinding.searchButton);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.sort_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mainBinding.sortSpinner.setAdapter(adapter);

        mainBinding.searchButton.setOnClickListener(view -> {
            if (isNetworkConnected()) {
                String order = mainBinding.sortSpinner.getSelectedItem().toString();
                new FetchVideo().execute(mainBinding.editText.getText().toString(), order);

            } else {
                Snackbar.make(view, "Check Network Connection!",
                        Snackbar.LENGTH_SHORT).show();
            }
        });
    }

    public boolean isNetworkConnected() {
        ConnectivityManager connMgr = (ConnectivityManager)
                getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = null;
        if (connMgr != null) {
            networkInfo = connMgr.getActiveNetworkInfo();
        }
        return networkInfo != null && networkInfo.isConnected();
    }

   public static void textWatcher(EditText editText, Button button) {
       editText.addTextChangedListener(new TextWatcher() {
           @Override
           public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
           }
//
           @Override
           public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
               button.setEnabled(charSequence.toString().trim().length() > 0);
           }
//
           @Override
           public void afterTextChanged(Editable editable) {
//
           }
       });
   }

}
