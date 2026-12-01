package in.sketchub.app.ui.fragment.about.util;

import android.content.Context;
import android.view.View;
import in.sketchub.app.ui.fragment.about.holders.MaterialAboutItemViewHolder;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutItem;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewTypeManager {

    public static final class ItemLayout {
        public static final int ACTION_LAYOUT = 2131492939;
        public static final int TITLE_LAYOUT = 2131492942;
    }

    public static final class ItemType {
        public static final int ACTION_ITEM = 0;
        public static final int TITLE_ITEM = 1;
    }

    public abstract int getLayout(int i);

    public abstract MaterialAboutItemViewHolder getViewHolder(int i, View view);

    public abstract void setupItem(int i, MaterialAboutItemViewHolder materialAboutItemViewHolder, MaterialAboutItem materialAboutItem, Context context);
}
