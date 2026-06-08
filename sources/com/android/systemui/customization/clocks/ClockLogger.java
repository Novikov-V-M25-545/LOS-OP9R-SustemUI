package com.android.systemui.customization.clocks;

import android.view.View;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRect;
import kotlin.collections.ArrayDeque;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockLogger extends Logger {
    public static final LogcatOnlyMessageBuffer DEFAULT_MESSAGE_BUFFER = new LogcatOnlyMessageBuffer(LogLevel.INFO);
    public static final ClockLogger INIT_LOGGER;
    public float loggedAlpha;
    public final View view;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static String getSpecText(int i) {
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            return "(" + size + ", " + (mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? String.valueOf(mode) : "EXACTLY" : "UNSPECIFIED" : "AT MOST") + ")";
        }

        public static String getVisText(int i) {
            return i != 0 ? i != 4 ? i != 8 ? String.valueOf(i) : "GONE" : "INVISIBLE" : "VISIBLE";
        }
    }

    static {
        new ArrayDeque(4);
        INIT_LOGGER = new ClockLogger(null, new LogcatOnlyMessageBuffer(LogLevel.ERROR), "CLOCK_INIT");
    }

    public ClockLogger(View view, MessageBuffer messageBuffer, String str) {
        super(messageBuffer, str);
        this.view = view;
        this.loggedAlpha = 1000.0f;
    }

    /* JADX INFO: renamed from: animateFidget-wKagnMU, reason: not valid java name */
    public final void m963animateFidgetwKagnMU(long j, boolean z) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(10);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(VPointF.m2432toLongimpl(j));
        logMessageObtain.setBool1(z);
        getBuffer().commit(logMessageObtain);
    }

    public final void invalidate() {
        View view = this.view;
        if (((view != null ? view.mPrivateFlags : 0) & 32) <= 0 || view == null || view.getVisibility() != 0) {
            return;
        }
        Logger.d$default(this, "invalidate()", null, 2, null);
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(6);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setLong1(VRect.m2471toLongimpl(VRect.m2455constructorimpl(i, i2, i3, i4)));
        getBuffer().commit(logMessageObtain);
    }

    public final void onMeasure(int i, int i2) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(3);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        getBuffer().commit(logMessageObtain);
    }

    public final void setAlpha(float f) {
        if (Math.abs(this.loggedAlpha - f) >= ((f <= 0.0f || f >= 1.0f) ? 0.001f : 0.5f)) {
            this.loggedAlpha = f;
            LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, new ClockLogger$$ExternalSyntheticLambda0(2), null);
            logMessageObtain.setDouble1(f);
            getBuffer().commit(logMessageObtain);
        }
    }

    public final void setVisibility(int i) {
        View view = this.view;
        if (view == null || i != view.getVisibility()) {
            ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(1);
            LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i);
            getBuffer().commit(logMessageObtain);
        }
    }
}
