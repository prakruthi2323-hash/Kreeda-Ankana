package com.kreedaankana.challenge;

import android.app.AlertDialog;
import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.kreedaankana.R;
import com.kreedaankana.models.Challenge;
import java.util.List;

public class ChallengeAdapter extends RecyclerView.Adapter<ChallengeAdapter.ViewHolder> {

    List<Challenge> list;
    Context context;

    public ChallengeAdapter(List<Challenge> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_challenge, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Challenge c = list.get(position);
        holder.tvTeam.setText(c.getFromTeam() + " — " + c.getFromVillage());
        holder.tvSport.setText(c.getSport());
        holder.tvMessage.setText(c.getMessage());
        holder.tvDateTime.setText(c.getPreferredDate() + " at " + c.getPreferredTime());
        holder.tvStatus.setText(c.getStatus().toUpperCase());

        holder.btnReply.setOnClickListener(v -> showReplyDialog(c));
    }

    private void showReplyDialog(Challenge challenge) {
        EditText input = new EditText(context);
        input.setHint("Your reply...");

        new AlertDialog.Builder(context)
                .setTitle("Reply to " + challenge.getFromTeam())
                .setView(input)
                .setPositiveButton("Send", (dialog, which) -> {
                    String reply = input.getText().toString().trim();
                    if (!reply.isEmpty()) {
                        FirebaseFirestore.getInstance()
                                .collection("challenges")
                                .document(challenge.getId())
                                .update("replies", FieldValue.arrayUnion(reply));
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTeam, tvSport, tvMessage, tvDateTime, tvStatus;
        Button btnReply;

        ViewHolder(View itemView) {
            super(itemView);
            tvTeam = itemView.findViewById(R.id.tv_team);
            tvSport = itemView.findViewById(R.id.tv_sport);
            tvMessage = itemView.findViewById(R.id.tv_message);
            tvDateTime = itemView.findViewById(R.id.tv_datetime);
            tvStatus = itemView.findViewById(R.id.tv_status);
            btnReply = itemView.findViewById(R.id.btn_reply);
        }
    }
}