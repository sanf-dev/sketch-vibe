package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;
import in.sketchub.app.ui.components.SpanTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewMoreBinding implements ViewBinding {

    @NonNull
    public final LinearLayout linearAbout;

    @NonNull
    public final LinearLayout linearMore;

    @NonNull
    public final LinearLayout linearSeparator;

    @NonNull
    public final LinearLayout linearSeparator1;

    @NonNull
    public final LinearLayout linearWhatsnew;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final FontTextView textviewAbout;

    @NonNull
    public final SpanTextView textviewAboutContent;

    @NonNull
    public final FontTextView textviewDownloads;

    @NonNull
    public final FontTextView textviewDownloadsCount;

    @NonNull
    public final FontTextView textviewMoreinfo;

    @NonNull
    public final FontTextView textviewReleased;

    @NonNull
    public final FontTextView textviewReleasedContent;

    @NonNull
    public final FontTextView textviewUpdated;

    @NonNull
    public final FontTextView textviewUpdatedOn;

    @NonNull
    public final FontTextView textviewUploaded;

    @NonNull
    public final FontTextView textviewUploadedContent;

    @NonNull
    public final FontTextView textviewWhatsnew;

    @NonNull
    public final FontTextView textviewWhatsnewContent;

    private ViewMoreBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull LinearLayout linearLayout6, @NonNull FontTextView fontTextView, @NonNull SpanTextView spanTextView, @NonNull FontTextView fontTextView2, @NonNull FontTextView fontTextView3, @NonNull FontTextView fontTextView4, @NonNull FontTextView fontTextView5, @NonNull FontTextView fontTextView6, @NonNull FontTextView fontTextView7, @NonNull FontTextView fontTextView8, @NonNull FontTextView fontTextView9, @NonNull FontTextView fontTextView10, @NonNull FontTextView fontTextView11, @NonNull FontTextView fontTextView12) {
        this.rootView = linearLayout;
        this.linearAbout = linearLayout2;
        this.linearMore = linearLayout3;
        this.linearSeparator = linearLayout4;
        this.linearSeparator1 = linearLayout5;
        this.linearWhatsnew = linearLayout6;
        this.textviewAbout = fontTextView;
        this.textviewAboutContent = spanTextView;
        this.textviewDownloads = fontTextView2;
        this.textviewDownloadsCount = fontTextView3;
        this.textviewMoreinfo = fontTextView4;
        this.textviewReleased = fontTextView5;
        this.textviewReleasedContent = fontTextView6;
        this.textviewUpdated = fontTextView7;
        this.textviewUpdatedOn = fontTextView8;
        this.textviewUploaded = fontTextView9;
        this.textviewUploadedContent = fontTextView10;
        this.textviewWhatsnew = fontTextView11;
        this.textviewWhatsnewContent = fontTextView12;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static ViewMoreBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewMoreBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_more, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static ViewMoreBinding bind(@NonNull View view) {
        int i = R.id.linear_about;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_about);
        if (linearLayout != null) {
            i = R.id.linear_more;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_more);
            if (linearLayout2 != null) {
                i = R.id.linear_separator;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_separator);
                if (linearLayout3 != null) {
                    i = R.id.linear_separator1;
                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_separator1);
                    if (linearLayout4 != null) {
                        i = R.id.linear_whatsnew;
                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_whatsnew);
                        if (linearLayout5 != null) {
                            i = R.id.textview_about;
                            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_about);
                            if (fontTextView != null) {
                                i = R.id.textview_about_content;
                                SpanTextView spanTextView = (SpanTextView) ViewBindings.findChildViewById(view, R.id.textview_about_content);
                                if (spanTextView != null) {
                                    i = R.id.textview_downloads;
                                    FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_downloads);
                                    if (fontTextView2 != null) {
                                        i = R.id.textview_downloads_count;
                                        FontTextView fontTextView3 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_downloads_count);
                                        if (fontTextView3 != null) {
                                            i = R.id.textview_moreinfo;
                                            FontTextView fontTextView4 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_moreinfo);
                                            if (fontTextView4 != null) {
                                                i = R.id.textview_released;
                                                FontTextView fontTextView5 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_released);
                                                if (fontTextView5 != null) {
                                                    i = R.id.textview_released_content;
                                                    FontTextView fontTextView6 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_released_content);
                                                    if (fontTextView6 != null) {
                                                        i = R.id.textview_updated;
                                                        FontTextView fontTextView7 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_updated);
                                                        if (fontTextView7 != null) {
                                                            i = R.id.textview_updated_on;
                                                            FontTextView fontTextView8 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_updated_on);
                                                            if (fontTextView8 != null) {
                                                                i = R.id.textview_uploaded;
                                                                FontTextView fontTextView9 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_uploaded);
                                                                if (fontTextView9 != null) {
                                                                    i = R.id.textview_uploaded_content;
                                                                    FontTextView fontTextView10 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_uploaded_content);
                                                                    if (fontTextView10 != null) {
                                                                        i = R.id.textview_whatsnew;
                                                                        FontTextView fontTextView11 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_whatsnew);
                                                                        if (fontTextView11 != null) {
                                                                            i = R.id.textview_whatsnew_content;
                                                                            FontTextView fontTextView12 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_whatsnew_content);
                                                                            if (fontTextView12 != null) {
                                                                                return new ViewMoreBinding((LinearLayout) view, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, fontTextView, spanTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, fontTextView9, fontTextView10, fontTextView11, fontTextView12);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
