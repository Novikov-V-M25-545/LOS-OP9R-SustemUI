package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ boolean $deferred;
    public /* synthetic */ boolean $dismissShade;
    public /* synthetic */ Runnable $runnable;
    public /* synthetic */ boolean $willAnimateOnKeyguard;
    public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        boolean z = this.$dismissShade;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.this$0;
        if (this.$runnable != null) {
            boolean z2 = legacyActivityStarterInternalImpl.communalSettingsInteractor.isCommunalFlagEnabled() && ((Boolean) legacyActivityStarterInternalImpl.communalSceneInteractor.isCommunalVisible.$$delegate_0.getValue()).booleanValue() && z;
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) legacyActivityStarterInternalImpl.keyguardStateController;
            if (!keyguardStateControllerImpl.mShowing || !keyguardStateControllerImpl.mOccluded || legacyActivityStarterInternalImpl.isCommunalWidgetLaunch() || z2) {
                ((ExecutorImpl) legacyActivityStarterInternalImpl.mainExecutor).execute(this.$runnable);
            } else {
                ((StatusBarKeyguardViewManager) legacyActivityStarterInternalImpl.statusBarKeyguardViewManagerLazy.get()).mAfterKeyguardGoneRunnables.add(this.$runnable);
            }
        }
        if (z) {
            ((ShadeController) legacyActivityStarterInternalImpl.shadeControllerLazy.get()).collapseShadeForActivityStart();
        }
        return this.$deferred;
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return this.$willAnimateOnKeyguard;
    }
}
