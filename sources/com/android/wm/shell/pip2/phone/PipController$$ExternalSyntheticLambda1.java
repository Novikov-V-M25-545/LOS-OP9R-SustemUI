package com.android.wm.shell.pip2.phone;

import android.window.DesktopExperienceFlags;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.pip.PipFlags;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ PipController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PipController pipController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        printWriter.println("PipController");
        printWriter.println("  PipUtils");
        String strConcat = "    ".concat("  ");
        printWriter.println("    isPipUmoExperienceEnabled=" + ((Boolean) PipFlags.isPipUmoExperienceEnabled$delegate.getValue()).booleanValue());
        printWriter.println("    isPip2ExperimentEnabled=" + PipFlags.Companion.isPip2ExperimentEnabled());
        printWriter.println(strConcat.concat("enablePip2=true"));
        printWriter.println(strConcat.concat("enablePip2OnTv=false"));
        printWriter.println(strConcat + "enableDwPip=" + DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue());
        pipController.mPipBoundsAlgorithm.dump$1("  ", printWriter);
        pipController.mPipBoundsState.dump$1("  ", printWriter);
        pipController.mPipDisplayLayoutState.dump(printWriter);
        PipTransitionState pipTransitionState = pipController.mPipTransitionState;
        pipTransitionState.getClass();
        printWriter.println("  PipTransitionState");
        printWriter.println("    mState=".concat(PipTransitionState.stateToString(pipTransitionState.mState)));
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    mInFixedRotation="), pipTransitionState.mInFixedRotation, printWriter, "    mIsDisplayChangeScheduled="), pipTransitionState.mIsDisplayChangeScheduled, printWriter);
    }
}
