package com.example.e_learningapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.e_learningapp.R;
import com.example.e_learningapp.models.AssignmentModel;
import java.util.List;

public class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.ViewHolder> {

    private List<AssignmentModel> assignmentList;

    public AssignmentAdapter(List<AssignmentModel> assignmentList) {
        this.assignmentList = assignmentList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_assignment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AssignmentModel model = assignmentList.get(position);
        holder.tvAssignmentTitle.setText(model.getTitle());
        holder.tvAssignmentDeadline.setText("Deadline: " + model.getDeadline());
        holder.tvAssignmentStatus.setText("Status: " + model.getStatus());
    }

    @Override
    public int getItemCount() {
        return assignmentList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAssignmentTitle, tvAssignmentDeadline, tvAssignmentStatus;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAssignmentTitle = itemView.findViewById(R.id.tvAssignmentTitle);
            tvAssignmentDeadline = itemView.findViewById(R.id.tvAssignmentDeadline);
            tvAssignmentStatus = itemView.findViewById(R.id.tvAssignmentStatus);
        }
    }
}
