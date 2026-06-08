package com.android.wm.shell.transition;

import android.animation.Animator;
import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.TransitionAnimation;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.splitscreen.SplitScreenTransitions$$ExternalSyntheticLambda0;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultTransitionHandler implements Transitions.TransitionHandler {
    public ShellExecutor mAnimExecutor;
    public ArrayMap mAnimations;
    public Context mContext;
    public DevicePolicyManager mDevicePolicyManager;
    public DisplayController mDisplayController;
    public AnonymousClass1 mEnterpriseResourceUpdatedReceiver;
    public Drawable mEnterpriseThumbnailDrawable;
    public Rect mInsets;
    public InteractionJankMonitor mInteractionJankMonitor;
    public ShellExecutor mMainExecutor;
    public Handler mMainHandler;
    public RootTaskDisplayAreaOrganizer mRootTDAOrganizer;
    public CounterRotatorHelper mRotator;
    public TransitionAnimationHelper.RoundedContentTracker mRoundedContentBounds;
    public TransactionPool mTransactionPool;
    public TransitionAnimation mTransitionAnimation;
    public float mTransitionAnimationScaleSetting;

    public static int getRotationAnimationHint(TransitionInfo.Change change, TransitionInfo transitionInfo, DisplayController displayController) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7541648108389319031L, 0, null);
        }
        if (change.getRotationAnimation() == 3) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -318194249311505831L, 0, null);
            }
            return 3;
        }
        int size = transitionInfo.getChanges().size();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        int i2 = 0;
        ActivityManager.RunningTaskInfo runningTaskInfo = null;
        while (true) {
            if (i >= size) {
                break;
            }
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change2.getMode() == 6 && change2.getEndRotation() != change2.getStartRotation()) {
                if ((change2.getFlags() & 32) != 0) {
                    if ((change2.getFlags() & 128) != 0) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7261468683300714502L, 0, null);
                        }
                        z2 = true;
                    }
                } else if ((2 & change2.getFlags()) != 0) {
                    if (change2.getRotationAnimation() != 3) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5449828478871288392L, 0, null);
                        }
                        z2 = true;
                    }
                } else if (change2.getTaskInfo() != null) {
                    int rotationAnimation = change2.getRotationAnimation();
                    ActivityManager.RunningTaskInfo taskInfo = change2.getTaskInfo();
                    boolean z3 = runningTaskInfo == null;
                    if (z3) {
                        if (rotationAnimation != -1 && rotationAnimation != 3) {
                            i2 = rotationAnimation;
                        }
                        runningTaskInfo = taskInfo;
                    }
                    if (rotationAnimation != 3) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 6117639397286231122L, 0, String.valueOf(taskInfo.taskId));
                        }
                        z = false;
                    } else if (z3) {
                        z = true;
                    }
                }
            }
            i++;
        }
        if (z && !z2) {
            DisplayLayout displayLayout = displayController.getDisplayLayout(runningTaskInfo.displayId);
            if (displayLayout.mAllowSeamlessRotationDespiteNavBarMoving) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 6706234276054184697L, 0, null);
                }
                return 3;
            }
            boolean z4 = displayLayout.mWidth > displayLayout.mHeight;
            if (displayLayout.mRotation % 2 != 0) {
                z4 = !z4;
            }
            int i3 = z4 ? displayLayout.mReverseDefaultRotation ? 3 : 1 : 2;
            if (change.getStartRotation() != i3 && change.getEndRotation() != i3) {
                if (displayLayout.mNavigationBarCanMove && displayLayout.mWidth != displayLayout.mHeight) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2751141420127473180L, 0, null);
                    }
                    return 3;
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2597835766514531195L, 0, null);
                    return i2;
                }
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8225236208583391558L, 0, null);
            }
        }
        return i2;
    }

    public final void attachThumbnailAnimation(ArrayList arrayList, DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda2, TransitionInfo.Change change, TransitionInfo.AnimationOptions animationOptions, float f) {
        TransitionAnimationHelper.RoundedContentPerDisplay roundedContentPerDisplay;
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        WindowThumbnail windowThumbnailCreateAndAttach = WindowThumbnail.createAndAttach(change.getLeash(), animationOptions.getThumbnail(), transactionAcquire);
        Animation animationCreateThumbnailAspectScaleAnimationLocked = this.mTransitionAnimation.createThumbnailAspectScaleAnimationLocked(change.getEndAbsBounds(), this.mInsets, animationOptions.getThumbnail(), this.mContext.getResources().getConfiguration().orientation, (Rect) null, animationOptions.getTransitionBounds(), animationOptions.getType() == 3);
        DefaultTransitionHandler$$ExternalSyntheticLambda5 defaultTransitionHandler$$ExternalSyntheticLambda5 = new DefaultTransitionHandler$$ExternalSyntheticLambda5(0);
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$0 = this;
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$1 = windowThumbnailCreateAndAttach;
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$2 = transactionAcquire;
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$3 = defaultTransitionHandler$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        animationCreateThumbnailAspectScaleAnimationLocked.restrictDuration(1500L);
        animationCreateThumbnailAspectScaleAnimationLocked.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        SurfaceControl surfaceControl = windowThumbnailCreateAndAttach.mSurfaceControl;
        TransactionPool transactionPool = this.mTransactionPool;
        ShellExecutor shellExecutor = this.mMainExecutor;
        Point endRelOffset = change.getEndRelOffset();
        Rect endAbsBounds = change.getEndAbsBounds();
        if (change.getTaskInfo() == null && change.getActivityComponent() == null) {
            roundedContentPerDisplay = null;
        } else {
            roundedContentPerDisplay = (TransitionAnimationHelper.RoundedContentPerDisplay) this.mRoundedContentBounds.mPerDisplay.get(change.getEndDisplayId());
        }
        DefaultSurfaceAnimator.buildSurfaceAnimation(arrayList, animationCreateThumbnailAspectScaleAnimationLocked, surfaceControl, defaultTransitionHandler$$ExternalSyntheticLambda5, transactionPool, shellExecutor, endRelOffset, f, endAbsBounds, roundedContentPerDisplay);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ArrayList arrayList = (ArrayList) this.mAnimations.get(iBinder2);
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Animator animator = (Animator) arrayList.get(size);
            ShellExecutor shellExecutor = this.mAnimExecutor;
            Objects.requireNonNull(animator);
            SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(3);
            splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = animator;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenTransitions$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        this.mInteractionJankMonitor.cancel(128);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void setAnimScaleSetting(float f) {
        this.mTransitionAnimationScaleSetting = f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ce, code lost:
    
        r2 = 1;
        r14 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0866 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x099c  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startAnimation(android.os.IBinder r43, android.window.TransitionInfo r44, android.view.SurfaceControl.Transaction r45, android.view.SurfaceControl.Transaction r46, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r47) {
        /*
            Method dump skipped, instruction units count: 2831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.DefaultTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x046a A[LOOP:0: B:125:0x0468->B:126:0x046a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startRotationAnimation(android.view.SurfaceControl.Transaction r32, android.window.TransitionInfo.Change r33, android.window.TransitionInfo r34, int r35, int r36, java.util.ArrayList r37, com.android.wm.shell.transition.DefaultTransitionHandler$$ExternalSyntheticLambda2 r38) {
        /*
            Method dump skipped, instruction units count: 1146
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.DefaultTransitionHandler.startRotationAnimation(android.view.SurfaceControl$Transaction, android.window.TransitionInfo$Change, android.window.TransitionInfo, int, int, java.util.ArrayList, com.android.wm.shell.transition.DefaultTransitionHandler$$ExternalSyntheticLambda2):void");
    }
}
