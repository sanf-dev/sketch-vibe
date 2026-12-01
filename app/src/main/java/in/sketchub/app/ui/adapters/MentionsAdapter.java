package in.sketchub.app.ui.adapters;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.transition.DrawableCrossFadeFactory;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import in.sketchub.app.R;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.ui.components.RecyclerListView;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MentionsAdapter extends RecyclerListView.SelectionAdapter {
    private final List<HashMap<String, String>> mData;

    @Override // in.sketchub.app.ui.components.RecyclerListView.SelectionAdapter
    public boolean isEnabled(RecyclerView.ViewHolder viewHolder) {
        return true;
    }

    public MentionsAdapter(List<HashMap<String, String>> list) {
        this.mData = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        MentionsCell mentionsCell = new MentionsCell(viewGroup.getContext());
        mentionsCell.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        return new RecyclerListView.Holder(mentionsCell);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        ((MentionsCell) viewHolder.itemView).setData(this.mData.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<HashMap<String, String>> list = this.mData;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<HashMap<String, String>> getList() {
        return this.mData;
    }

    public void clear() {
        this.mData.clear();
        notifyDataSetChanged();
    }

    public void submitList(List<HashMap<String, String>> list) {
        this.mData.clear();
        this.mData.addAll(list);
        notifyDataSetChanged();
    }

    private static class MentionsCell extends FrameLayout {
        private final TextView mention_textview;
        private final ImageView profile;

        public MentionsCell(Context context) {
            super(context);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.mentions_item, this);
            this.mention_textview = (TextView) viewInflate.findViewById(R.id.textview_name);
            this.profile = (ImageView) viewInflate.findViewById(R.id.img_profile);
        }

        public void setData(HashMap<String, String> map) {
            this.mention_textview.setText(map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
            Glide.with(this).load(map.get("profile_url")).transition(DrawableTransitionOptions.withCrossFade(new DrawableCrossFadeFactory.Builder().setCrossFadeEnabled(true).build())).placeholder(new ColorDrawable(Theme.getColor(Theme.key_windowBackgroundWhitePlacholder))).into(this.profile);
        }
    }
}
