package in.sketchub.app.ui.fragment.about.model;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialAboutList {
    private ArrayList<MaterialAboutCard> cards;

    private MaterialAboutList(Builder builder) {
        this.cards = new ArrayList<>();
        this.cards = builder.cards;
    }

    public MaterialAboutList(MaterialAboutCard... materialAboutCardArr) {
        ArrayList<MaterialAboutCard> arrayList = new ArrayList<>();
        this.cards = arrayList;
        Collections.addAll(arrayList, materialAboutCardArr);
    }

    public MaterialAboutList addCard(MaterialAboutCard materialAboutCard) {
        this.cards.add(materialAboutCard);
        return this;
    }

    public MaterialAboutList clearCards(MaterialAboutCard materialAboutCard) {
        this.cards.clear();
        return this;
    }

    public ArrayList<MaterialAboutCard> getCards() {
        return this.cards;
    }

    public static class Builder {
        private final ArrayList<MaterialAboutCard> cards = new ArrayList<>();

        public Builder addCard(MaterialAboutCard materialAboutCard) {
            this.cards.add(materialAboutCard);
            return this;
        }

        public MaterialAboutList build() {
            return new MaterialAboutList(this);
        }
    }
}
