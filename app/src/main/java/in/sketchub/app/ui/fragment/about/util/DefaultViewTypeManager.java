package in.sketchub.app.ui.fragment.about.util;

import android.content.Context;
import android.view.View;
import in.sketchub.app.R;
import in.sketchub.app.ui.fragment.about.holders.MaterialAboutItemViewHolder;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutActionItem;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutItem;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutTitleItem;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultViewTypeManager extends ViewTypeManager {

    public static final class ItemLayout {
        public static final int ACTION_LAYOUT = 2131492939;
        public static final int TITLE_LAYOUT = 2131492942;
    }

    public static final class ItemType {
        public static final int ACTION_ITEM = 0;
        public static final int TITLE_ITEM = 1;
    }

    @Override // in.sketchub.app.ui.fragment.about.util.ViewTypeManager
    public int getLayout(int i) {
        if (i == 0) {
            return R.layout.mal_material_about_action_item;
        }
        if (i != 1) {
            return -1;
        }
        return R.layout.mal_material_about_title_item;
    }

    @Override // in.sketchub.app.ui.fragment.about.util.ViewTypeManager
    public MaterialAboutItemViewHolder getViewHolder(int i, View view) {
        if (i == 0) {
            return MaterialAboutActionItem.getViewHolder(view);
        }
        if (i != 1) {
            return null;
        }
        return MaterialAboutTitleItem.getViewHolder(view);
    }

    @Override // in.sketchub.app.ui.fragment.about.util.ViewTypeManager
    public void setupItem(int i, MaterialAboutItemViewHolder materialAboutItemViewHolder, MaterialAboutItem materialAboutItem, Context context) {
        if (i == 0) {
            MaterialAboutActionItem.setupItem((MaterialAboutActionItem.MaterialAboutActionItemViewHolder) materialAboutItemViewHolder, (MaterialAboutActionItem) materialAboutItem, context);
        } else {
            if (i != 1) {
                return;
            }
            MaterialAboutTitleItem.setupItem((MaterialAboutTitleItem.MaterialAboutTitleItemViewHolder) materialAboutItemViewHolder, (MaterialAboutTitleItem) materialAboutItem, context);
        }
    }
}
