package com.example.contact_dialog_app;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity
        implements AddContactDialog.OnContactAddedListener {

    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAdd = findViewById(R.id.btnAdd);
        txtResult = findViewById(R.id.txtResult);

        btnAdd.setOnClickListener(v -> {
            AddContactDialog dialog =
                    new AddContactDialog(this, this);
            dialog.show();
        });
    }

    @Override
    public void onContactAdded(String name, String phone) {
        txtResult.setText(
                "Name: " + name + "\nPhone: " + phone
        );
        Toast.makeText(this,
                "Contact Added Successfully!",
                Toast.LENGTH_SHORT).show();
    }
}