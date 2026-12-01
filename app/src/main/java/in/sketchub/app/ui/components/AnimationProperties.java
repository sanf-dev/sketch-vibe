package in.sketchub.app.ui.components;

import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.Property;
import android.view.animation.OvershootInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class AnimationProperties {
    public static final Property<ColorDrawable, Integer> COLOR_DRAWABLE_ALPHA;
    public static final Property<Paint, Integer> PAINT_ALPHA;
    public static final Property<ShapeDrawable, Integer> SHAPE_DRAWABLE_ALPHA;
    public static OvershootInterpolator overshootInterpolator = new OvershootInterpolator(1.9f);

    static {
        String str = "alpha";
        PAINT_ALPHA = new IntProperty<Paint>(str) { // from class: in.sketchub.app.ui.components.AnimationProperties.1
            @Override // in.sketchub.app.ui.components.AnimationProperties.IntProperty
            public void setValue(Paint paint, int i) {
                paint.setAlpha(i);
            }

            @Override // android.util.Property
            public Integer get(Paint paint) {
                return Integer.valueOf(paint.getAlpha());
            }
        };
        COLOR_DRAWABLE_ALPHA = new IntProperty<ColorDrawable>(str) { // from class: in.sketchub.app.ui.components.AnimationProperties.2
            @Override // in.sketchub.app.ui.components.AnimationProperties.IntProperty
            public void setValue(ColorDrawable colorDrawable, int i) {
                colorDrawable.setAlpha(i);
            }

            @Override // android.util.Property
            public Integer get(ColorDrawable colorDrawable) {
                return Integer.valueOf(colorDrawable.getAlpha());
            }
        };
        SHAPE_DRAWABLE_ALPHA = new IntProperty<ShapeDrawable>(str) { // from class: in.sketchub.app.ui.components.AnimationProperties.3
            @Override // in.sketchub.app.ui.components.AnimationProperties.IntProperty
            public void setValue(ShapeDrawable shapeDrawable, int i) {
                shapeDrawable.getPaint().setAlpha(i);
            }

            @Override // android.util.Property
            public Integer get(ShapeDrawable shapeDrawable) {
                return Integer.valueOf(shapeDrawable.getPaint().getAlpha());
            }
        };
    }

    public static abstract class FloatProperty<T> extends Property<T, Float> {
        public abstract void setValue(T t, float f);

        public FloatProperty(String str) {
            super(Float.class, str);
        }

        @Override // android.util.Property
        public final void set(T t, Float f) {
            setValue(t, f.floatValue());
        }
    }

    public static abstract class IntProperty<T> extends Property<T, Integer> {
        public abstract void setValue(T t, int i);

        public IntProperty(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public final void set(T t, Integer num) {
            setValue(t, num.intValue());
        }
    }
}
