package in.sketchub.app.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import in.sketchub.app.ui.actionbar.ActionBar;
import in.sketchub.app.ui.actionbar.BackDrawable;
import in.sketchub.app.ui.actionbar.BaseFragment;
import in.sketchub.app.utils.AndroidUtilities;
import in.sketchub.app.utils.Bitmaps;
import in.sketchub.app.utils.FileLog;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoCropActivity extends BaseFragment {
    private static final int done_button = 1;
    private String bitmapKey;
    private PhotoEditActivityDelegate delegate;
    private boolean doneButtonPressed;
    private BitmapDrawable drawable;
    private Bitmap imageToCrop;
    private boolean sameBitmap;
    private PhotoCropView view;

    public interface PhotoEditActivityDelegate {
        void didFinishEdit(Bitmap bitmap);
    }

    @Override // in.sketchub.app.ui.actionbar.BaseFragment
    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public PhotoCropActivity(Bundle bundle) {
        super(bundle);
        this.delegate = null;
        this.sameBitmap = false;
        this.doneButtonPressed = false;
    }

    public PhotoCropActivity(Bitmap bitmap) {
        this.delegate = null;
        this.sameBitmap = false;
        this.doneButtonPressed = false;
        this.imageToCrop = bitmap;
    }

    @Override // in.sketchub.app.ui.actionbar.BaseFragment
    public boolean onFragmentCreate() {
        if (this.imageToCrop == null) {
            String string = getArguments().getString("photoPath");
            Uri uri = (Uri) getArguments().getParcelable("photoUri");
            if (string == null && uri == null) {
                return false;
            }
            if (string != null && !new File(string).exists()) {
                return false;
            }
            if (AndroidUtilities.isTablet()) {
                AndroidUtilities.dp(520.0f);
            } else {
                Point point = AndroidUtilities.displaySize;
                Math.max(point.x, point.y);
            }
            this.imageToCrop = null;
            return false;
        }
        this.drawable = new BitmapDrawable(this.imageToCrop);
        super.onFragmentCreate();
        return true;
    }

    @Override // in.sketchub.app.ui.actionbar.BaseFragment
    public void onFragmentDestroy() {
        Bitmap bitmap;
        super.onFragmentDestroy();
        if (this.bitmapKey != null) {
            this.bitmapKey = null;
        }
        if (this.bitmapKey == null && (bitmap = this.imageToCrop) != null && !this.sameBitmap) {
            bitmap.recycle();
            this.imageToCrop = null;
        }
        this.drawable = null;
    }

    @Override // in.sketchub.app.ui.actionbar.BaseFragment
    public View createView(Context context) {
        this.actionBar.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.actionBar.setItemsBackgroundColor(-1, false);
        this.actionBar.setTitleColor(-1);
        this.actionBar.setItemsColor(-1, false);
        this.actionBar.setBackButtonDrawable(new BackDrawable(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle("Crop image");
        this.actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() { // from class: in.sketchub.app.ui.PhotoCropActivity.1
            @Override // in.sketchub.app.ui.actionbar.ActionBar.ActionBarMenuOnItemClick
            public void onItemClick(int i) {
                if (i == -1) {
                    PhotoCropActivity.this.finishFragment();
                    return;
                }
                if (i == 1) {
                    if (PhotoCropActivity.this.delegate != null && !PhotoCropActivity.this.doneButtonPressed) {
                        Bitmap bitmap = PhotoCropActivity.this.view.getBitmap();
                        if (bitmap == PhotoCropActivity.this.imageToCrop) {
                            PhotoCropActivity.this.sameBitmap = true;
                        }
                        PhotoCropActivity.this.delegate.didFinishEdit(bitmap);
                        PhotoCropActivity.this.doneButtonPressed = true;
                    }
                    PhotoCropActivity.this.finishFragment();
                }
            }
        });
        this.actionBar.createMenu().addItem(1, "DONE");
        PhotoCropView photoCropView = new PhotoCropView(context);
        this.view = photoCropView;
        this.fragmentView = photoCropView;
        photoCropView.freeform = getArguments().getBoolean("freeform", false);
        this.fragmentView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return this.fragmentView;
    }

    public void setDelegate(PhotoEditActivityDelegate photoEditActivityDelegate) {
        this.delegate = photoEditActivityDelegate;
    }

    private class PhotoCropView extends FrameLayout {
        int bitmapHeight;
        int bitmapWidth;
        int bitmapX;
        int bitmapY;
        Paint circlePaint;
        int draggingState;
        boolean freeform;
        Paint halfPaint;
        float oldX;
        float oldY;
        Paint rectPaint;
        float rectSizeX;
        float rectSizeY;
        float rectX;
        float rectY;
        int viewHeight;
        int viewWidth;

        public PhotoCropView(Context context) {
            super(context);
            this.rectPaint = null;
            this.circlePaint = null;
            this.halfPaint = null;
            this.rectSizeX = 600.0f;
            this.rectSizeY = 600.0f;
            this.rectX = -1.0f;
            this.rectY = -1.0f;
            this.draggingState = 0;
            this.oldX = 0.0f;
            this.oldY = 0.0f;
            init();
        }

        private void init() {
            Paint paint = new Paint();
            this.rectPaint = paint;
            paint.setColor(1073412858);
            this.rectPaint.setStrokeWidth(AndroidUtilities.dp(2.0f));
            this.rectPaint.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.circlePaint = paint2;
            paint2.setColor(-1);
            Paint paint3 = new Paint();
            this.halfPaint = paint3;
            paint3.setColor(-939524096);
            setBackgroundColor(-13421773);
            setOnTouchListener(new View.OnTouchListener() { // from class: in.sketchub.app.ui.PhotoCropActivity.PhotoCropView.1
                /* JADX WARN: Code duplicated, block: B:13:0x003c  */
                /* JADX WARN: Code duplicated, block: B:22:0x005c  */
                /* JADX WARN: Code duplicated, block: B:24:0x0062  */
                /* JADX WARN: Code duplicated, block: B:31:0x007c  */
                /* JADX WARN: Code duplicated, block: B:33:0x0083  */
                /* JADX WARN: Code duplicated, block: B:40:0x009e  */
                /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
                /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    PhotoCropView photoCropView;
                    int i;
                    float f;
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    int iDp = AndroidUtilities.dp(14.0f);
                    if (motionEvent.getAction() == 0) {
                        PhotoCropView photoCropView2 = PhotoCropView.this;
                        float f2 = photoCropView2.rectX;
                        float f3 = iDp;
                        if (f2 - f3 >= x || f2 + f3 <= x) {
                            f = photoCropView2.rectSizeX;
                            if ((f2 - f3) + f >= x && f2 + f3 + f > x) {
                                float f4 = photoCropView2.rectY;
                                if (f4 - f3 < y && f4 + f3 > y) {
                                    photoCropView2.draggingState = 2;
                                } else if (f2 - f3 >= x) {
                                    if ((f2 - f3) + f >= x) {
                                        if (f2 >= x) {
                                            photoCropView2.draggingState = 0;
                                        } else {
                                            photoCropView2.draggingState = 0;
                                        }
                                    } else if (f2 >= x) {
                                        photoCropView2.draggingState = 0;
                                    } else {
                                        photoCropView2.draggingState = 0;
                                    }
                                } else if ((f2 - f3) + f >= x) {
                                    if (f2 >= x) {
                                        photoCropView2.draggingState = 0;
                                    } else {
                                        photoCropView2.draggingState = 0;
                                    }
                                } else if (f2 >= x) {
                                    photoCropView2.draggingState = 0;
                                } else {
                                    photoCropView2.draggingState = 0;
                                }
                            } else if (f2 - f3 >= x && f2 + f3 > x) {
                                float f5 = photoCropView2.rectY;
                                float f6 = photoCropView2.rectSizeY;
                                if ((f5 - f3) + f6 < y && f5 + f3 + f6 > y) {
                                    photoCropView2.draggingState = 3;
                                } else if ((f2 - f3) + f >= x) {
                                    if (f2 >= x) {
                                        photoCropView2.draggingState = 0;
                                    } else {
                                        photoCropView2.draggingState = 0;
                                    }
                                } else if (f2 >= x) {
                                    photoCropView2.draggingState = 0;
                                } else {
                                    photoCropView2.draggingState = 0;
                                }
                            } else if ((f2 - f3) + f >= x && f2 + f3 + f > x) {
                                float f7 = photoCropView2.rectY;
                                float f8 = photoCropView2.rectSizeY;
                                if ((f7 - f3) + f8 < y && f7 + f3 + f8 > y) {
                                    photoCropView2.draggingState = 4;
                                } else if (f2 >= x) {
                                    photoCropView2.draggingState = 0;
                                } else {
                                    photoCropView2.draggingState = 0;
                                }
                            } else if (f2 >= x && f2 + f > x) {
                                float f9 = photoCropView2.rectY;
                                if (f9 < y && f9 + photoCropView2.rectSizeY > y) {
                                    photoCropView2.draggingState = 5;
                                } else {
                                    photoCropView2.draggingState = 0;
                                }
                            } else {
                                photoCropView2.draggingState = 0;
                            }
                        } else {
                            float f10 = photoCropView2.rectY;
                            if (f10 - f3 < y && f10 + f3 > y) {
                                photoCropView2.draggingState = 1;
                            } else {
                                f = photoCropView2.rectSizeX;
                                if ((f2 - f3) + f >= x) {
                                    if (f2 - f3 >= x) {
                                        if ((f2 - f3) + f >= x) {
                                            if (f2 >= x) {
                                                photoCropView2.draggingState = 0;
                                            } else {
                                                photoCropView2.draggingState = 0;
                                            }
                                        } else if (f2 >= x) {
                                            photoCropView2.draggingState = 0;
                                        } else {
                                            photoCropView2.draggingState = 0;
                                        }
                                    } else if ((f2 - f3) + f >= x) {
                                        if (f2 >= x) {
                                            photoCropView2.draggingState = 0;
                                        } else {
                                            photoCropView2.draggingState = 0;
                                        }
                                    } else if (f2 >= x) {
                                        photoCropView2.draggingState = 0;
                                    } else {
                                        photoCropView2.draggingState = 0;
                                    }
                                } else if (f2 - f3 >= x) {
                                    if ((f2 - f3) + f >= x) {
                                        if (f2 >= x) {
                                            photoCropView2.draggingState = 0;
                                        } else {
                                            photoCropView2.draggingState = 0;
                                        }
                                    } else if (f2 >= x) {
                                        photoCropView2.draggingState = 0;
                                    } else {
                                        photoCropView2.draggingState = 0;
                                    }
                                } else if ((f2 - f3) + f >= x) {
                                    if (f2 >= x) {
                                        photoCropView2.draggingState = 0;
                                    } else {
                                        photoCropView2.draggingState = 0;
                                    }
                                } else if (f2 >= x) {
                                    photoCropView2.draggingState = 0;
                                } else {
                                    photoCropView2.draggingState = 0;
                                }
                            }
                        }
                        if (photoCropView2.draggingState != 0) {
                            photoCropView2.requestDisallowInterceptTouchEvent(true);
                        }
                        PhotoCropView photoCropView3 = PhotoCropView.this;
                        photoCropView3.oldX = x;
                        photoCropView3.oldY = y;
                    } else if (motionEvent.getAction() == 1) {
                        PhotoCropView.this.draggingState = 0;
                    } else if (motionEvent.getAction() == 2 && (i = (photoCropView = PhotoCropView.this).draggingState) != 0) {
                        float f11 = x - photoCropView.oldX;
                        float f12 = y - photoCropView.oldY;
                        if (i == 5) {
                            float f13 = photoCropView.rectX + f11;
                            photoCropView.rectX = f13;
                            float f14 = photoCropView.rectY + f12;
                            photoCropView.rectY = f14;
                            int i2 = photoCropView.bitmapX;
                            if (f13 < i2) {
                                photoCropView.rectX = i2;
                            } else {
                                float f15 = photoCropView.rectSizeX;
                                float f16 = f13 + f15;
                                int i3 = photoCropView.bitmapWidth;
                                if (f16 > i2 + i3) {
                                    photoCropView.rectX = (i2 + i3) - f15;
                                }
                            }
                            int i4 = photoCropView.bitmapY;
                            if (f14 < i4) {
                                photoCropView.rectY = i4;
                            } else {
                                float f17 = photoCropView.rectSizeY;
                                float f18 = f14 + f17;
                                int i5 = photoCropView.bitmapHeight;
                                if (f18 > i4 + i5) {
                                    photoCropView.rectY = (i4 + i5) - f17;
                                }
                            }
                        } else if (i == 1) {
                            float f19 = photoCropView.rectSizeX;
                            if (f19 - f11 < 160.0f) {
                                f11 = f19 - 160.0f;
                            }
                            float f20 = photoCropView.rectX;
                            float f21 = f20 + f11;
                            int i6 = photoCropView.bitmapX;
                            if (f21 < i6) {
                                f11 = i6 - f20;
                            }
                            if (!photoCropView.freeform) {
                                float f22 = photoCropView.rectY;
                                float f23 = f22 + f11;
                                int i7 = photoCropView.bitmapY;
                                if (f23 < i7) {
                                    f11 = i7 - f22;
                                }
                                photoCropView.rectX = f20 + f11;
                                photoCropView.rectY = f22 + f11;
                                photoCropView.rectSizeX = f19 - f11;
                                photoCropView.rectSizeY -= f11;
                            } else {
                                float f24 = photoCropView.rectSizeY;
                                if (f24 - f12 < 160.0f) {
                                    f12 = f24 - 160.0f;
                                }
                                float f25 = photoCropView.rectY;
                                float f26 = f25 + f12;
                                int i8 = photoCropView.bitmapY;
                                if (f26 < i8) {
                                    f12 = i8 - f25;
                                }
                                photoCropView.rectX = f20 + f11;
                                photoCropView.rectY = f25 + f12;
                                photoCropView.rectSizeX = f19 - f11;
                                photoCropView.rectSizeY = f24 - f12;
                            }
                        } else if (i == 2) {
                            float f27 = photoCropView.rectSizeX;
                            if (f27 + f11 < 160.0f) {
                                f11 = -(f27 - 160.0f);
                            }
                            float f28 = photoCropView.rectX;
                            float f29 = f28 + f27 + f11;
                            int i9 = photoCropView.bitmapX;
                            int i10 = photoCropView.bitmapWidth;
                            if (f29 > i9 + i10) {
                                f11 = ((i9 + i10) - f28) - f27;
                            }
                            if (!photoCropView.freeform) {
                                float f30 = photoCropView.rectY;
                                float f31 = f30 - f11;
                                int i11 = photoCropView.bitmapY;
                                if (f31 < i11) {
                                    f11 = f30 - i11;
                                }
                                photoCropView.rectY = f30 - f11;
                                photoCropView.rectSizeX = f27 + f11;
                                photoCropView.rectSizeY += f11;
                            } else {
                                float f32 = photoCropView.rectSizeY;
                                if (f32 - f12 < 160.0f) {
                                    f12 = f32 - 160.0f;
                                }
                                float f33 = photoCropView.rectY;
                                float f34 = f33 + f12;
                                int i12 = photoCropView.bitmapY;
                                if (f34 < i12) {
                                    f12 = i12 - f33;
                                }
                                photoCropView.rectY = f33 + f12;
                                photoCropView.rectSizeX = f27 + f11;
                                photoCropView.rectSizeY = f32 - f12;
                            }
                        } else if (i == 3) {
                            float f35 = photoCropView.rectSizeX;
                            if (f35 - f11 < 160.0f) {
                                f11 = f35 - 160.0f;
                            }
                            float f36 = photoCropView.rectX;
                            float f37 = f36 + f11;
                            int i13 = photoCropView.bitmapX;
                            if (f37 < i13) {
                                f11 = i13 - f36;
                            }
                            if (!photoCropView.freeform) {
                                float f38 = photoCropView.rectY;
                                float f39 = (f38 + f35) - f11;
                                int i14 = photoCropView.bitmapY;
                                int i15 = photoCropView.bitmapHeight;
                                if (f39 > i14 + i15) {
                                    f11 = ((f38 + f35) - i14) - i15;
                                }
                                photoCropView.rectX = f36 + f11;
                                photoCropView.rectSizeX = f35 - f11;
                                photoCropView.rectSizeY -= f11;
                            } else {
                                float f40 = photoCropView.rectY;
                                float f41 = photoCropView.rectSizeY;
                                float f42 = f40 + f41 + f12;
                                int i16 = photoCropView.bitmapY;
                                int i17 = photoCropView.bitmapHeight;
                                if (f42 > i16 + i17) {
                                    f12 = ((i16 + i17) - f40) - f41;
                                }
                                photoCropView.rectX = f36 + f11;
                                photoCropView.rectSizeX = f35 - f11;
                                float f43 = f41 + f12;
                                photoCropView.rectSizeY = f43;
                                if (f43 < 160.0f) {
                                    photoCropView.rectSizeY = 160.0f;
                                }
                            }
                        } else if (i == 4) {
                            float f44 = photoCropView.rectX;
                            float f45 = photoCropView.rectSizeX;
                            float f46 = f44 + f45 + f11;
                            int i18 = photoCropView.bitmapX;
                            int i19 = photoCropView.bitmapWidth;
                            if (f46 > i18 + i19) {
                                f11 = ((i18 + i19) - f44) - f45;
                            }
                            if (!photoCropView.freeform) {
                                float f47 = photoCropView.rectY;
                                float f48 = f47 + f45 + f11;
                                int i20 = photoCropView.bitmapY;
                                int i21 = photoCropView.bitmapHeight;
                                if (f48 > i20 + i21) {
                                    f11 = ((i20 + i21) - f47) - f45;
                                }
                                photoCropView.rectSizeX = f45 + f11;
                                photoCropView.rectSizeY += f11;
                            } else {
                                float f49 = photoCropView.rectY;
                                float f50 = photoCropView.rectSizeY;
                                float f51 = f49 + f50 + f12;
                                int i22 = photoCropView.bitmapY;
                                int i23 = photoCropView.bitmapHeight;
                                if (f51 > i22 + i23) {
                                    f12 = ((i22 + i23) - f49) - f50;
                                }
                                photoCropView.rectSizeX = f45 + f11;
                                photoCropView.rectSizeY = f50 + f12;
                            }
                            if (photoCropView.rectSizeX < 160.0f) {
                                photoCropView.rectSizeX = 160.0f;
                            }
                            if (photoCropView.rectSizeY < 160.0f) {
                                photoCropView.rectSizeY = 160.0f;
                            }
                        }
                        photoCropView.oldX = x;
                        photoCropView.oldY = y;
                        photoCropView.invalidate();
                    }
                    return true;
                }
            });
        }

        private void updateBitmapSize() {
            if (this.viewWidth == 0 || this.viewHeight == 0 || PhotoCropActivity.this.imageToCrop == null) {
                return;
            }
            float f = this.rectX - this.bitmapX;
            int i = this.bitmapWidth;
            float f2 = f / i;
            float f3 = this.rectY - this.bitmapY;
            int i2 = this.bitmapHeight;
            float f4 = f3 / i2;
            float f5 = this.rectSizeX / i;
            float f6 = this.rectSizeY / i2;
            float width = PhotoCropActivity.this.imageToCrop.getWidth();
            float height = PhotoCropActivity.this.imageToCrop.getHeight();
            int i3 = this.viewWidth;
            float f7 = i3 / width;
            int i4 = this.viewHeight;
            float f8 = i4 / height;
            if (f7 > f8) {
                this.bitmapHeight = i4;
                this.bitmapWidth = (int) Math.ceil(width * f8);
            } else {
                this.bitmapWidth = i3;
                this.bitmapHeight = (int) Math.ceil(height * f7);
            }
            this.bitmapX = ((this.viewWidth - this.bitmapWidth) / 2) + AndroidUtilities.dp(14.0f);
            int iDp = ((this.viewHeight - this.bitmapHeight) / 2) + AndroidUtilities.dp(14.0f);
            this.bitmapY = iDp;
            if (this.rectX == -1.0f && this.rectY == -1.0f) {
                if (this.freeform) {
                    this.rectY = iDp;
                    this.rectX = this.bitmapX;
                    this.rectSizeX = this.bitmapWidth;
                    this.rectSizeY = this.bitmapHeight;
                } else {
                    int i5 = this.bitmapWidth;
                    int i6 = this.bitmapHeight;
                    if (i5 > i6) {
                        this.rectY = iDp;
                        this.rectX = ((this.viewWidth - i6) / 2) + AndroidUtilities.dp(14.0f);
                        int i7 = this.bitmapHeight;
                        this.rectSizeX = i7;
                        this.rectSizeY = i7;
                    } else {
                        this.rectX = this.bitmapX;
                        this.rectY = ((this.viewHeight - i5) / 2) + AndroidUtilities.dp(14.0f);
                        int i8 = this.bitmapWidth;
                        this.rectSizeX = i8;
                        this.rectSizeY = i8;
                    }
                }
            } else {
                int i9 = this.bitmapWidth;
                this.rectX = (f2 * i9) + this.bitmapX;
                int i10 = this.bitmapHeight;
                this.rectY = (f4 * i10) + iDp;
                this.rectSizeX = f5 * i9;
                this.rectSizeY = f6 * i10;
            }
            invalidate();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            this.viewWidth = (i3 - i) - AndroidUtilities.dp(28.0f);
            this.viewHeight = (i4 - i2) - AndroidUtilities.dp(28.0f);
            updateBitmapSize();
        }

        public Bitmap getBitmap() {
            float f = this.rectX - this.bitmapX;
            int i = this.bitmapWidth;
            float f2 = (this.rectY - this.bitmapY) / this.bitmapHeight;
            float f3 = this.rectSizeX / i;
            float f4 = this.rectSizeY / i;
            int width = (int) ((f / i) * PhotoCropActivity.this.imageToCrop.getWidth());
            int height = (int) (f2 * PhotoCropActivity.this.imageToCrop.getHeight());
            int width2 = (int) (f3 * PhotoCropActivity.this.imageToCrop.getWidth());
            int width3 = (int) (f4 * PhotoCropActivity.this.imageToCrop.getWidth());
            if (width < 0) {
                width = 0;
            }
            if (height < 0) {
                height = 0;
            }
            if (width + width2 > PhotoCropActivity.this.imageToCrop.getWidth()) {
                width2 = PhotoCropActivity.this.imageToCrop.getWidth() - width;
            }
            if (height + width3 > PhotoCropActivity.this.imageToCrop.getHeight()) {
                width3 = PhotoCropActivity.this.imageToCrop.getHeight() - height;
            }
            try {
                return Bitmaps.createBitmap(PhotoCropActivity.this.imageToCrop, width, height, width2, width3);
            } catch (Throwable th) {
                FileLog.e(th);
                System.gc();
                try {
                    return Bitmaps.createBitmap(PhotoCropActivity.this.imageToCrop, width, height, width2, width3);
                } catch (Throwable th2) {
                    FileLog.e(th2);
                    return null;
                }
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            if (PhotoCropActivity.this.drawable != null) {
                try {
                    BitmapDrawable bitmapDrawable = PhotoCropActivity.this.drawable;
                    int i = this.bitmapX;
                    int i2 = this.bitmapY;
                    bitmapDrawable.setBounds(i, i2, this.bitmapWidth + i, this.bitmapHeight + i2);
                    try {
                        PhotoCropActivity.this.drawable.draw(canvas);
                    } catch (Throwable th) {
                        th = th;
                        FileLog.e(th);
                    }
                } catch (Throwable th2) {
                    FileLog.e(th2);
                }
            }
            int i3 = this.bitmapX;
            canvas.drawRect(i3, this.bitmapY, i3 + this.bitmapWidth, this.rectY, this.halfPaint);
            float f = this.bitmapX;
            float f2 = this.rectY;
            canvas.drawRect(f, f2, this.rectX, f2 + this.rectSizeY, this.halfPaint);
            float f3 = this.rectX + this.rectSizeX;
            float f4 = this.rectY;
            canvas.drawRect(f3, f4, this.bitmapX + this.bitmapWidth, f4 + this.rectSizeY, this.halfPaint);
            int i4 = this.bitmapX;
            canvas.drawRect(i4, this.rectSizeY + this.rectY, i4 + this.bitmapWidth, this.bitmapY + this.bitmapHeight, this.halfPaint);
            float f5 = this.rectX;
            float f6 = this.rectY;
            canvas.drawRect(f5, f6, f5 + this.rectSizeX, f6 + this.rectSizeY, this.rectPaint);
            int iDp = AndroidUtilities.dp(1.0f);
            float f7 = this.rectX;
            float f8 = iDp;
            float f9 = iDp * 3;
            canvas.drawRect(f7 + f8, this.rectY + f8, AndroidUtilities.dp(20.0f) + f7 + f8, this.rectY + f9, this.circlePaint);
            float f10 = this.rectX;
            float f11 = this.rectY;
            canvas.drawRect(f10 + f8, f11 + f8, f10 + f9, f11 + f8 + AndroidUtilities.dp(20.0f), this.circlePaint);
            float fDp = ((this.rectX + this.rectSizeX) - f8) - AndroidUtilities.dp(20.0f);
            float f12 = this.rectY;
            canvas.drawRect(fDp, f12 + f8, (this.rectX + this.rectSizeX) - f8, f12 + f9, this.circlePaint);
            float f13 = this.rectX;
            float f14 = this.rectSizeX;
            float f15 = this.rectY;
            canvas.drawRect((f13 + f14) - f9, f15 + f8, (f13 + f14) - f8, f15 + f8 + AndroidUtilities.dp(20.0f), this.circlePaint);
            canvas.drawRect(this.rectX + f8, ((this.rectY + this.rectSizeY) - f8) - AndroidUtilities.dp(20.0f), this.rectX + f9, (this.rectY + this.rectSizeY) - f8, this.circlePaint);
            float f16 = this.rectX;
            canvas.drawRect(f16 + f8, (this.rectY + this.rectSizeY) - f9, AndroidUtilities.dp(20.0f) + f16 + f8, (this.rectY + this.rectSizeY) - f8, this.circlePaint);
            float fDp2 = ((this.rectX + this.rectSizeX) - f8) - AndroidUtilities.dp(20.0f);
            float f17 = this.rectY;
            float f18 = this.rectSizeY;
            canvas.drawRect(fDp2, (f17 + f18) - f9, (this.rectX + this.rectSizeX) - f8, (f17 + f18) - f8, this.circlePaint);
            canvas.drawRect((this.rectX + this.rectSizeX) - f9, ((this.rectY + this.rectSizeY) - f8) - AndroidUtilities.dp(20.0f), (this.rectX + this.rectSizeX) - f8, (this.rectY + this.rectSizeY) - f8, this.circlePaint);
            for (int i5 = 1; i5 < 3; i5++) {
                float f19 = this.rectX;
                float f20 = this.rectSizeX;
                float f21 = i5;
                float f22 = this.rectY;
                canvas.drawRect(((f20 / 3.0f) * f21) + f19, f22 + f8, f19 + f8 + ((f20 / 3.0f) * f21), (f22 + this.rectSizeY) - f8, this.circlePaint);
                float f23 = this.rectX;
                float f24 = this.rectY;
                float f25 = this.rectSizeY;
                canvas.drawRect(f23 + f8, ((f25 / 3.0f) * f21) + f24, this.rectSizeX + (f23 - f8), f24 + ((f25 / 3.0f) * f21) + f8, this.circlePaint);
            }
        }
    }
}
