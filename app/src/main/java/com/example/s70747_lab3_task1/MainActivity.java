package com.example.s70747_lab3_task1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtName;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI elements to Java objects
        edtName = findViewById(R.id.edtName);
        txtResult = findViewById(R.id.txtResult);
    }

    // Method linked to the XML button (Say Hello)
    public void sayHello(View view) {
        // Get the text from EditText and remove leading/trailing spaces
        String name = edtName.getText().toString().trim();

        if (name.isEmpty()) {
            // Show a Toast if the name is empty
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
        } else {
            // Display the greeting message in the TextView
            txtResult.setText("Hello, " + name + "!");
        }
    }

    // NEW: Method linked to the XML button (Clear) - Implementing Step 6
    public void clearText(View view) {
        // i. Clear edtName
        edtName.setText("");

        // ii. Clear txtResult
        txtResult.setText("");

        // iii. Called Toast with message "Cleared" in 2 seconds (Toast.LENGTH_LONG is typically around 3.5 seconds, but standard Android practice uses LENGTH_SHORT or LENGTH_LONG)
        // We will use Toast.LENGTH_LONG as the closest standard duration to "2 seconds".
        Toast.makeText(this, "Cleared", Toast.LENGTH_LONG).show();
    }
}