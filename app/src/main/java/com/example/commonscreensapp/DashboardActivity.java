package com.example.commonscreensapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        tvWelcome.setText(getString(R.string.welcome_user, name));

        // Profile card opens the Profile screen
        findViewById(R.id.cardProfile).setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("email", email);
            startActivity(intent);
        });

        // Other cards just show a message
        showComingSoon(R.id.cardCourses, R.string.module_courses);
        showComingSoon(R.id.cardMessages, R.string.module_messages);
        showComingSoon(R.id.cardSettings, R.string.module_settings);
        showComingSoon(R.id.cardNotifications, R.string.module_notifications);
        showComingSoon(R.id.cardHelp, R.string.module_help);
    }

    private void showComingSoon(int cardId, int nameRes) {
        findViewById(cardId).setOnClickListener(v ->
                Toast.makeText(this,
                        getString(R.string.msg_coming_soon, getString(nameRes)),
                        Toast.LENGTH_SHORT).show());
    }
}