package com.lautaro.todoapp;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> tasks;

    public TaskAdapter(List<Task> tasks) {
        this.tasks = tasks;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);

        holder.checkTask.setOnCheckedChangeListener(null);
        holder.checkTask.setChecked(task.isCompleted());
        holder.tvTask.setText(task.getTitle());

        // Fondo según estado
        holder.container.setBackgroundResource(
                task.isCompleted()
                        ? R.drawable.bg_task_done
                        : R.drawable.bg_task_item
        );

        holder.checkTask.setOnCheckedChangeListener((buttonView, isChecked) -> {
            task.setCompleted(isChecked);

            // Actualizar SOLO la vista actual
            holder.container.setBackgroundResource(
                    isChecked
                            ? R.drawable.bg_task_done
                            : R.drawable.bg_task_item
            );
        });
    }



    @Override
    public int getItemCount() {
        return tasks.size();
    }

    // ⬇️ ACÁ VA (dentro del adapter)
    static class TaskViewHolder extends RecyclerView.ViewHolder {

        TextView tvTask;
        CheckBox checkTask;
        View container;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTask = itemView.findViewById(R.id.tvTask);
            checkTask = itemView.findViewById(R.id.checkTask);
            container = itemView.findViewById(R.id.taskContainer);
        }
    }
}
