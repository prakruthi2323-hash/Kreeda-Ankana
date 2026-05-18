package com.kreedaankana.challenge;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.kreedaankana.R;
import com.kreedaankana.models.Challenge;
import java.util.HashMap;
import java.util.Map;

public class PostChallengeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_challenge);

        EditText etTeamName = findViewById(R.id.et_team_name);
        EditText etVillage = findViewById(R.id.et_village);
        EditText etMessage = findViewById(R.id.et_message);
        EditText etDate = findViewById(R.id.et_preferred_date);
        EditText etTime = findViewById(R.id.et_preferred_time);
        Spinner spSport = findViewById(R.id.sp_sport);
        Button btnPost = findViewById(R.id.btn_post);

        String[] sports = {"Volleyball", "Cricket", "Kabaddi", "Football"};
        spSport.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, sports));

        btnPost.setOnClickListener(v -> {
            Map<String, Object> challenge = new HashMap<>();
            challenge.put("fromTeam", etTeamName.getText().toString().trim());
            challenge.put("fromVillage", etVillage.getText().toString().trim());
            challenge.put("message", etMessage.getText().toString().trim());
            challenge.put("preferredDate", etDate.getText().toString().trim());
            challenge.put("preferredTime", etTime.getText().toString().trim());
            challenge.put("sport", spSport.getSelectedItem().toString());
            challenge.put("status", "open");
            challenge.put("timestamp", System.currentTimeMillis());
            if (FirebaseAuth.getInstance().getCurrentUser() == null) {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
                return;
            }

            challenge.put("userId",
                    FirebaseAuth.getInstance().getCurrentUser().getUid());

            FirebaseFirestore.getInstance()
                    .collection("challenges")
                    .add(challenge)
                    .addOnSuccessListener(ref -> {
                        Toast.makeText(this,
                                "Challenge posted!",
                                Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this,
                                e.getMessage(),
                                Toast.LENGTH_LONG).show();git --version
                    });
        });
    }
}