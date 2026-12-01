package in.sketchub.app.ui.fragment.about.items;

import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MaterialAboutItem {
    public String id;

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract MaterialAboutItem mo161clone();

    public abstract String getDetailString();

    public abstract int getType();

    public MaterialAboutItem() {
        this.id = "NO-UUID";
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
        return this.id;
    }
}
