package com.example.loggin_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ProfileActivity extends AppCompatActivity {

    TextView first_name, last_name, email;
    Button sign_out_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        first_name = findViewById(R.id.first_name);
        last_name = findViewById(R.id.last_name);
        email = findViewById(R.id.email);

        String firstNameString = getIntent().getStringExtra("first_name");
        String lastNameString = getIntent().getStringExtra("last_name");
        String emailString = getIntent().getStringExtra("email");

        //COLOCAR OS VALORES NOS TEXT FIELDS
        first_name.setText(firstNameString);
        last_name.setText(lastNameString);
        email.setText(emailString);

        sign_out_btn = findViewById(R.id.sign_out_btn);

        sign_out_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signUserOut();
            }
        });

    }

    public void signUserOut() {

        first_name.setText(null);
        last_name.setText(null);
        email.setText(null);

        Intent goToHome = new Intent(ProfileActivity.this, MainActivity.class);
        startActivity(goToHome);
        finish();

    }

}