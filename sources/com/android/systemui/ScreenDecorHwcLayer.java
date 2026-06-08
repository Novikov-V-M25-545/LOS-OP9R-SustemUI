package com.android.systemui;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.IndentingPrintWriter;
import android.view.DisplayCutout;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenDecorHwcLayer extends DisplayCutoutBaseView {
    public int bgColor;
    public Paint clearPaint;
    public int color;
    public ColorFilter cornerBgFilter;
    public ColorFilter cornerFilter;
    public boolean debug;
    public Paint debugTransparentRegionPaint;
    public boolean hasBottomRoundedCorner;
    public boolean hasTopRoundedCorner;
    public int roundedCornerBottomSize;
    public Drawable roundedCornerDrawableBottom;
    public Drawable roundedCornerDrawableTop;
    public int roundedCornerTopSize;
    public Rect tempRect;
    public Rect transparentRect;
    public boolean useInvertedAlphaColor;

    public final void calculateTransparentRect() {
        boolean z;
        boolean z2;
        this.transparentRect.set(0, 0, getWidth(), getHeight());
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null) {
            if (!displayCutout.getBoundingRectLeft().isEmpty()) {
                Rect rect = this.transparentRect;
                int i = displayCutout.getBoundingRectLeft().right;
                int i2 = this.transparentRect.left;
                if (i < i2) {
                    i = i2;
                }
                rect.left = i;
            }
            if (!displayCutout.getBoundingRectTop().isEmpty()) {
                Rect rect2 = this.transparentRect;
                int i3 = displayCutout.getBoundingRectTop().bottom;
                int i4 = this.transparentRect.top;
                if (i3 < i4) {
                    i3 = i4;
                }
                rect2.top = i3;
            }
            if (!displayCutout.getBoundingRectRight().isEmpty()) {
                Rect rect3 = this.transparentRect;
                int i5 = displayCutout.getBoundingRectRight().left;
                int i6 = this.transparentRect.right;
                if (i5 > i6) {
                    i5 = i6;
                }
                rect3.right = i5;
            }
            if (!displayCutout.getBoundingRectBottom().isEmpty()) {
                Rect rect4 = this.transparentRect;
                int i7 = displayCutout.getBoundingRectBottom().top;
                int i8 = this.transparentRect.bottom;
                if (i7 > i8) {
                    i7 = i8;
                }
                rect4.bottom = i7;
            }
        }
        if (!this.protectionRect.isEmpty()) {
            float fCenterX = this.protectionRect.centerX();
            float fCenterY = this.protectionRect.centerY();
            RectF rectF = this.protectionRect;
            float f = fCenterX - rectF.left;
            float f2 = this.cameraProtectionProgress;
            float f3 = f * f2;
            float f4 = (fCenterY - rectF.top) * f2;
            this.tempRect.set((int) Math.floor(fCenterX - f3), (int) Math.floor(fCenterY - f4), (int) Math.ceil(fCenterX + f3), (int) Math.ceil(fCenterY + f4));
            Rect rect5 = this.tempRect;
            int i9 = rect5.left;
            int i10 = rect5.top;
            int width = getWidth() - this.tempRect.right;
            int height = getHeight() - this.tempRect.bottom;
            int[] iArr = {i10, width, height};
            int iMin = i9;
            for (int i11 = 0; i11 < 3; i11++) {
                iMin = Math.min(iMin, iArr[i11]);
            }
            if (iMin == i9) {
                Rect rect6 = this.transparentRect;
                int i12 = this.tempRect.right;
                int i13 = rect6.left;
                if (i12 < i13) {
                    i12 = i13;
                }
                rect6.left = i12;
            } else if (iMin == i10) {
                Rect rect7 = this.transparentRect;
                int i14 = this.tempRect.bottom;
                int i15 = rect7.top;
                if (i14 < i15) {
                    i14 = i15;
                }
                rect7.top = i14;
            } else if (iMin == width) {
                Rect rect8 = this.transparentRect;
                int i16 = this.tempRect.left;
                int i17 = rect8.right;
                if (i16 > i17) {
                    i16 = i17;
                }
                rect8.right = i16;
            } else if (iMin == height) {
                Rect rect9 = this.transparentRect;
                int i18 = this.tempRect.top;
                int i19 = rect9.bottom;
                if (i18 > i19) {
                    i18 = i19;
                }
                rect9.bottom = i18;
            }
        }
        DisplayCutout displayCutout2 = this.displayInfo.displayCutout;
        if (displayCutout2 != null) {
            z2 = (displayCutout2.getBoundingRectTop().isEmpty() && displayCutout2.getBoundingRectBottom().isEmpty()) ? false : true;
            z = (displayCutout2.getBoundingRectLeft().isEmpty() && displayCutout2.getBoundingRectRight().isEmpty()) ? false : true;
        } else {
            z = false;
            z2 = false;
        }
        if (getWidth() < getHeight()) {
            if (z2 || !z) {
                Rect rect10 = this.transparentRect;
                int roundedCornerSizeByPosition = getRoundedCornerSizeByPosition(1);
                Rect rect11 = this.transparentRect;
                int i20 = rect11.top;
                if (roundedCornerSizeByPosition < i20) {
                    roundedCornerSizeByPosition = i20;
                }
                rect10.top = roundedCornerSizeByPosition;
                int height2 = getHeight() - getRoundedCornerSizeByPosition(3);
                int i21 = this.transparentRect.bottom;
                if (height2 > i21) {
                    height2 = i21;
                }
                rect11.bottom = height2;
                return;
            }
            Rect rect12 = this.transparentRect;
            int roundedCornerSizeByPosition2 = getRoundedCornerSizeByPosition(0);
            Rect rect13 = this.transparentRect;
            int i22 = rect13.left;
            if (roundedCornerSizeByPosition2 < i22) {
                roundedCornerSizeByPosition2 = i22;
            }
            rect12.left = roundedCornerSizeByPosition2;
            int width2 = getWidth() - getRoundedCornerSizeByPosition(2);
            int i23 = this.transparentRect.right;
            if (width2 > i23) {
                width2 = i23;
            }
            rect13.right = width2;
            return;
        }
        if (!z2 || z) {
            Rect rect14 = this.transparentRect;
            int roundedCornerSizeByPosition3 = getRoundedCornerSizeByPosition(0);
            Rect rect15 = this.transparentRect;
            int i24 = rect15.left;
            if (roundedCornerSizeByPosition3 < i24) {
                roundedCornerSizeByPosition3 = i24;
            }
            rect14.left = roundedCornerSizeByPosition3;
            int width3 = getWidth() - getRoundedCornerSizeByPosition(2);
            int i25 = this.transparentRect.right;
            if (width3 > i25) {
                width3 = i25;
            }
            rect15.right = width3;
            return;
        }
        Rect rect16 = this.transparentRect;
        int roundedCornerSizeByPosition4 = getRoundedCornerSizeByPosition(1);
        Rect rect17 = this.transparentRect;
        int i26 = rect17.top;
        if (roundedCornerSizeByPosition4 < i26) {
            roundedCornerSizeByPosition4 = i26;
        }
        rect16.top = roundedCornerSizeByPosition4;
        int height3 = getHeight() - getRoundedCornerSizeByPosition(3);
        int i27 = this.transparentRect.bottom;
        if (height3 > i27) {
            height3 = i27;
        }
        rect17.bottom = height3;
    }

    public final void drawRoundedCorner(Canvas canvas, Drawable drawable, int i) {
        Canvas canvas2;
        if (this.useInvertedAlphaColor) {
            float f = i;
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, f, f, this.clearPaint);
            if (drawable != null) {
                drawable.setColorFilter(this.cornerBgFilter);
            }
        } else {
            canvas2 = canvas;
            if (drawable != null) {
                drawable.setColorFilter(this.cornerFilter);
            }
        }
        if (drawable != null) {
            drawable.draw(canvas2);
        }
        if (drawable != null) {
            drawable.clearColorFilter();
        }
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.println("ScreenDecorHwcLayer:");
        super.dump(printWriter);
        indentingPrintWriterAsIndenting.println("this=" + this);
        indentingPrintWriterAsIndenting.println("transparentRect=" + this.transparentRect);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("hasTopRoundedCorner=", this.hasTopRoundedCorner, indentingPrintWriterAsIndenting);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("hasBottomRoundedCorner=", this.hasBottomRoundedCorner, indentingPrintWriterAsIndenting);
        indentingPrintWriterAsIndenting.println("roundedCornerTopSize=" + this.roundedCornerTopSize);
        indentingPrintWriterAsIndenting.println("roundedCornerBottomSize=" + this.roundedCornerBottomSize);
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    @Override // android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return false;
        }
        calculateTransparentRect();
        if (this.debug) {
            region.setEmpty();
            return false;
        }
        region.op(this.transparentRect, Region.Op.INTERSECT);
        return false;
    }

    public final int getRoundedCornerSizeByPosition(int i) {
        int i2 = (this.displayRotation + i) % 4;
        if (i2 == 0) {
            int i3 = this.roundedCornerTopSize;
            int i4 = this.roundedCornerBottomSize;
            return i3 < i4 ? i4 : i3;
        }
        if (i2 == 1) {
            return this.roundedCornerTopSize;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return this.roundedCornerBottomSize;
            }
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Incorrect position: "));
        }
        int i5 = this.roundedCornerTopSize;
        int i6 = this.roundedCornerBottomSize;
        return i5 < i6 ? i6 : i5;
    }

    @Override // com.android.systemui.DisplayCutoutBaseView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getParent().requestTransparentRegion(this);
        updateColors();
    }

    @Override // com.android.systemui.DisplayCutoutBaseView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int width;
        int width2;
        if (this.useInvertedAlphaColor) {
            canvas.drawColor(this.bgColor);
        }
        if (this.hasTopRoundedCorner || this.hasBottomRoundedCorner) {
            for (int i3 = 0; i3 < 4; i3++) {
                canvas.save();
                int i4 = (((i3 * 90) - (this.displayRotation * 90)) + 360) % 360;
                canvas.rotate(i4);
                if (i4 == 0 || i4 == 90) {
                    i = 0;
                } else {
                    if (i4 == 180) {
                        width2 = getWidth();
                    } else {
                        if (i4 != 270) {
                            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i4, "Incorrect degree: "));
                        }
                        width2 = getHeight();
                    }
                    i = -width2;
                }
                float f = i;
                if (i4 == 0) {
                    i2 = 0;
                } else {
                    if (i4 == 90) {
                        width = getWidth();
                    } else if (i4 != 180) {
                        if (i4 != 270) {
                            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i4, "Incorrect degree: "));
                        }
                        i2 = 0;
                    } else {
                        width = getHeight();
                    }
                    i2 = -width;
                }
                canvas.translate(f, i2);
                if (this.hasTopRoundedCorner && (i3 == 0 || i3 == 1)) {
                    drawRoundedCorner(canvas, this.roundedCornerDrawableTop, this.roundedCornerTopSize);
                } else if (this.hasBottomRoundedCorner && (i3 == 3 || i3 == 2)) {
                    drawRoundedCorner(canvas, this.roundedCornerDrawableBottom, this.roundedCornerBottomSize);
                }
                canvas.restore();
            }
        }
        super.onDraw(canvas);
        Paint paint = this.debugTransparentRegionPaint;
        if (paint != null) {
            canvas.drawRect(this.transparentRect, paint);
        }
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void onUpdate() {
        getParent().requestTransparentRegion(this);
    }

    public final void updateColors() {
        if (!this.debug) {
            getViewRootImpl().setDisplayDecoration(true);
        }
        this.cornerFilter = new PorterDuffColorFilter(this.color, PorterDuff.Mode.SRC_IN);
        if (this.useInvertedAlphaColor) {
            this.paint.set(this.clearPaint);
        } else {
            this.paint.setColor(this.color);
            this.paint.setStyle(Paint.Style.FILL);
        }
    }

    public final void updateRoundedCornerExistenceAndSize(int i, int i2, boolean z, boolean z2) {
        if (this.hasTopRoundedCorner == z && this.hasBottomRoundedCorner == z2 && this.roundedCornerTopSize == i && this.roundedCornerBottomSize == i2) {
            return;
        }
        this.hasTopRoundedCorner = z;
        this.hasBottomRoundedCorner = z2;
        this.roundedCornerTopSize = i;
        this.roundedCornerBottomSize = i2;
        Drawable drawable = this.roundedCornerDrawableTop;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i);
        }
        Drawable drawable2 = this.roundedCornerDrawableBottom;
        if (drawable2 != null) {
            int i3 = this.roundedCornerBottomSize;
            drawable2.setBounds(0, 0, i3, i3);
        }
        invalidate();
        requestLayout();
    }
}
