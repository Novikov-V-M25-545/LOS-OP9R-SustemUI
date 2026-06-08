package com.android.wm.shell.keyguard;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardTransitionHandler implements Transitions.TransitionHandler, KeyguardChangeListener, TaskStackListenerCallback {
    public KeyguardService.AnonymousClass1 mAppearTransition;
    public WindowContainerToken mDreamToken;
    public KeyguardService.AnonymousClass1 mExitTransition;
    public FocusTransitionObserver mFocusTransitionObserver;
    public boolean mIsLaunchingActivityOverLockscreen;
    public boolean mKeyguardShowing;
    public ShellExecutor mMainExecutor;
    public KeyguardService.AnonymousClass1 mOccludeByDreamTransition;
    public KeyguardService.AnonymousClass1 mOccludeTransition;
    public ShellController mShellController;
    public ArrayMap mStartedTransitions;
    public TaskStackListenerImpl mTaskStackListener;
    public Transitions mTransitions;
    public KeyguardService.AnonymousClass1 mUnoccludeTransition;

    /* JADX INFO: renamed from: com.android.wm.shell.keyguard.KeyguardTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends IRemoteTransitionFinishedCallback.Stub {
        public final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
        public final /* synthetic */ SurfaceControl.Transaction val$finishTransaction;
        public final /* synthetic */ TransitionInfo val$info;
        public final /* synthetic */ IBinder val$transition;

        public AnonymousClass1(SurfaceControl.Transaction transaction, TransitionInfo transitionInfo, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.val$finishTransaction = transaction;
            this.val$info = transitionInfo;
            this.val$transition = iBinder;
            this.val$finishCallback = transitionFinishCallback;
        }

        public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            if (transaction != null) {
                this.val$finishTransaction.merge(transaction);
            }
            WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
            if (windowContainerTransaction != null) {
                windowContainerTransaction2.merge(windowContainerTransaction, true);
            }
            KeyguardTransitionHandler keyguardTransitionHandler = KeyguardTransitionHandler.this;
            TransitionInfo transitionInfo = this.val$info;
            keyguardTransitionHandler.getClass();
            if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0) {
                int i = 0;
                while (true) {
                    if (i < transitionInfo.getChanges().size()) {
                        TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                        if (taskInfo != null && taskInfo.taskId != -1 && taskInfo.getWindowingMode() == 5 && keyguardTransitionHandler.mFocusTransitionObserver.hasGlobalFocus(taskInfo) && change.getContainer() != null) {
                            windowContainerTransaction2.setWindowingMode(change.getContainer(), 1);
                            windowContainerTransaction2.setBounds(change.getContainer(), (Rect) null);
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
            }
            ShellExecutor shellExecutor = KeyguardTransitionHandler.this.mMainExecutor;
            IBinder iBinder = this.val$transition;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
            KeyguardTransitionHandler$1$$ExternalSyntheticLambda0 keyguardTransitionHandler$1$$ExternalSyntheticLambda0 = new KeyguardTransitionHandler$1$$ExternalSyntheticLambda0();
            keyguardTransitionHandler$1$$ExternalSyntheticLambda0.f$0 = this;
            keyguardTransitionHandler$1$$ExternalSyntheticLambda0.f$1 = iBinder;
            keyguardTransitionHandler$1$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
            keyguardTransitionHandler$1$$ExternalSyntheticLambda0.f$3 = windowContainerTransaction2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).executeDelayed(keyguardTransitionHandler$1$$ExternalSyntheticLambda0, 0L);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class KeyguardTransitionsImpl implements KeyguardTransitions {
        public /* synthetic */ KeyguardTransitionHandler this$0;

        @Override // com.android.wm.shell.keyguard.KeyguardTransitions
        public final void register(KeyguardService.AnonymousClass1 anonymousClass1, KeyguardService.AnonymousClass1 anonymousClass12, KeyguardService.AnonymousClass1 anonymousClass13, KeyguardService.AnonymousClass1 anonymousClass14, KeyguardService.AnonymousClass1 anonymousClass15) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1 keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1 = new KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1();
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$0 = this;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$1 = anonymousClass1;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$2 = anonymousClass12;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$3 = anonymousClass13;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$4 = anonymousClass14;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$5 = anonymousClass15;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.keyguard.KeyguardTransitions
        public final void setLaunchingActivityOverLockscreen(boolean z) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0 keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0 = new KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0();
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0.f$0 = this;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartedTransition {
        public SurfaceControl.Transaction mFinishT;
        public TransitionInfo mInfo;
        public IRemoteTransition mPlayer;
    }

    public static void finishAnimationImmediately(IBinder iBinder, StartedTransition startedTransition) {
        try {
            startedTransition.mPlayer.mergeAnimation(new Binder(), new TransitionInfo(12, 0), new SurfaceControl.Transaction(), iBinder, new FakeFinishCallback());
        } catch (RemoteException e) {
            Log.wtf("KeyguardTransition", "RemoteException thrown from KeyguardService transition", e);
        }
    }

    public static boolean handles(TransitionInfo transitionInfo) {
        return (transitionInfo.getType() != 11 || transitionInfo.isKeyguardGoingAway()) && (transitionInfo.getFlags() & 47360) != 0;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if ((transitionRequestInfo.getFlags() & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) == 0 || this.mDreamToken == null) {
            return null;
        }
        return new WindowContainerTransaction().removeTask(this.mDreamToken);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        StartedTransition startedTransition = (StartedTransition) this.mStartedTransitions.get(iBinder2);
        if (startedTransition == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 9140305169458870456L, 0, String.valueOf(iBinder2));
                return;
            }
            return;
        }
        if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_TOUCH_HOVERING) == 0 || (startedTransition.mInfo.getFlags() & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) == 0) {
            finishAnimationImmediately(iBinder2, startedTransition);
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8862483729354210657L, 0, String.valueOf(iBinder2));
        }
        startedTransition.mFinishT.merge(transaction);
        try {
            startedTransition.mPlayer.mergeAnimation(iBinder, transitionInfo, transaction, iBinder2, new FakeFinishCallback());
        } catch (RemoteException e) {
            Log.wtf("KeyguardTransition", "RemoteException thrown from KeyguardService transition", e);
        }
        transitionFinishCallback.onTransitionFinished(null);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        this.mKeyguardShowing = z;
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mDreamToken = runningTaskInfo.getActivityType() == 5 ? runningTaskInfo.token : null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        StartedTransition startedTransition = (StartedTransition) this.mStartedTransitions.remove(iBinder);
        if (startedTransition != null) {
            finishAnimationImmediately(iBinder, startedTransition);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (handles(transitionInfo)) {
            if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
                return startAnimation(this.mExitTransition, "going-away", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
            if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 || (transitionInfo.getFlags() & 32768) != 0) {
                return startAnimation(this.mAppearTransition, "appearing", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
            if (!this.mIsLaunchingActivityOverLockscreen) {
                if ((transitionInfo.getFlags() & 64) != 0) {
                    if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0) {
                        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                            if (TransitionUtil.isOpeningType(change.getMode()) && change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 5) {
                                return startAnimation(this.mOccludeByDreamTransition, "occlude-by-dream", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                            }
                        }
                        return startAnimation(this.mOccludeTransition, "occlude", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                    }
                    if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0) {
                        return startAnimation(this.mUnoccludeTransition, "unocclude", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                    }
                }
                Log.i("KeyguardTransition", "Refused to play keyguard transition: " + transitionInfo);
                return false;
            }
        }
        return false;
    }

    public final boolean startAnimation(KeyguardService.AnonymousClass1 anonymousClass1, String str, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (anonymousClass1 == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -4569412050464721290L, 0, str);
            }
            return false;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8206143507108738884L, 0, str, String.valueOf(transitionInfo));
        }
        try {
            ArrayMap arrayMap = this.mStartedTransitions;
            StartedTransition startedTransition = new StartedTransition();
            startedTransition.mInfo = transitionInfo;
            startedTransition.mFinishT = transaction2;
            startedTransition.mPlayer = anonymousClass1;
            VarHandle.storeStoreFence();
            arrayMap.put(iBinder, startedTransition);
            anonymousClass1.startAnimation(iBinder, transitionInfo, transaction, new AnonymousClass1(transaction2, transitionInfo, iBinder, transitionFinishCallback));
            transaction.clear();
            return true;
        } catch (RemoteException e) {
            Log.wtf("KeyguardTransition", "RemoteException thrown from local IRemoteTransition", e);
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FakeFinishCallback extends IRemoteTransitionFinishedCallback.Stub {
        public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        }
    }
}
