package com.android.systemui.shade;

import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.phone.TapAgainView;
import com.android.systemui.statusbar.phone.TapAgainViewController;
import com.android.systemui.statusbar.phone.TapAgainViewController$$ExternalSyntheticLambda0;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda10 implements FalsingManager.FalsingTapListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.systemui.plugins.FalsingManager.FalsingTapListener
    public final void onAdditionalTapRequired() {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        StatusBarStateControllerImpl statusBarStateControllerImpl = notificationPanelViewController.mStatusBarStateController;
        if (statusBarStateControllerImpl.mState == 2) {
            TapAgainViewController tapAgainViewController = notificationPanelViewController.mTapAgainViewController;
            ExecutorImpl.ExecutionToken executionToken = tapAgainViewController.mHideCanceler;
            if (executionToken != null) {
                executionToken.run();
            }
            ((TapAgainView) tapAgainViewController.mView).animateIn();
            DelayableExecutor delayableExecutor = tapAgainViewController.mDelayableExecutor;
            TapAgainViewController$$ExternalSyntheticLambda0 tapAgainViewController$$ExternalSyntheticLambda0 = new TapAgainViewController$$ExternalSyntheticLambda0();
            tapAgainViewController$$ExternalSyntheticLambda0.f$0 = tapAgainViewController;
            VarHandle.storeStoreFence();
            tapAgainViewController.mHideCanceler = delayableExecutor.executeDelayed(tapAgainViewController$$ExternalSyntheticLambda0, tapAgainViewController.mDoubleTapTimeMs);
        } else {
            notificationPanelViewController.mKeyguardIndicationController.showTransientIndication(R.string.notification_tap_again);
        }
        if (statusBarStateControllerImpl.mIsDozing) {
            return;
        }
        notificationPanelViewController.performHapticFeedback(17);
    }
}
