package com.android.systemui.scrim;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.scrim.ScrimDrawable;
import com.android.systemui.shade.DispatchTouchLogger;
import com.android.systemui.shade.DispatchTouchLogger$$ExternalSyntheticLambda0;
import com.android.systemui.shade.TouchLogger;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ScrimView extends View {
    public static final boolean isDebugLoggable;
    public boolean mBlendWithMainColor;
    public PorterDuffColorFilter mColorFilter;
    public final Object mColorLock;
    public final ColorExtractor.GradientColors mColors;
    public Drawable mDrawable;
    public Rect mDrawableBounds;
    public final ProfileInstallReceiver$$ExternalSyntheticLambda0 mExecutor;
    public final Looper mExecutorLooper;
    public String mScrimName;
    public int mTintColor;
    public float mViewAlpha;

    static {
        isDebugLoggable = Build.IS_ENG || Log.isLoggable("ScrimView", 3);
    }

    public ScrimView(Context context) {
        this(context, null);
    }

    public final boolean canReceivePointerEvents() {
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        String str = this.mScrimName;
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        DispatchTouchLogger dispatchTouchLogger = TouchLogger.touchLogger;
        if (dispatchTouchLogger != null) {
            LogBuffer logBuffer = dispatchTouchLogger.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            DispatchTouchLogger$$ExternalSyntheticLambda0 dispatchTouchLogger$$ExternalSyntheticLambda0 = new DispatchTouchLogger$$ExternalSyntheticLambda0();
            dispatchTouchLogger$$ExternalSyntheticLambda0.f$0 = dispatchTouchLogger;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade.touch", logLevel, dispatchTouchLogger$$ExternalSyntheticLambda0, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.int1 = motionEvent.getAction();
            logMessageImpl.long1 = motionEvent.getDownTime();
            logMessageImpl.bool1 = zDispatchTouchEvent;
            logBuffer.commit(logMessageObtain);
        }
        return zDispatchTouchEvent;
    }

    public final void executeOnExecutor(Runnable runnable) {
        if (this.mExecutor == null || Looper.myLooper() == this.mExecutorLooper) {
            runnable.run();
        } else {
            this.mExecutor.getClass();
            runnable.run();
        }
    }

    public Drawable getDrawable() {
        return this.mDrawable;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (drawable == this.mDrawable) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.mDrawable.getAlpha() > 0) {
            Resources resources = getResources();
            Drawable drawable = this.mDrawable;
            if (drawable instanceof ScrimDrawable) {
                ((ScrimDrawable) drawable).mShouldUseLargeScreenSize = resources.getBoolean(R.bool.config_use_large_screen_shade_header);
            }
            this.mDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.mDrawableBounds;
        if (rect != null) {
            this.mDrawable.setBounds(rect);
        } else if (z) {
            this.mDrawable.setBounds(i, i2, i3, i4);
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setClickable(boolean z) {
        ScrimView$$ExternalSyntheticLambda3 scrimView$$ExternalSyntheticLambda3 = new ScrimView$$ExternalSyntheticLambda3();
        scrimView$$ExternalSyntheticLambda3.f$0 = this;
        scrimView$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda3);
    }

    public final void setColors(ColorExtractor.GradientColors gradientColors, boolean z) {
        if (gradientColors == null) {
            throw new IllegalArgumentException("Colors cannot be null");
        }
        ScrimView$$ExternalSyntheticLambda1 scrimView$$ExternalSyntheticLambda1 = new ScrimView$$ExternalSyntheticLambda1();
        scrimView$$ExternalSyntheticLambda1.f$0 = this;
        scrimView$$ExternalSyntheticLambda1.f$1 = gradientColors;
        scrimView$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda1);
    }

    public final void setCornerRadius(int i) {
        Drawable drawable = this.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ScrimDrawable scrimDrawable = (ScrimDrawable) drawable;
            float f = i;
            if (f == scrimDrawable.mCornerRadius) {
                return;
            }
            scrimDrawable.mCornerRadius = f;
            ScrimDrawable.ConcaveInfo concaveInfo = scrimDrawable.mConcaveInfo;
            scrimDrawable.invalidateSelf();
        }
    }

    public void setDrawable(Drawable drawable) {
        ScrimView$$ExternalSyntheticLambda5 scrimView$$ExternalSyntheticLambda5 = new ScrimView$$ExternalSyntheticLambda5();
        scrimView$$ExternalSyntheticLambda5.f$0 = this;
        scrimView$$ExternalSyntheticLambda5.f$1 = drawable;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda5);
    }

    public final void setTint(int i) {
        ScrimView$$ExternalSyntheticLambda4 scrimView$$ExternalSyntheticLambda4 = new ScrimView$$ExternalSyntheticLambda4();
        scrimView$$ExternalSyntheticLambda4.f$0 = this;
        scrimView$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda4);
    }

    public final void setViewAlpha(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("alpha cannot be NaN: " + f);
        }
        ScrimView$$ExternalSyntheticLambda2 scrimView$$ExternalSyntheticLambda2 = new ScrimView$$ExternalSyntheticLambda2();
        scrimView$$ExternalSyntheticLambda2.f$0 = this;
        scrimView$$ExternalSyntheticLambda2.f$1 = f;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda2);
    }

    public final void updateColorWithTint(boolean z) {
        Drawable drawable = this.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ScrimDrawable scrimDrawable = (ScrimDrawable) drawable;
            float fAlpha = Color.alpha(this.mTintColor) / 255.0f;
            int iBlendARGB = this.mTintColor;
            if (this.mBlendWithMainColor) {
                iBlendARGB = ColorUtils.blendARGB(this.mColors.getMainColor(), fAlpha, this.mTintColor);
            }
            scrimDrawable.setColor(iBlendARGB, z);
            return;
        }
        if (Color.alpha(this.mTintColor) != 0) {
            PorterDuffColorFilter porterDuffColorFilter = this.mColorFilter;
            PorterDuff.Mode mode = porterDuffColorFilter == null ? PorterDuff.Mode.SRC_OVER : porterDuffColorFilter.getMode();
            PorterDuffColorFilter porterDuffColorFilter2 = this.mColorFilter;
            if (porterDuffColorFilter2 == null || porterDuffColorFilter2.getColor() != this.mTintColor) {
                this.mColorFilter = new PorterDuffColorFilter(this.mTintColor, mode);
            }
        } else {
            this.mColorFilter = null;
        }
        this.mDrawable.setColorFilter(this.mColorFilter);
        this.mDrawable.invalidateSelf();
    }

    public ScrimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ScrimView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mColorLock = new Object();
        new ColorExtractor.GradientColors();
        this.mViewAlpha = 1.0f;
        this.mBlendWithMainColor = true;
        setFocusable(false);
        setImportantForAccessibility(2);
        ScrimDrawable scrimDrawable = new ScrimDrawable();
        this.mDrawable = scrimDrawable;
        scrimDrawable.setCallback(this);
        this.mColors = new ColorExtractor.GradientColors();
        this.mExecutorLooper = Looper.myLooper();
        this.mExecutor = new ProfileInstallReceiver$$ExternalSyntheticLambda0();
        ScrimView$$ExternalSyntheticLambda0 scrimView$$ExternalSyntheticLambda0 = new ScrimView$$ExternalSyntheticLambda0();
        scrimView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executeOnExecutor(scrimView$$ExternalSyntheticLambda0);
    }
}
