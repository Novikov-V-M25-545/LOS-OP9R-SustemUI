package com.android.systemui.shared.statusbar.phone;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BarTransitions {
    public final BarBackgroundDrawable mBarBackground;
    public int mMode;

    public BarTransitions(View view, int i) {
        view.getClass();
        Context context = view.getContext();
        BarBackgroundDrawable barBackgroundDrawable = new BarBackgroundDrawable();
        barBackgroundDrawable.mMode = -1;
        barBackgroundDrawable.mOverrideAlpha = 1.0f;
        barBackgroundDrawable.mPaint = new Paint();
        context.getResources();
        barBackgroundDrawable.mOpaque = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        barBackgroundDrawable.mSemiTransparent = context.getColor(17171417);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorError});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        barBackgroundDrawable.mWarning = color;
        barBackgroundDrawable.mGradient = context.getDrawable(i);
        VarHandle.storeStoreFence();
        this.mBarBackground = barBackgroundDrawable;
        view.setBackground(barBackgroundDrawable);
    }

    public static String modeToString$1(int i) {
        if (i == 4) {
            return "MODE_OPAQUE";
        }
        if (i == 1) {
            return "MODE_SEMI_TRANSPARENT";
        }
        if (i == 2) {
            return "MODE_TRANSLUCENT";
        }
        if (i == 3) {
            return "MODE_LIGHTS_OUT";
        }
        if (i == 0) {
            return "MODE_TRANSPARENT";
        }
        if (i == 5) {
            return "MODE_WARNING";
        }
        if (i == 6) {
            return "MODE_LIGHTS_OUT_TRANSPARENT";
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown mode "));
    }

    public final void applyModeBackground(int i, boolean z) {
        BarBackgroundDrawable barBackgroundDrawable = this.mBarBackground;
        if (barBackgroundDrawable.mMode == i) {
            return;
        }
        barBackgroundDrawable.mMode = i;
        barBackgroundDrawable.mAnimating = z;
        if (z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            barBackgroundDrawable.mStartTime = jElapsedRealtime;
            barBackgroundDrawable.mEndTime = jElapsedRealtime + 200;
            barBackgroundDrawable.mGradientAlphaStart = barBackgroundDrawable.mGradientAlpha;
            barBackgroundDrawable.mColorStart = barBackgroundDrawable.mColor;
        }
        barBackgroundDrawable.invalidateSelf();
    }

    public abstract void onTransition(int i, int i2, boolean z);

    public final void transitionTo(int i, boolean z) {
        int i2 = this.mMode;
        if (i2 == i) {
            return;
        }
        this.mMode = i;
        onTransition(i2, i, z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BarBackgroundDrawable extends Drawable {
        public boolean mAnimating;
        public int mColor;
        public int mColorStart;
        public long mEndTime;
        public Rect mFrame;
        public Drawable mGradient;
        public int mGradientAlpha;
        public int mGradientAlphaStart;
        public int mMode;
        public int mOpaque;
        public float mOverrideAlpha;
        public Paint mPaint;
        public int mSemiTransparent;
        public long mStartTime;
        public PorterDuffColorFilter mTintFilter;
        public int mWarning;

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            int i = this.mMode;
            int i2 = i == 5 ? this.mWarning : (i == 2 || i == 1) ? this.mSemiTransparent : (i == 0 || i == 6) ? 0 : this.mOpaque;
            if (this.mAnimating) {
                if (SystemClock.elapsedRealtime() >= this.mEndTime) {
                    this.mAnimating = false;
                    this.mColor = i2;
                    this.mGradientAlpha = 0;
                } else {
                    long j = this.mStartTime;
                    float fMax = Math.max(0.0f, Math.min(((LinearInterpolator) Interpolators.LINEAR).getInterpolation((r3 - j) / (r5 - j)), 1.0f));
                    float f = 1.0f - fMax;
                    this.mGradientAlpha = (int) ((this.mGradientAlphaStart * f) + (0 * fMax));
                    this.mColor = Color.argb((int) ((Color.alpha(this.mColorStart) * f) + (Color.alpha(i2) * fMax)), (int) ((Color.red(this.mColorStart) * f) + (Color.red(i2) * fMax)), (int) ((Color.green(this.mColorStart) * f) + (Color.green(i2) * fMax)), (int) ((Color.blue(this.mColorStart) * f) + (fMax * Color.blue(i2))));
                }
            } else {
                this.mColor = i2;
                this.mGradientAlpha = 0;
            }
            int i3 = this.mGradientAlpha;
            if (i3 > 0) {
                this.mGradient.setAlpha(i3);
                this.mGradient.draw(canvas);
            }
            if (Color.alpha(this.mColor) > 0) {
                this.mPaint.setColor(this.mColor);
                PorterDuffColorFilter porterDuffColorFilter = this.mTintFilter;
                if (porterDuffColorFilter != null) {
                    this.mPaint.setColorFilter(porterDuffColorFilter);
                }
                this.mPaint.setAlpha((int) (Color.alpha(this.mColor) * this.mOverrideAlpha));
                Rect rect = this.mFrame;
                if (rect != null) {
                    canvas.drawRect(rect, this.mPaint);
                } else {
                    canvas.drawPaint(this.mPaint);
                }
            }
            if (this.mAnimating) {
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public final void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            this.mGradient.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public final void setTint(int i) {
            PorterDuffColorFilter porterDuffColorFilter = this.mTintFilter;
            PorterDuff.Mode mode = porterDuffColorFilter == null ? PorterDuff.Mode.SRC_IN : porterDuffColorFilter.getMode();
            PorterDuffColorFilter porterDuffColorFilter2 = this.mTintFilter;
            if (porterDuffColorFilter2 == null || porterDuffColorFilter2.getColor() != i) {
                this.mTintFilter = new PorterDuffColorFilter(i, mode);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public final void setTintMode(PorterDuff.Mode mode) {
            PorterDuffColorFilter porterDuffColorFilter = this.mTintFilter;
            int color = porterDuffColorFilter == null ? 0 : porterDuffColorFilter.getColor();
            PorterDuffColorFilter porterDuffColorFilter2 = this.mTintFilter;
            if (porterDuffColorFilter2 == null || porterDuffColorFilter2.getMode() != mode) {
                this.mTintFilter = new PorterDuffColorFilter(color, mode);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(ColorFilter colorFilter) {
        }
    }
}
