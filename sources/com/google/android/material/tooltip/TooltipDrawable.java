package com.google.android.material.tooltip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.shape.MarkerEdgeTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.OffsetEdgeTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TooltipDrawable extends MaterialShapeDrawable {
    public int arrowSize;
    public AnonymousClass1 attachedViewLayoutChangeListener;
    public Context context;
    public Rect displayFrame;
    public Paint.FontMetrics fontMetrics;
    public float labelOpacity;
    public int layoutMargin;
    public int locationOnScreenX;
    public int minHeight;
    public int minWidth;
    public int padding;
    public boolean showMarker;
    public CharSequence text;
    public TextDrawableHelper textDrawableHelper;
    public float tooltipPivotX;
    public float tooltipPivotY;
    public float tooltipScaleX;
    public float tooltipScaleY;

    /* JADX INFO: renamed from: com.google.android.material.tooltip.TooltipDrawable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ TooltipDrawable this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            TooltipDrawable tooltipDrawable = this.this$0;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            tooltipDrawable.locationOnScreenX = iArr[0];
            view.getWindowVisibleDisplayFrame(tooltipDrawable.displayFrame);
        }
    }

    public final float calculatePointerOffset() {
        int i;
        if (((this.displayFrame.right - getBounds().right) - this.locationOnScreenX) - this.layoutMargin < 0) {
            i = ((this.displayFrame.right - getBounds().right) - this.locationOnScreenX) - this.layoutMargin;
        } else {
            if (((this.displayFrame.left - getBounds().left) - this.locationOnScreenX) + this.layoutMargin <= 0) {
                return 0.0f;
            }
            i = ((this.displayFrame.left - getBounds().left) - this.locationOnScreenX) + this.layoutMargin;
        }
        return i;
    }

    public final OffsetEdgeTreatment createMarkerEdge() {
        float f = -calculatePointerOffset();
        float fWidth = (float) ((((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.arrowSize))) / 2.0d);
        float fMin = Math.min(Math.max(f, -fWidth), fWidth);
        float f2 = this.arrowSize;
        MarkerEdgeTreatment markerEdgeTreatment = new MarkerEdgeTreatment();
        markerEdgeTreatment.radius = f2 - 0.001f;
        VarHandle.storeStoreFence();
        OffsetEdgeTreatment offsetEdgeTreatment = new OffsetEdgeTreatment();
        offsetEdgeTreatment.other = markerEdgeTreatment;
        offsetEdgeTreatment.offset = fMin;
        VarHandle.storeStoreFence();
        return offsetEdgeTreatment;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) throws Throwable {
        Canvas canvas2;
        canvas.save();
        float fCalculatePointerOffset = calculatePointerOffset();
        float f = (float) (-((Math.sqrt(2.0d) * ((double) this.arrowSize)) - ((double) this.arrowSize)));
        canvas.scale(this.tooltipScaleX, this.tooltipScaleY, (getBounds().width() * this.tooltipPivotX) + getBounds().left, (getBounds().height() * this.tooltipPivotY) + getBounds().top);
        canvas.translate(fCalculatePointerOffset, f);
        super.draw(canvas);
        if (this.text == null) {
            canvas2 = canvas;
        } else {
            float fCenterY = getBounds().centerY();
            this.textDrawableHelper.textPaint.getFontMetrics(this.fontMetrics);
            Paint.FontMetrics fontMetrics = this.fontMetrics;
            int i = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            TextDrawableHelper textDrawableHelper = this.textDrawableHelper;
            if (textDrawableHelper.textAppearance != null) {
                textDrawableHelper.textPaint.drawableState = getState();
                TextDrawableHelper textDrawableHelper2 = this.textDrawableHelper;
                textDrawableHelper2.textAppearance.updateDrawState(this.context, textDrawableHelper2.textPaint, textDrawableHelper2.fontCallback);
                this.textDrawableHelper.textPaint.setAlpha((int) (this.labelOpacity * 255.0f));
            }
            CharSequence charSequence = this.text;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), r0.centerX(), i, this.textDrawableHelper.textPaint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.textDrawableHelper.textPaint.getTextSize(), this.minHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f = this.padding * 2;
        CharSequence charSequence = this.text;
        if (charSequence != null) {
            TextDrawableHelper textDrawableHelper = this.textDrawableHelper;
            String string = charSequence.toString();
            if (textDrawableHelper.textSizeDirty) {
                textDrawableHelper.textWidth = string != null ? textDrawableHelper.textPaint.measureText((CharSequence) string, 0, string.length()) : 0.0f;
                if (string != null) {
                    Math.abs(textDrawableHelper.textPaint.getFontMetrics().ascent);
                }
                textDrawableHelper.textSizeDirty = false;
                f = textDrawableHelper.textWidth;
            } else {
                f = textDrawableHelper.textWidth;
            }
        }
        return (int) Math.max(f + f, this.minWidth);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.showMarker) {
            ShapeAppearanceModel.Builder builder = this.drawableState.shapeAppearanceModel.toBuilder();
            builder.bottomEdge = createMarkerEdge();
            setShapeAppearanceModel(builder.build());
        }
    }
}
