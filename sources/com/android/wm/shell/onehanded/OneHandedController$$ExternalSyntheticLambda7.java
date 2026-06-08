package com.android.wm.shell.onehanded;

import com.android.systemui.wmshell.WMShell;
import com.android.systemui.wmshell.WMShell$11$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedController$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OneHandedController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OneHandedController oneHandedController = (OneHandedController) obj;
                ShellController shellController = oneHandedController.mShellController;
                ShellCommandHandler shellCommandHandler = oneHandedController.mShellCommandHandler;
                OneHandedController$$ExternalSyntheticLambda8 oneHandedController$$ExternalSyntheticLambda8 = new OneHandedController$$ExternalSyntheticLambda8();
                oneHandedController$$ExternalSyntheticLambda8.f$0 = oneHandedController;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(oneHandedController$$ExternalSyntheticLambda8, oneHandedController);
                DisplayController displayController = oneHandedController.mDisplayController;
                displayController.addDisplayWindowListener(oneHandedController.mDisplaysChangedListener);
                displayController.addDisplayChangingController(oneHandedController);
                OneHandedTouchHandler oneHandedTouchHandler = oneHandedController.mTouchHandler;
                OneHandedController$$ExternalSyntheticLambda11 oneHandedController$$ExternalSyntheticLambda11 = new OneHandedController$$ExternalSyntheticLambda11();
                oneHandedController$$ExternalSyntheticLambda11.f$0 = oneHandedController;
                VarHandle.storeStoreFence();
                oneHandedTouchHandler.mTouchEventCallback = oneHandedController$$ExternalSyntheticLambda11;
                OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = oneHandedController.mDisplayAreaOrganizer;
                oneHandedDisplayAreaOrganizer.mTransitionCallbacks.add(oneHandedTouchHandler);
                OneHandedTutorialHandler oneHandedTutorialHandler = oneHandedController.mTutorialHandler;
                oneHandedDisplayAreaOrganizer.mTransitionCallbacks.add(oneHandedTutorialHandler);
                oneHandedDisplayAreaOrganizer.mTransitionCallbacks.add(oneHandedController.mTransitionCallBack);
                if (oneHandedController.mTaskChangeToExit) {
                    oneHandedController.mTaskStackListener.addListener(oneHandedController.mTaskStackListenerCallback);
                }
                oneHandedController.registerSettingObservers(oneHandedController.mUserId);
                OneHandedTimeoutHandler oneHandedTimeoutHandler = oneHandedController.mTimeoutHandler;
                OneHandedController$$ExternalSyntheticLambda10 oneHandedController$$ExternalSyntheticLambda10 = new OneHandedController$$ExternalSyntheticLambda10();
                oneHandedController$$ExternalSyntheticLambda10.f$0 = oneHandedController;
                VarHandle.storeStoreFence();
                oneHandedTimeoutHandler.mListeners.add(oneHandedController$$ExternalSyntheticLambda10);
                oneHandedController.updateSettings();
                oneHandedController.updateDisplayLayout(oneHandedController.mContext.getDisplayId());
                oneHandedController.mAccessibilityManager.addAccessibilityStateChangeListener(oneHandedController.mAccessibilityStateChangeListener);
                oneHandedController.mState.mStateChangeListeners.add(oneHandedTutorialHandler);
                shellController.addConfigurationChangeListener(oneHandedController);
                shellController.addKeyguardChangeListener(oneHandedController);
                shellController.addUserChangeListener(oneHandedController);
                OneHandedController$$ExternalSyntheticLambda9 oneHandedController$$ExternalSyntheticLambda9 = new OneHandedController$$ExternalSyntheticLambda9();
                oneHandedController$$ExternalSyntheticLambda9.f$0 = oneHandedController;
                VarHandle.storeStoreFence();
                shellController.addExternalInterface("com.android.wm.shell.onehanded.IOneHanded", oneHandedController$$ExternalSyntheticLambda9, oneHandedController);
                break;
            case 1:
                ((OneHandedController) obj).startOneHanded();
                break;
            case 2:
                ((OneHandedController) obj).stopOneHanded();
                break;
            case 3:
                WMShell.AnonymousClass10 anonymousClass10 = ((OneHandedController) obj).mEventCallback;
                Executor executor = anonymousClass10.this$0.mSysUiMainExecutor;
                WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(3);
                wMShell$11$$ExternalSyntheticLambda0.f$0 = anonymousClass10;
                VarHandle.storeStoreFence();
                executor.execute(wMShell$11$$ExternalSyntheticLambda0);
                break;
            case 4:
                ((OneHandedController) obj).onActivatedActionChanged();
                break;
            case 5:
                ((OneHandedController) obj).onEnabledSettingChanged();
                break;
            case 6:
                ((OneHandedController) obj).onSwipeToNotificationEnabledChanged();
                break;
            case 7:
                ((OneHandedController) obj).onShortcutEnabledChanged();
                break;
            default:
                ((OneHandedController.OneHandedImpl) obj).this$0.stopOneHanded();
                break;
        }
    }
}
