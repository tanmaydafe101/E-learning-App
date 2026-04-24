package com.example.e_learningapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.e_learningapp.R;
import com.example.e_learningapp.models.TestModel;
import java.util.List;

public class TestAdapter extends RecyclerView.Adapter<TestAdapter.ViewHolder> {

    private List<TestModel> testList;

    public TestAdapter(List<TestModel> testList) {
        this.testList = testList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_test, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TestModel model = testList.get(position);
        holder.tvTestTitle.setText(model.getTitle());
        holder.tvTestMarks.setText("Total Marks: " + model.getTotalMarks());
        holder.tvTestDuration.setText("Duration: " + model.getDuration());
    }

    @Override
    public int getItemCount() {
        return testList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTestTitle, tvTestMarks, tvTestDuration;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTestTitle = itemView.findViewById(R.id.tvTestTitle);
            tvTestMarks = itemView.findViewById(R.id.tvTestMarks);
            tvTestDuration = itemView.findViewById(R.id.tvTestDuration);
        }
    }
}
