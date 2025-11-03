package com.example.loggin_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.loggin_system.Utils.EmailUtils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;

public class SignInActivity extends AppCompatActivity {

    Button sign_in_btn;
    EditText email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);

        sign_in_btn = findViewById(R.id.entrar);

        sign_in_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                authenticateUser();
            }
        });

    }

    public void authenticateUser() {

        if (!validateEmail() || !validatePasswordAndConfirm()) {
            return;
        }

        RequestQueue queue = Volley.newRequestQueue(SignInActivity.this);

        String url = "http://192.168.100.12:9080/api/v1/user/login";

        HashMap<String, String> params = new HashMap<String, String>();

        params.put("email", email.getText().toString());
        params.put("password", password.getText().toString());

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, new JSONObject(params), new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {

                try {

                    String first_name = (String) response.get("first_name");
                    String last_name = (String) response.get("last_name");
                    String email = (String) response.get("email");

                    Intent goToProfile = new Intent(SignInActivity.this, ProfileActivity.class);

                    goToProfile.putExtra("first_name", first_name);
                    goToProfile.putExtra("last_name", last_name);
                    goToProfile.putExtra("email", email);

                    startActivity(goToProfile);
                    finish();

                } catch (JSONException e) {

                    e.printStackTrace();
                    System.out.println(e.getMessage());

                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                error.printStackTrace();
                System.out.println(error.getMessage());

                Toast.makeText(SignInActivity.this, "Falha ao entrar", Toast.LENGTH_LONG).show();

            }
        });

        queue.add(jsonObjectRequest);

    }

    public void goToHome(View view) {

        Intent intent = new Intent(SignInActivity.this, MainActivity.class);
        startActivity(intent);
        finish();

    }

    public void goToSignUpFromSignIn(View view) {

        Intent intent = new Intent(SignInActivity.this, SignUpActivity.class);
        startActivity(intent);
        finish();

    }

    public boolean validateEmail() {

        String emailString = email.getText().toString();

        if (emailString.isEmpty()) {

            email.setError("O E-mail não pode ser vazio!");
            return false;

        } else if (!EmailUtils.regexEmailValidationPattern(emailString)) {

            email.setError("Por favor entre com um E-mail válido!");
            return false;

        } else {

            email.setError(null);
            return true;

        }

    }

    public boolean validatePasswordAndConfirm() {

        String passwordString = password.getText().toString();

        if (passwordString.isEmpty()) {

            password.setError("A senha não pode ser vazia!");
            return false;

        } else {

            password.setError(null);
            return true;

        }

    }

}