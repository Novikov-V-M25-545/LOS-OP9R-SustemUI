package com.android.systemui.mediaprojection.appselector.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.shared.recents.model.ThumbnailData;
import com.android.systemui.shared.recents.utilities.PreviewPositionHelper;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionTaskView extends View {
    public final Paint backgroundPaint;
    public BitmapShader bitmapShader;
    public final int cornerRadius;
    public final Paint paint;
    public final PreviewPositionHelper previewPositionHelper;
    public final Rect previewRect;
    public RecentTask task;
    public ThumbnailData thumbnailData;
    public final WindowManager windowManager;

    public MediaProjectionTaskView(Context context) {
        this(context, null, 0, 6, null);
    }

    public final void bindTask(RecentTask recentTask, ThumbnailData thumbnailData) {
        Integer num;
        this.task = recentTask;
        this.thumbnailData = thumbnailData;
        int iIntValue = ((recentTask == null || (num = recentTask.colorBackground) == null) ? -16777216 : num.intValue()) | DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        this.paint.setColor(iIntValue);
        this.backgroundPaint.setColor(iIntValue);
        ThumbnailData thumbnailData2 = this.thumbnailData;
        Bitmap bitmap = thumbnailData2 != null ? thumbnailData2.thumbnail : null;
        if (bitmap != null) {
            bitmap.prepareToDraw();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.bitmapShader = bitmapShader;
            this.paint.setShader(bitmapShader);
            updateThumbnailMatrix();
        } else {
            this.bitmapShader = null;
            this.paint.setShader(null);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.cornerRadius;
        canvas.drawRoundRect(0.0f, 1.0f, getWidth(), getHeight() - 1, i, i, this.backgroundPaint);
        if (this.task == null || this.bitmapShader == null || this.thumbnailData == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        int i2 = this.cornerRadius;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i2, i2, this.paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        updateThumbnailMatrix();
        invalidate();
    }

    public final void updateThumbnailMatrix() {
        ThumbnailData thumbnailData;
        Bitmap bitmap;
        Display display;
        float density;
        boolean z;
        float fHeight;
        float fHeight2;
        float f;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        float f4;
        float f5;
        this.previewPositionHelper.getClass();
        BitmapShader bitmapShader = this.bitmapShader;
        if (bitmapShader == null || (thumbnailData = this.thumbnailData) == null || (bitmap = thumbnailData.thumbnail) == null || (display = getContext().getDisplay()) == null) {
            return;
        }
        this.windowManager.getMaximumWindowMetrics();
        this.previewRect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        int rotation = display.getRotation();
        boolean z4 = getLayoutDirection() == 1;
        boolean zIsLargeScreen = Utilities.isLargeScreen(getContext());
        PreviewPositionHelper previewPositionHelper = this.previewPositionHelper;
        Rect rect = this.previewRect;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i = getContext().getResources().getDisplayMetrics().densityDpi;
        previewPositionHelper.getClass();
        int i2 = thumbnailData.rotation - rotation;
        if (i2 < 0) {
            i2 += 4;
        }
        RectF rectF = new RectF();
        float f6 = thumbnailData.scale;
        boolean z5 = thumbnailData.windowingMode == 1 && !zIsLargeScreen;
        boolean z6 = (i2 == 1 || i2 == 3) && z5;
        if (measuredWidth == 0 || measuredHeight == 0 || f6 == 0.0f) {
            density = 0.0f;
            z = false;
        } else {
            boolean z7 = i2 > 0 && z5;
            float fWidth = rect.width() / f6;
            float fHeight3 = rect.height() / f6;
            float f7 = measuredWidth;
            float f8 = measuredHeight;
            float f9 = f7 / f8;
            float f10 = z7 ? fHeight3 / fWidth : fWidth / fHeight3;
            boolean z8 = Math.abs(f9 - f10) / Math.abs((f9 + f10) / 2.0f) > 0.1f;
            if (z7 && z8) {
                z6 = false;
                z2 = false;
            } else {
                z2 = z7;
            }
            if (z8) {
                Rect rect2 = thumbnailData.letterboxInsets;
                f2 = 0.0f;
                float f11 = rect2.left;
                rectF.left = f11;
                z3 = z4;
                float f12 = rect2.right;
                rectF.right = f12;
                float f13 = rect2.top;
                rectF.top = f13;
                float f14 = rect2.bottom;
                rectF.bottom = f14;
                f4 = fWidth - (f11 + f12);
                f3 = fHeight3 - (f13 + f14);
            } else {
                z3 = z4;
                f2 = 0.0f;
                f3 = fHeight3;
                f4 = fWidth;
            }
            if (z6) {
                f8 = f7;
                f7 = f8;
            }
            float f15 = f7 / f8;
            float fMin = f4 / f15;
            if (fMin > f3) {
                fMin = f3 < f8 ? Math.min(f8, fHeight3) : f3;
                float f16 = fMin * f15;
                if (f16 > fWidth) {
                    fMin = fWidth / f15;
                } else {
                    fWidth = f16;
                }
            } else {
                fWidth = f4;
            }
            if (z3) {
                float f17 = (f4 - fWidth) + rectF.left;
                rectF.left = f17;
                float f18 = rectF.right;
                if (f18 < f2) {
                    rectF.left = f17 + f18;
                    f5 = f2;
                    rectF.right = f5;
                } else {
                    f5 = f2;
                }
            } else {
                f5 = f2;
                float f19 = (f4 - fWidth) + rectF.right;
                rectF.right = f19;
                float f20 = rectF.left;
                if (f20 < f5) {
                    rectF.right = f19 + f20;
                    rectF.left = f5;
                }
            }
            float f21 = (f3 - fMin) + rectF.bottom;
            rectF.bottom = f21;
            float f22 = rectF.top;
            if (f22 < f5) {
                rectF.bottom = f21 + f22;
                rectF.top = f5;
            } else if (f21 < f5) {
                rectF.top = f22 + f21;
                rectF.bottom = f5;
            }
            Bitmap bitmap2 = thumbnailData.thumbnail;
            density = f7 / ((fWidth * f6) * ((bitmap2 == null || bitmap2.getDensity() == 0 || i <= 0) ? 1.0f : i / thumbnailData.thumbnail.getDensity()));
            z = z2;
        }
        if (z) {
            previewPositionHelper.mMatrix.setRotate(i2 * 90);
            if (i2 != 1) {
                if (i2 == 2) {
                    fHeight = rect.width();
                    fHeight2 = rect.height();
                } else if (i2 != 3) {
                    fHeight = 0.0f;
                } else {
                    fHeight2 = rect.width();
                    fHeight = 0.0f;
                }
                f = 0.0f;
                previewPositionHelper.mMatrix.postTranslate(fHeight, fHeight2 - f);
            } else {
                fHeight = rect.height();
            }
            f = 0.0f;
            fHeight2 = 0.0f;
            previewPositionHelper.mMatrix.postTranslate(fHeight, fHeight2 - f);
        } else {
            previewPositionHelper.mMatrix.setTranslate((-rectF.left) * f6, (-rectF.top) * f6);
        }
        previewPositionHelper.mMatrix.postScale(density, density);
        bitmapShader.setLocalMatrix(this.previewPositionHelper.mMatrix);
        this.paint.setShader(bitmapShader);
    }

    public MediaProjectionTaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ MediaProjectionTaskView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public MediaProjectionTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorBackgroundFloating});
        int color = typedArrayObtainStyledAttributes.getColor(0, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
        typedArrayObtainStyledAttributes.recycle();
        this.windowManager = WindowManagerUtils.getWindowManager(context);
        this.paint = new Paint(1);
        Paint paint = new Paint(1);
        paint.setColor(color);
        this.backgroundPaint = paint;
        this.cornerRadius = context.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.media_projection_app_selector_task_rounded_corners);
        PreviewPositionHelper previewPositionHelper = new PreviewPositionHelper();
        previewPositionHelper.mMatrix = new Matrix();
        VarHandle.storeStoreFence();
        this.previewPositionHelper = previewPositionHelper;
        this.previewRect = new Rect();
    }
}
