package com.android.systemui.statusbar;

import android.app.ActivityManager;
import android.content.res.Resources;
import android.gui.EarlyWakeupInfo;
import android.os.Binder;
import android.os.Build;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.CrossWindowBlurListeners;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.systemui.DisplayCutoutBaseView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BlurUtils implements Dumpable {
    public SyncRtSurfaceTransactionApplier _transactionApplier = new SyncRtSurfaceTransactionApplier((View) null);
    public final CrossWindowBlurListeners crossWindowBlurListeners;
    public boolean earlyWakeupEnabled;
    public final EarlyWakeupInfo earlyWakeupInfo;
    public int lastAppliedBlur;
    public ViewRootImpl lastTargetViewRootImpl;
    public final float maxBlurRadius;
    public final float minBlurRadius;
    public boolean persistentEarlyWakeupRequired;
    public static final String PREPARE_BLUR_TRACE_NAME = BlurUtils.class.getName().concat("::prepareBlur");
    public static final String APPLY_BLUR_TRACE_NAME = BlurUtils.class.getName().concat("::applyBlur");
    public static final String SET_PERSISTENT_EARLY_WAKEUP_TRACE_NAME = BlurUtils.class.getName().concat("::setPersistentEarlyWakeup");

    static {
        boolean z = Build.IS_ENG;
    }

    public BlurUtils(Resources resources, BlurConfig blurConfig, CrossWindowBlurListeners crossWindowBlurListeners, DumpManager dumpManager) {
        this.crossWindowBlurListeners = crossWindowBlurListeners;
        this.minBlurRadius = resources.getDimensionPixelSize(R.dimen.min_window_blur_radius);
        this.maxBlurRadius = blurConfig.maxBlurRadiusPx;
        EarlyWakeupInfo earlyWakeupInfo = new EarlyWakeupInfo();
        this.earlyWakeupInfo = earlyWakeupInfo;
        dumpManager.registerDumpable(this);
        earlyWakeupInfo.token = new Binder();
    }

    public final void applyBlur(ViewRootImpl viewRootImpl, int i, boolean z, float f) {
        if (viewRootImpl == null || !viewRootImpl.getSurfaceControl().isValid()) {
            return;
        }
        if (!Intrinsics.areEqual(this.lastTargetViewRootImpl, viewRootImpl)) {
            this._transactionApplier = new SyncRtSurfaceTransactionApplier(viewRootImpl.getView());
            this.lastTargetViewRootImpl = viewRootImpl;
        }
        SyncRtSurfaceTransactionApplier.SurfaceParams.Builder builder = new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(viewRootImpl.getSurfaceControl());
        if (supportsBlursOnWindows() || (CrossWindowBlurListeners.CROSS_WINDOW_BLUR_SUPPORTED && ActivityManager.isHighEndGfx() && !SystemProperties.getBoolean("persist.sysui.disableBlur", false) && this.lastAppliedBlur > 0 && i == 0)) {
            builder.withBackgroundBlurRadius(i);
            builder.withBackgroundBlurScale(f);
            int i2 = this.lastAppliedBlur;
            String str = APPLY_BLUR_TRACE_NAME;
            if (i2 == 0 && i != 0) {
                Trace.instantForTrack(4096L, "BlurUtils", "notifyRendererForGpuLoadUp");
                viewRootImpl.notifyRendererForGpuLoadUp("applyBlur");
                if (!this.earlyWakeupEnabled) {
                    this.earlyWakeupInfo.trace = str;
                    Trace.asyncTraceForTrackBegin(4096L, "BlurUtils", "earlyWakeupStartNextFrame", 0);
                    Trace.instantForTrack(4096L, "BlurUtils", "earlyWakeupStartNextFrame");
                    builder.withEarlyWakeupStart(this.earlyWakeupInfo);
                    this.earlyWakeupEnabled = true;
                }
            }
            if (this.earlyWakeupEnabled && this.lastAppliedBlur != 0 && i == 0 && !this.persistentEarlyWakeupRequired) {
                this.earlyWakeupInfo.trace = str;
                Trace.asyncTraceForTrackEnd(4096L, "BlurUtils", 0);
                Trace.instantForTrack(4096L, "BlurUtils", "earlyWakeupEndNextFrame");
                builder.withEarlyWakeupEnd(this.earlyWakeupInfo);
                this.earlyWakeupEnabled = false;
            }
            this.lastAppliedBlur = i;
        }
        builder.withOpaque(z);
        this._transactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{builder.build()});
    }

    public final float blurRadiusOfRatio(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return MathUtils.lerp(this.minBlurRadius, this.maxBlurRadius, f);
    }

    public SurfaceControl.Transaction createTransaction() {
        return new SurfaceControl.Transaction();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("BlurUtils:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("minBlurRadius: " + this.minBlurRadius);
        indentingPrintWriter.println("maxBlurRadius: " + this.maxBlurRadius);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("supportsBlursOnWindows: ", supportsBlursOnWindows(), indentingPrintWriter);
        indentingPrintWriter.println("CROSS_WINDOW_BLUR_SUPPORTED: " + CrossWindowBlurListeners.CROSS_WINDOW_BLUR_SUPPORTED);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("isHighEndGfx: ", ActivityManager.isHighEndGfx(), indentingPrintWriter);
    }

    public final void immediateEarlyWakeupStart(String str) {
        this.earlyWakeupInfo.trace = str;
        Trace.asyncTraceForTrackBegin(4096L, "BlurUtils", "immediateEarlyWakeupStart", 0);
        Trace.instantForTrack(4096L, "BlurUtils", "immediateEarlyWakeupStart");
        createTransaction().setEarlyWakeupStart(this.earlyWakeupInfo).apply();
        this.earlyWakeupEnabled = true;
    }

    public final boolean supportsBlursOnWindows() {
        CrossWindowBlurListeners crossWindowBlurListeners;
        return CrossWindowBlurListeners.CROSS_WINDOW_BLUR_SUPPORTED && ActivityManager.isHighEndGfx() && !SystemProperties.getBoolean("persist.sysui.disableBlur", false) && (crossWindowBlurListeners = this.crossWindowBlurListeners) != null && crossWindowBlurListeners.isCrossWindowBlurEnabled();
    }

    public static /* synthetic */ void getTransactionApplier$annotations() {
    }
}
