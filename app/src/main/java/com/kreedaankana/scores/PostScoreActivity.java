package com.kreedaankana.scores;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.kreedaankana.R;
import java.util.HashMap;
import java.util.Map;

public class PostScoreActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_score);

        EditText etTeam1 = findViewById(R.id.et_team1);
        EditText etTeam2 = findViewById(R.id.et_team2);
        EditText etScore1 = findViewById(R.id.et_score1);
        EditText etScore2 = findViewById(R.id.et_score2);
        EditText etDate = findViewById(R.id.et_date);
        Spinner spSport = findViewById(R.id.sp_sport);
        Button btnPost = findViewById(R.id.btn_post_score);

        String[] sports = {"Volleyball", "Cricket", "Kabaddi", "Football"};
        spSport.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, sports));

        btnPost.setOnClickListener(v -> {
            String team1 = etTeam1.getText().toString().trim();
            String team2 = etTeam2.getText().toString().trim();
            String score1 = etScore1.getText().toString().trim();
            String score2 = etScore2.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String sport = spSport.getSelectedItem().toString();

            String winner = Integer.parseInt(score1) >= Integer.parseInt(score2)
                    ? team1 : team2;

            Map<String, Object> result = new HashMap<>();
            result.put("team1", team1);
            result.put("team2", team2);
            result.put("score1", score1);
            result.put("score2", score2);
            result.put("winner", winner);
            result.put("sport", sport);
            result.put("date", date);
            result.put("timestamp", System.currentTimeMillis());
            result.put("postedBy", FirebaseAuth.getInstance().getCurrentUser().getUid());

            FirebaseFirestore.getInstance()
                    .collection("match_results")
                    .add(result)
                    .addOnSuccessListener(ref -> {
                        Toast.makeText(this, "Score posted!", Toast.LENGTH_SHORT).show();
                        finish();
                    });
        });
    }
}