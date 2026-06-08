package com.android.systemui.statusbar.phone;

import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1 implements Runnable {
    public /* synthetic */ ActivityTransitionAnimator.Controller $animController;
    public /* synthetic */ boolean $animate;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ ActivityStartOptions $options;
    public /* synthetic */ UserHandle $userHandle;
    public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((AssistManager) this.this$0.assistManagerLazy.get()).hideAssist();
        Intent intent = this.$intent;
        intent.setFlags((intent.getFlags() & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0 ? 268435456 : 335544320);
        this.$intent.addFlags(this.$options.getFlags());
        int[] iArr = {-96};
        ActivityStartOptions activityStartOptions = this.$options;
        Intent intent2 = this.$intent;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.this$0;
        UserHandle userHandle = this.$userHandle;
        LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 = new LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0();
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$0 = activityStartOptions;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$1 = intent2;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$2 = iArr;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$3 = legacyActivityStarterInternalImpl;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$4 = userHandle;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
        ActivityTransitionAnimator activityTransitionAnimator = legacyActivityStarterInternalImpl.activityTransitionAnimator;
        ActivityTransitionAnimator.Controller controller = this.$animController;
        boolean z = this.$animate;
        String str = intent2.getPackage();
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl2 = this.this$0;
        LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda1 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda1 = new LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda1();
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda1.f$0 = legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda1.f$1 = legacyActivityStarterInternalImpl2;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.startIntentWithAnimation$default(activityTransitionAnimator, controller, z, str, legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda1);
        ActivityStarter.Callback callback = this.$options.getCallback();
        if (callback != null) {
            callback.onActivityStarted(iArr[0]);
        }
    }
}
