package com.example.loggin_system;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.loggin_system.Utils.EmailUtils;

import java.util.HashMap;
import java.util.Map;

public class SignUpActivity extends AppCompatActivity {

    EditText first_name, last_name, email, password, confirm;
    Button sign_up_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        first_name = findViewById(R.id.first_name);
        last_name = findViewById(R.id.last_name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        confirm = findViewById(R.id.confirm);

        sign_up_btn = findViewById(R.id.cadastrar);

        sign_up_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                processFormFields();
            }
        });

    }

    public void goToHome(View view) {

        Intent intent = new Intent(SignUpActivity.this, MainActivity.class);
        startActivity(intent);
        finish();

    }

    public void goToSignInFromSignUp(View view) {

        Intent intent = new Intent(SignUpActivity.this, SignInActivity.class);
        startActivity(intent);
        finish();

    }

    public boolean validateFirstName() {

        String firstname = first_name.getText().toString();

        if (firstname.isEmpty()) {

            first_name.setError("O Primeiro Nome não pode ser vazio!");
            return false;

        } else {

            first_name.setError(null);
            return true;

        }

    }

    public boolean validateLastName() {

        String lastName = last_name.getText().toString();

        if (lastName.isEmpty()) {

            last_name.setError("O Sobrenome não pode ser vazio!");
            return false;

        } else {

            last_name.setError(null);
            return true;

        }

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
        String confirmString = confirm.getText().toString();

        if (passwordString.isEmpty()) {

            password.setError("A senha não pode ser vazia!");
            return false;

        } else if (confirmString.isEmpty()) {

            confirm.setError("A confirmação da senha não pode ser vazia!");
            return false;

        } else if (!passwordString.equals(confirmString)) {

            password.setError("As senhas não podem ser diferentes!");
            return false;

        } else {

            password.setError(null);
            return true;

        }

    }

    public void processFormFields() {

        if (!validateFirstName() || !validateLastName() || !validateEmail() || !validatePasswordAndConfirm()) {
            return;
        }

        RequestQueue queue = Volley.newRequestQueue(SignUpActivity.this);

        String url = "http://192.168.100.12:9080/api/v1/user/register";

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                if (response.equalsIgnoreCase("Sucesso")) {

                    first_name.setText(null);
                    last_name.setText(null);
                    email.setText(null);
                    password.setText(null);
                    confirm.setText(null);

                    Toast.makeText(SignUpActivity.this, "Usuário cadastrado com sucesso", Toast.LENGTH_LONG).show();

                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                error.printStackTrace();
                System.out.println(error.getMessage());

                Toast.makeText(SignUpActivity.this, "Erro ao cadastrar usuário", Toast.LENGTH_LONG).show();

            }
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {

                Map<String, String> params = new HashMap<>();

                params.put("first_name", first_name.getText().toString());
                params.put("last_name", last_name.getText().toString());
                params.put("email", email.getText().toString());
                params.put("password", password.getText().toString());

                return params;

            }
        };

        queue.add(stringRequest);

    }

}