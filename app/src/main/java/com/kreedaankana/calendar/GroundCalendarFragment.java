package com.kreedaankana.calendar;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import com.google.firebase.firestore.*;
import com.kreedaankana.R;
import com.kreedaankana.models.Booking;
import java.util.*;

public class GroundCalendarFragment extends Fragment {

    FirebaseFirestore db;
    GridLayout calendarGrid;
    LinearLayout slotsContainer;
    String selectedDate = "";

    String[] timeSlots = {
            "6 AM - 8 AM", "8 AM - 10 AM", "10 AM - 12 PM",
            "12 PM - 2 PM", "2 PM - 4 PM", "4 PM - 6 PM", "6 PM - 8 PM"
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ground_calendar, container, false);

        db = FirebaseFirestore.getInstance();
        calendarGrid = view.findViewById(R.id.calendar_grid);
        slotsContainer = view.findViewById(R.id.slots_container);

        buildCalendar();
        return view;
    }

    private void buildCalendar() {
        Calendar cal = Calendar.getInstance();
        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        for (int day = 1; day <= daysInMonth; day++) {
            Button dayBtn = new Button(getContext());
            dayBtn.setText(String.valueOf(day));
            dayBtn.setBackgroundColor(getResources().getColor(R.color.primary_light));

            cal.set(Calendar.DAY_OF_MONTH, day);
            String dateStr = cal.get(Calendar.YEAR) + "-" +
                    (cal.get(Calendar.MONTH) + 1) + "-" + day;

            dayBtn.setOnClickListener(v -> {
                selectedDate = dateStr;
                loadSlotsForDate(dateStr);
            });

            calendarGrid.addView(dayBtn);
        }
    }

    private void loadSlotsForDate(String date) {
        slotsContainer.removeAllViews();

        db.collection("bookings")
                .whereEqualTo("date", date)
                .get()
                .addOnSuccessListener(querySnapshots -> {
                    Set<String> bookedSlots = new HashSet<>();
                    for (DocumentSnapshot doc : querySnapshots.getDocuments()) {
                        Booking b = doc.toObject(Booking.class);
                        if (b != null) bookedSlots.add(b.getTimeSlot());
                    }

                    for (String slot : timeSlots) {
                        Button slotBtn = new Button(getContext());
                        slotBtn.setText(slot);

                        if (bookedSlots.contains(slot)) {
                            slotBtn.setBackgroundColor(getResources().getColor(R.color.booked));
                            slotBtn.setText(slot + " (Booked)");
                            slotBtn.setEnabled(false);
                        } else {
                            slotBtn.setBackgroundColor(getResources().getColor(R.color.available));
                            slotBtn.setOnClickListener(v -> {
                                Intent intent = new Intent(getContext(), BookSlotActivity.class);
                                intent.putExtra("date", date);
                                intent.putExtra("slot", slot);
                                startActivity(intent);
                            });
                        }
                        slotsContainer.addView(slotBtn);
                    }
                });
    }
}