package com.kreedaankana.challenge;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.*;
import com.kreedaankana.R;
import com.kreedaankana.models.Challenge;
import java.util.*;

public class ChallengeBoardFragment extends Fragment {

    RecyclerView recyclerView;
    ChallengeAdapter adapter;
    List<Challenge> challengeList = new ArrayList<>();
    FirebaseFirestore db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenge_board, container, false);

        db = FirebaseFirestore.getInstance();
        recyclerView = view.findViewById(R.id.rv_challenges);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ChallengeAdapter(challengeList, getContext());
        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = view.findViewById(R.id.fab_post_challenge);
        fab.setOnClickListener(v ->
                startActivity(new Intent(getContext(), PostChallengeActivity.class))
        );

        loadChallenges();
        return view;
    }

    private void loadChallenges() {
        db.collection("challenges")
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .addSnapshotListener((snapshots, error) -> {
                    if (error != null) return;
                    challengeList.clear();
                    for (DocumentSnapshot doc : snapshots.getDocuments()) {
                        Challenge c = doc.toObject(Challenge.class);
                        if (c != null) {
                            c.setId(doc.getId());
                            challengeList.add(c);
                        }
                    }
                    adapter.notifyDataSetChanged();
                });
    }
}