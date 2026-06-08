package com.android.wm.shell.back;

import android.animation.ValueAnimator;
import android.hardware.input.InputManager;
import android.os.RemoteException;
import android.util.Log;
import android.window.BackAnimationAdapter;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.back.BackAnimationController.AnonymousClass3;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BackAnimationController f$0;

    public /* synthetic */ BackAnimationController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zStartPredictiveBackAnimation;
        switch (this.$r8$classId) {
            case 0:
                BackAnimationController backAnimationController = this.f$0;
                backAnimationController.mBackAnimationAdapter = new BackAnimationAdapter(backAnimationController.new AnonymousClass3());
                ShellController shellController = backAnimationController.mShellController;
                BackAnimationController$$ExternalSyntheticLambda5 backAnimationController$$ExternalSyntheticLambda5 = new BackAnimationController$$ExternalSyntheticLambda5();
                backAnimationController$$ExternalSyntheticLambda5.f$0 = backAnimationController;
                VarHandle.storeStoreFence();
                shellController.addExternalInterface("com.android.wm.shell.back.IBackAnimation", backAnimationController$$ExternalSyntheticLambda5, backAnimationController);
                ShellCommandHandler shellCommandHandler = backAnimationController.mShellCommandHandler;
                BackAnimationController$$ExternalSyntheticLambda6 backAnimationController$$ExternalSyntheticLambda6 = new BackAnimationController$$ExternalSyntheticLambda6();
                backAnimationController$$ExternalSyntheticLambda6.f$0 = backAnimationController;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(backAnimationController$$ExternalSyntheticLambda6, backAnimationController);
                shellController.addConfigurationChangeListener(backAnimationController);
                InputManager inputManager = backAnimationController.mInputManager;
                List listOf = List.of(3);
                BackAnimationController$$ExternalSyntheticLambda9 backAnimationController$$ExternalSyntheticLambda9 = new BackAnimationController$$ExternalSyntheticLambda9();
                backAnimationController$$ExternalSyntheticLambda9.f$0 = backAnimationController;
                VarHandle.storeStoreFence();
                inputManager.registerKeyGestureEventHandler(listOf, backAnimationController$$ExternalSyntheticLambda9);
                ValueAnimator.registerDurationScaleChangeListener(backAnimationController.mAnimationScaleChangeListener);
                backAnimationController.mMaxAnimationDuration = Math.round(Math.max(Math.min(ValueAnimator.getDurationScale(), 20.0f), 1.0f) * 2000.0f);
                break;
            case 1:
                BackAnimationController backAnimationController2 = this.f$0;
                ShellExecutor shellExecutor = backAnimationController2.mShellExecutor;
                BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda3 = new BackAnimationController$$ExternalSyntheticLambda3(2);
                backAnimationController$$ExternalSyntheticLambda3.f$0 = backAnimationController2;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(backAnimationController$$ExternalSyntheticLambda3);
                break;
            case 2:
                this.f$0.onBackAnimationFinished();
                break;
            case 3:
                BackAnimationController backAnimationController3 = this.f$0;
                if (!backAnimationController3.mBackGestureStarted) {
                    backAnimationController3.onMotionEvent(0.0f, 0.0f, 0, 2, -1);
                    backAnimationController3.setTriggerBack(true);
                    backAnimationController3.onMotionEvent(0.0f, 0.0f, 1, 2, -1);
                } else {
                    Log.w("ShellBackPreview", "Back gesture is running, ignore request");
                }
                break;
            case 4:
                BackAnimationController backAnimationController4 = this.f$0;
                if (!backAnimationController4.mBackAnimationTriggered && backAnimationController4.shouldDispatchToAnimator()) {
                    backAnimationController4.mBackAnimationTriggered = true;
                    boolean z = false;
                    try {
                        zStartPredictiveBackAnimation = backAnimationController4.mActivityTaskManager.startPredictiveBackAnimation();
                    } catch (RemoteException e) {
                        Log.e("ShellBackPreview", "Failed to start predictive animation", e);
                        zStartPredictiveBackAnimation = false;
                    }
                    if (!zStartPredictiveBackAnimation) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -688110695959217339L, 0, null);
                        }
                        backAnimationController4.finishBackNavigation(backAnimationController4.mCurrentTracker.getTriggerBack());
                    } else {
                        int type = backAnimationController4.mBackNavigationInfo.getType();
                        BackAnimationRunner backAnimationRunner = (BackAnimationRunner) backAnimationController4.mShellBackAnimationRegistry.mAnimationDefinition.get(type);
                        if (backAnimationRunner != null) {
                            backAnimationRunner.mWaitingAnimation = true;
                            backAnimationRunner.mAnimationCancelled = false;
                            z = true;
                        }
                        if (!z) {
                            backAnimationController4.mActiveCallback = null;
                        }
                        backAnimationController4.requestTopUi(type, true);
                    }
                    break;
                }
                break;
            case 5:
                BackAnimationController backAnimationController5 = this.f$0;
                backAnimationController5.getClass();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -7068333096785398281L, 1, Long.valueOf(backAnimationController5.mMaxAnimationDuration));
                }
                backAnimationController5.finishBackAnimation();
                break;
            case 6:
                this.f$0.mMaxAnimationDuration = Math.round(Math.max(Math.min(ValueAnimator.getDurationScale(), 20.0f), 1.0f) * 2000.0f);
                break;
            default:
                BackAnimationController backAnimationController6 = this.f$0;
                ((HandlerExecutor) backAnimationController6.mShellExecutor).executeDelayed(backAnimationController6.mTransitionIdleRunner, 0L);
                break;
        }
    }
}
