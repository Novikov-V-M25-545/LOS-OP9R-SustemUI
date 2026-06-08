package com.android.launcher3.icons;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FastBitmapDrawable extends Drawable implements Drawable.Callback {
    public static final Interpolator ACCEL = new AccelerateInterpolator();
    public static final Interpolator DEACCEL = new DecelerateInterpolator();
    public static final Interpolator HOVER_EMPHASIZED_DECELERATE_INTERPOLATOR = new PathInterpolator(0.05f, 0.7f, 0.1f, 1.0f);
    public static final FastBitmapDrawable$Companion$SCALE$1 SCALE = new FastBitmapDrawable$Companion$SCALE$1("scale");
    public final Drawable badge;
    public final BitmapInfo bitmapInfo;
    public final int creationFlags;
    public final FastBitmapDrawableDelegate delegate;
    public final FastBitmapDrawableDelegate.DelegateFactory delegateFactory;
    public final float disabledAlpha;
    public final boolean hoverScaleEnabledForDisplay;
    public final IconShape iconShape;
    public boolean isAnimationEnabled;
    public boolean isHovered;
    public boolean isPressed;
    public final Paint paint;
    public int paintAlpha;
    public ColorFilter paintFilter;
    public float scale;
    public ObjectAnimator scaleAnimation;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FastBitmapConstantState extends Drawable.ConstantState {
        public Drawable.ConstantState badgeConstantState;
        public BitmapInfo bitmapInfo;
        public int creationFlags;
        public FastBitmapDrawableDelegate.DelegateFactory delegateFactory;
        public float disabledAlpha;
        public IconShape iconShape;
        public int level;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastBitmapConstantState)) {
                return false;
            }
            FastBitmapConstantState fastBitmapConstantState = (FastBitmapConstantState) obj;
            return Intrinsics.areEqual(this.bitmapInfo, fastBitmapConstantState.bitmapInfo) && Intrinsics.areEqual(this.badgeConstantState, fastBitmapConstantState.badgeConstantState) && Intrinsics.areEqual(this.iconShape, fastBitmapConstantState.iconShape) && this.creationFlags == fastBitmapConstantState.creationFlags && Float.compare(this.disabledAlpha, fastBitmapConstantState.disabledAlpha) == 0 && Intrinsics.areEqual(this.delegateFactory, fastBitmapConstantState.delegateFactory) && this.level == fastBitmapConstantState.level;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        public final int hashCode() {
            int iM = TransitionData$$ExternalSyntheticOutline0.m(this.bitmapInfo.hashCode() * 31, 31, false);
            Drawable.ConstantState constantState = this.badgeConstantState;
            return Integer.hashCode(this.level) + ((this.delegateFactory.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.creationFlags, (this.iconShape.hashCode() + ((iM + (constantState != null ? constantState.hashCode() : 0)) * 31)) * 31, 31), this.disabledAlpha, 31)) * 31);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            BitmapInfo bitmapInfo = this.bitmapInfo;
            IconShape iconShape = this.iconShape;
            FastBitmapDrawableDelegate.DelegateFactory delegateFactory = this.delegateFactory;
            int i = this.creationFlags;
            Drawable.ConstantState constantState = this.badgeConstantState;
            FastBitmapDrawable fastBitmapDrawable = new FastBitmapDrawable(bitmapInfo, iconShape, delegateFactory, i, this.disabledAlpha, constantState != null ? constantState.newDrawable() : null);
            fastBitmapDrawable.setLevel(this.level);
            return fastBitmapDrawable;
        }

        public final String toString() {
            BitmapInfo bitmapInfo = this.bitmapInfo;
            Drawable.ConstantState constantState = this.badgeConstantState;
            IconShape iconShape = this.iconShape;
            int i = this.creationFlags;
            float f = this.disabledAlpha;
            FastBitmapDrawableDelegate.DelegateFactory delegateFactory = this.delegateFactory;
            int i2 = this.level;
            StringBuilder sb = new StringBuilder("FastBitmapConstantState(bitmapInfo=");
            sb.append(bitmapInfo);
            sb.append(", isDisabled=false, badgeConstantState=");
            sb.append(constantState);
            sb.append(", iconShape=");
            sb.append(iconShape);
            sb.append(", creationFlags=");
            sb.append(i);
            sb.append(", disabledAlpha=");
            sb.append(f);
            sb.append(", delegateFactory=");
            sb.append(delegateFactory);
            sb.append(", level=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i2, ")");
        }
    }

    public FastBitmapDrawable(BitmapInfo bitmapInfo, IconShape iconShape, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, int i, float f, Drawable drawable) {
        this.iconShape = iconShape;
        this.delegateFactory = delegateFactory;
        this.creationFlags = i;
        this.disabledAlpha = f;
        this.badge = drawable;
        bitmapInfo = bitmapInfo == null ? BitmapInfo.LOW_RES_INFO : bitmapInfo;
        this.bitmapInfo = bitmapInfo;
        this.isAnimationEnabled = true;
        Paint paint = new Paint(3);
        this.paint = paint;
        this.delegate = delegateFactory.newDelegate(bitmapInfo, iconShape, paint, this);
        this.hoverScaleEnabledForDisplay = true;
        this.scale = 1.0f;
        this.paintAlpha = 255;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.scale == 1.0f) {
            this.delegate.drawContent(this.bitmapInfo, this.iconShape, canvas, getBounds(), this.paint);
            Drawable drawable = this.badge;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        int iSave = canvas.save();
        Rect bounds = getBounds();
        float f = this.scale;
        canvas.scale(f, f, bounds.exactCenterX(), bounds.exactCenterY());
        this.delegate.drawContent(this.bitmapInfo, this.iconShape, canvas, bounds, this.paint);
        Drawable drawable2 = this.badge;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.paintAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.paint.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        BitmapInfo bitmapInfo = this.bitmapInfo;
        Drawable drawable = this.badge;
        Drawable.ConstantState constantState = drawable != null ? drawable.getConstantState() : null;
        IconShape iconShape = this.iconShape;
        int i = this.creationFlags;
        float f = this.disabledAlpha;
        FastBitmapDrawableDelegate.DelegateFactory delegateFactory = this.delegateFactory;
        int level = getLevel();
        FastBitmapConstantState fastBitmapConstantState = new FastBitmapConstantState();
        fastBitmapConstantState.bitmapInfo = bitmapInfo;
        fastBitmapConstantState.badgeConstantState = constantState;
        fastBitmapConstantState.iconShape = iconShape;
        fastBitmapConstantState.creationFlags = i;
        fastBitmapConstantState.disabledAlpha = f;
        fastBitmapConstantState.delegateFactory = delegateFactory;
        fastBitmapConstantState.level = level;
        VarHandle.storeStoreFence();
        return fastBitmapConstantState;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.bitmapInfo.icon.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.bitmapInfo.icon.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.badge) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.badge;
        if (drawable != null) {
            float f = BaseIconFactory.LEGACY_ICON_SCALE;
            int iWidth = (int) (rect.width() * 0.444f);
            int i = rect.right;
            int i2 = rect.bottom;
            drawable.setBounds(i - iWidth, i2 - iWidth, i, i2);
        }
        this.delegate.getClass();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        this.delegate.getClass();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        if (this.isAnimationEnabled) {
            int length = iArr.length;
            int i = 0;
            boolean z2 = false;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                int i2 = iArr[i];
                if (i2 == 16842919) {
                    z = true;
                    break;
                }
                if (i2 == 16843623 && this.hoverScaleEnabledForDisplay) {
                    z2 = true;
                }
                i++;
            }
            if (this.isPressed != z || this.isHovered != z2) {
                ObjectAnimator objectAnimator = this.scaleAnimation;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                float f = 1.1f;
                if (!z && !z2) {
                    f = 1.0f;
                }
                if (this.scale != f) {
                    if (isVisible()) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, SCALE, f);
                        objectAnimatorOfFloat.setDuration(z != this.isPressed ? 200L : 300L);
                        objectAnimatorOfFloat.setInterpolator(z != this.isPressed ? z ? ACCEL : DEACCEL : HOVER_EMPHASIZED_DECELERATE_INTERPOLATOR);
                        this.scaleAnimation = objectAnimatorOfFloat;
                        objectAnimatorOfFloat.start();
                    } else {
                        this.scale = f;
                        invalidateSelf();
                    }
                }
                this.isPressed = z;
                this.isHovered = z2;
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable == this.badge) {
            scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.paintAlpha != i) {
            this.paintAlpha = i;
            this.paint.setAlpha(i);
            invalidateSelf();
            Drawable drawable = this.badge;
            if (drawable != null) {
                drawable.setAlpha(i);
            }
            this.delegate.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.paintFilter = colorFilter;
        ColorFilter colorFilter2 = this.paintFilter;
        this.paint.setColorFilter(colorFilter2);
        Drawable drawable = this.badge;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter2);
        }
        this.delegate.updateFilter(colorFilter2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.paint.setFilterBitmap(z);
        this.paint.setAntiAlias(z);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        this.delegate.onVisibilityChanged(z);
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static ColorFilter getDisabledColorFilter(float f) {
            ColorMatrix colorMatrix = new ColorMatrix();
            ColorMatrix colorMatrix2 = new ColorMatrix();
            colorMatrix2.setSaturation(0.0f);
            float[] array = colorMatrix.getArray();
            array[0] = 0.5f;
            array[6] = 0.5f;
            array[12] = 0.5f;
            float f2 = 127;
            array[4] = f2;
            array[9] = f2;
            array[14] = f2;
            array[18] = f;
            colorMatrix2.preConcat(colorMatrix);
            return new ColorMatrixColorFilter(colorMatrix2);
        }

        public static /* synthetic */ void getHOVERED_SCALE$annotations() {
        }

        public static /* synthetic */ void getPRESSED_SCALE$annotations() {
        }

        public static /* synthetic */ void getSCALE$annotations() {
        }
    }

    public static /* synthetic */ void getScaleAnimation$annotations() {
    }

    public static /* synthetic */ void isHovered$annotations() {
    }

    public static /* synthetic */ void isPressed$annotations() {
    }
}
