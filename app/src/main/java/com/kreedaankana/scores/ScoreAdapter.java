package com.kreedaankana.scores;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kreedaankana.R;
import com.kreedaankana.models.MatchResult;

import java.util.List;

public class ScoreAdapter extends RecyclerView.Adapter<ScoreAdapter.ViewHolder> {

    List<MatchResult> list;
    Context context;

    public ScoreAdapter(List<MatchResult> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_score, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MatchResult result = list.get(position);

        holder.tvTeams.setText(
                result.getTeam1() + " vs " + result.getTeam2());

        holder.tvScore.setText(
                result.getScore1() + " - " + result.getScore2());

        holder.tvSport.setText(result.getSport());
        holder.tvDate.setText(result.getDate());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTeams, tvScore, tvSport, tvDate;

        ViewHolder(View itemView) {
            super(itemView);

            tvTeams = itemView.findViewById(R.id.tv_teams);
            tvScore = itemView.findViewById(R.id.tv_score);
            tvSport = itemView.findViewById(R.id.tv_sport);
            tvDate = itemView.findViewById(R.id.tv_date);
        }
    }
}