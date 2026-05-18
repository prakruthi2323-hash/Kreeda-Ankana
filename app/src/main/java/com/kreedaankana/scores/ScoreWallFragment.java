package com.kreedaankana.scores;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.*;
import com.kreedaankana.R;
import com.kreedaankana.models.MatchResult;
import java.util.*;

public class ScoreWallFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_score_wall, container, false);

        RecyclerView rv = view.findViewById(R.id.rv_scores);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        List<MatchResult> results = new ArrayList<>();
        ScoreAdapter adapter = new ScoreAdapter(results, getContext());
        rv.setAdapter(adapter);

        FloatingActionButton fab = view.findViewById(R.id.fab_post_score);
        fab.setOnClickListener(v ->
                startActivity(new Intent(getContext(), PostScoreActivity.class))
        );

        FirebaseFirestore.getInstance()
                .collection("match_results")
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .addSnapshotListener((snapshots, e) -> {
                    if (e != null || snapshots == null) return;
                    results.clear();
                    for (DocumentSnapshot doc : snapshots.getDocuments()) {
                        MatchResult r = doc.toObject(MatchResult.class);
                        if (r != null) {
                            r.setId(doc.getId());
                            results.add(r);
                        }
                    }
                    adapter.notifyDataSetChanged();
                });

        return view;
    }
}