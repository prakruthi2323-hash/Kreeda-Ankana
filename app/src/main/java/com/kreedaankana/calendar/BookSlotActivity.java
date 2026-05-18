package com.kreedaankana.calendar;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.kreedaankana.R;
import com.kreedaankana.models.Booking;

public class BookSlotActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_slot);

        String date = getIntent().getStringExtra("date");
        String slot = getIntent().getStringExtra("slot");

        TextView tvDate = findViewById(R.id.tv_date);
        TextView tvSlot = findViewById(R.id.tv_slot);
        EditText etTeamName = findViewById(R.id.et_team_name);
        EditText etVillage = findViewById(R.id.et_village);
        Spinner spSport = findViewById(R.id.sp_sport);
        Button btnConfirm = findViewById(R.id.btn_confirm);

        tvDate.setText("Date: " + date);
        tvSlot.setText("Slot: " + slot);

        String[] sports = {"Volleyball", "Cricket", "Kabaddi", "Football"};
        spSport.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, sports));

        btnConfirm.setOnClickListener(v -> {
            String teamName = etTeamName.getText().toString().trim();
            String village = etVillage.getText().toString().trim();
            String sport = spSport.getSelectedItem().toString();
            FirebaseAuth auth = FirebaseAuth.getInstance();

            if (auth.getCurrentUser() == null) {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
                return;
            }

            String userId = auth.getCurrentUser().getUid();

            if (teamName.isEmpty() || village.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Booking booking = new Booking(teamName, village, sport, date, slot, userId);

            FirebaseFirestore.getInstance()
                    .collection("bookings")
                    .add(booking)
                    .addOnSuccessListener(ref -> {
                        Toast.makeText(this, "Slot booked successfully!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                    );
        });
    }
}