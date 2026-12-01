package in.sketchub.app.ui.adapters;

import androidx.recyclerview.widget.DiffUtil;
import androidx.annotation.Nullable;
import in.sketchub.app.ui.models.Project;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DiffUtilCallback extends DiffUtil.Callback {
    List<Project> newProject;
    List<Project> oldProject;

    public DiffUtilCallback(List<Project> list, List<Project> list2) {
        this.newProject = list;
        this.oldProject = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.oldProject.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.newProject.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int i, int i2) {
        return this.oldProject.get(i).getId() == this.newProject.get(i2).getId();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int i, int i2) {
        return this.oldProject.get(i).getTitle().equals(this.newProject.get(i2).getTitle());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    @Nullable
    public Object getChangePayload(int i, int i2) {
        return super.getChangePayload(i, i2);
    }
}
