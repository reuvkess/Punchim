package com.example.punchim;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        View btn_signout = findViewById(R.id.btn_signout);
        btn_signout.setOnClickListener(this);
        Button btn_lib = findViewById(R.id.btn_lib);
        btn_lib.setOnClickListener(this);
        Button btn_records = findViewById(R.id.btn_records);
        btn_records.setOnClickListener(this);
        Button btn_nfc = findViewById(R.id.btn_nfc_receive);
        btn_nfc.setOnClickListener(this);
        Button btn_online = findViewById(R.id.btn_online);
        btn_online.setOnClickListener(this);
        Button btn_offline = findViewById(R.id.btn_offline);
        btn_offline.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId()==R.id.btn_signout) {
            Intent intent = new Intent(this, Login.class);
            startActivity(intent);
        }
        if (view.getId()==R.id.btn_lib) {
            Intent intent = new Intent(this, Library.class);
            startActivity(intent);
        }
        if (view.getId()==R.id.btn_records) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            LayoutInflater inflater = getLayoutInflater();
            View signupDialogView = inflater.inflate(R.layout.dialog_records, null);
            builder.setView(signupDialogView);
            final AlertDialog signupDialog = builder.create();
            signupDialog.show();
        }
        if (view.getId()==R.id.btn_nfc_receive) {
            Intent intent = new Intent(this, ReceiveNFC.class);
            startActivity(intent);
        }
        if (view.getId()==R.id.btn_online) {
            Intent intent = new Intent(this, OnlineLobby.class);
            startActivity(intent);
        }
        if (view.getId()==R.id.btn_offline) {
            Intent intent = new Intent(this, OfflineGame.class);
            startActivity(intent);
        }
    }

}