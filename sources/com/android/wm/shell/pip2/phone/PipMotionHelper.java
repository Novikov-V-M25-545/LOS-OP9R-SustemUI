package com.android.wm.shell.pip2.phone;

import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.view.SurfaceControl;
import com.android.internal.util.Preconditions;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipMotionHelper implements PipAppOpsListener.Callback, FloatingContentCoordinator.FloatingContent, PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    public PhysicsAnimator.SpringConfig mAnimateToDismissSpringConfig;
    public PhysicsAnimator.SpringConfig mCatchUpSpringConfig;
    public PhysicsAnimator.SpringConfig mConflictResolutionSpringConfig;
    public Context mContext;
    public boolean mDismissalPending;
    public PhysicsAnimator.FlingConfig mFlingConfigX;
    public PhysicsAnimator.FlingConfig mFlingConfigY;
    public Rect mFloatingAllowedArea;
    public FloatingContentCoordinator mFloatingContentCoordinator;
    public AnonymousClass1 mMagnetizedPip;
    public PhonePipMenuController mMenuController;
    public PipBoundsState mPipBoundsState;
    public PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
    public PipPerfHintController mPipPerfHintController;
    public PipScheduler mPipScheduler;
    public PipTransitionState mPipTransitionState;
    public PipUiEventLogger mPipUiEventLogger;
    public Runnable mPostPipTransitionCallback;
    public PipMotionHelper$$ExternalSyntheticLambda2 mResizePipUpdateListener;
    public PipSnapAlgorithm mSnapAlgorithm;
    public PhysicsAnimator.SpringConfig mSpringConfig;
    public boolean mSpringingToTouch;
    public PhysicsAnimator.FlingConfig mStashConfigX;
    public PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    public PhysicsAnimator mTemporaryBoundsPhysicsAnimator;
    public boolean mWaitingForFlingTransition;
    public boolean mWaitingToPlayBoundsChangeTransition;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PipMotionHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends MagnetizedObject {
        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
        public final float getHeight(Object obj) {
            return ((Rect) obj).height();
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
        public final void getLocationOnScreen(Object obj, int[] iArr) {
            Rect rect = (Rect) obj;
            iArr[0] = rect.left;
            iArr[1] = rect.top;
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
        public final float getWidth(Object obj) {
            return ((Rect) obj).width();
        }
    }

    public final void animateToOffset(int i, Rect rect) {
        if (i == 0) {
            return;
        }
        cancelPhysicsAnimation();
        Rect rect2 = new Rect(rect);
        rect2.offset(0, i);
        setAnimatingToBounds(rect2);
        Bundle bundle = new Bundle();
        bundle.putBoolean("animating_bounds_change", true);
        bundle.putInt("animating_bounds_change_duration", 300);
        this.mPipTransitionState.setState(5, bundle);
    }

    public final void cancelPhysicsAnimation() {
        this.mTemporaryBoundsPhysicsAnimator.cancel();
        this.mPipBoundsState.mMotionBoundsState.mAnimatingToBounds.setEmpty();
        this.mSpringingToTouch = false;
    }

    @Override // com.android.wm.shell.common.pip.PipAppOpsListener.Callback
    public final void dismissPip() {
        cancelPhysicsAnimation();
        this.mMenuController.hideMenu(2);
        PipScheduler pipScheduler = this.mPipScheduler;
        ShellExecutor shellExecutor = pipScheduler.mMainExecutor;
        PipScheduler$$ExternalSyntheticLambda2 pipScheduler$$ExternalSyntheticLambda2 = new PipScheduler$$ExternalSyntheticLambda2(0);
        pipScheduler$$ExternalSyntheticLambda2.f$0 = pipScheduler;
        pipScheduler$$ExternalSyntheticLambda2.f$1 = true;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(pipScheduler$$ExternalSyntheticLambda2);
    }

    public final void expandLeavePip() {
        PipScheduler pipScheduler = this.mPipScheduler;
        cancelPhysicsAnimation();
        int i = 0;
        this.mMenuController.hideMenu(0);
        TaskInfo taskInfo = this.mPipTransitionState.mPipTaskInfo;
        int i2 = 1;
        if (taskInfo == null || taskInfo.launchIntoPipHostTaskId == -1) {
            ShellExecutor shellExecutor = pipScheduler.mMainExecutor;
            PipScheduler$$ExternalSyntheticLambda2 pipScheduler$$ExternalSyntheticLambda2 = new PipScheduler$$ExternalSyntheticLambda2(i2);
            pipScheduler$$ExternalSyntheticLambda2.f$0 = pipScheduler;
            pipScheduler$$ExternalSyntheticLambda2.f$1 = true;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipScheduler$$ExternalSyntheticLambda2);
            return;
        }
        ShellExecutor shellExecutor2 = pipScheduler.mMainExecutor;
        PipScheduler$$ExternalSyntheticLambda2 pipScheduler$$ExternalSyntheticLambda22 = new PipScheduler$$ExternalSyntheticLambda2(i);
        pipScheduler$$ExternalSyntheticLambda22.f$0 = pipScheduler;
        pipScheduler$$ExternalSyntheticLambda22.f$1 = true;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor2).execute(pipScheduler$$ExternalSyntheticLambda22);
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    public final Rect getAllowedFloatingBoundsRegion() {
        return this.mFloatingAllowedArea;
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    public final Rect getFloatingBoundsOnScreen() {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        return !pipBoundsState.mMotionBoundsState.mAnimatingToBounds.isEmpty() ? pipBoundsState.mMotionBoundsState.mAnimatingToBounds : pipBoundsState.getBounds();
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    public final void moveToBounds(Rect rect) {
        PhysicsAnimator.SpringConfig springConfig = this.mConflictResolutionSpringConfig;
        if (!this.mTemporaryBoundsPhysicsAnimator.isRunning()) {
            PipBoundsState pipBoundsState = this.mPipBoundsState;
            pipBoundsState.mMotionBoundsState.setBoundsInMotion(pipBoundsState.getBounds());
        }
        PhysicsAnimator physicsAnimator = this.mTemporaryBoundsPhysicsAnimator;
        physicsAnimator.spring(FloatProperties.RECT_X, rect.left, 0.0f, springConfig);
        physicsAnimator.spring(FloatProperties.RECT_Y, rect.top, 0.0f, springConfig);
        startBoundsAnimator(rect.left, rect.top, null);
    }

    public final void movetoTarget(float f, float f2, PipTouchHandler$$ExternalSyntheticLambda3 pipTouchHandler$$ExternalSyntheticLambda3, boolean z) {
        PhysicsAnimator.SpringConfig springConfig = this.mSpringConfig;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        this.mSpringingToTouch = false;
        if (f == 0.0f) {
            f = pipBoundsState.mMotionBoundsState.mBoundsInMotion.centerX() < pipBoundsState.mPipDisplayLayoutState.getDisplayBounds().centerX() ? -0.001f : 0.001f;
        }
        float f3 = f;
        PhysicsAnimator physicsAnimator = this.mTemporaryBoundsPhysicsAnimator;
        Rect bounds = pipBoundsState.getBounds();
        PipDisplayLayoutState pipDisplayLayoutState = pipBoundsState.mPipDisplayLayoutState;
        physicsAnimator.spring(FloatProperties.RECT_WIDTH, bounds.width(), 0.0f, springConfig);
        physicsAnimator.spring(FloatProperties.RECT_HEIGHT, pipBoundsState.getBounds().height(), 0.0f, springConfig);
        physicsAnimator.flingThenSpring(FloatProperties.RECT_X, f3, z ? this.mStashConfigX : this.mFlingConfigX, this.mSpringConfig, true);
        physicsAnimator.flingThenSpring(FloatProperties.RECT_Y, f2, this.mFlingConfigY, this.mSpringConfig, false);
        float fWidth = z ? (pipBoundsState.mStashOffset - pipBoundsState.getBounds().width()) + pipDisplayLayoutState.getDisplayLayout().mStableInsets.left : pipBoundsState.mMovementBounds.left;
        float f4 = z ? (pipDisplayLayoutState.getDisplayBounds().right - pipBoundsState.mStashOffset) - r14.right : pipBoundsState.mMovementBounds.right;
        if (f3 >= 0.0f) {
            fWidth = f4;
        }
        float f5 = pipBoundsState.mMotionBoundsState.mBoundsInMotion.top;
        PhysicsAnimator.FlingConfig flingConfig = this.mFlingConfigY;
        startBoundsAnimator(fWidth, Math.min(flingConfig.max, Math.max(flingConfig.min, f5 + (f2 / (flingConfig.friction * 4.2f)))), pipTouchHandler$$ExternalSyntheticLambda3);
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.mContext = context;
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        PipScheduler pipScheduler = this.mPipScheduler;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (i2 == 5) {
            this.mWaitingForFlingTransition = bundle.getBoolean("fling_bounds_change");
            boolean z = bundle.getBoolean("animating_bounds_change");
            this.mWaitingToPlayBoundsChangeTransition = z;
            if (this.mWaitingForFlingTransition || z) {
                Rect bounds = pipBoundsState.getBounds();
                PipBoundsState.MotionBoundsState motionBoundsState = pipBoundsState.mMotionBoundsState;
                if (!bounds.equals(motionBoundsState.mBoundsInMotion)) {
                    pipScheduler.scheduleAnimateResizePip(motionBoundsState.mAnimatingToBounds, this.mWaitingToPlayBoundsChangeTransition, bundle.getInt("animating_bounds_change_duration", 0));
                    return;
                }
                settlePipBoundsAfterPhysicsAnimation(false);
                PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.mPipHighPerfSession;
                if (pipHighPerfSession != null) {
                    pipHighPerfSession.close();
                    this.mPipHighPerfSession = null;
                }
                Handler handler = pipTransitionState.mMainHandler;
                PipTransitionState$$ExternalSyntheticLambda1 pipTransitionState$$ExternalSyntheticLambda1 = new PipTransitionState$$ExternalSyntheticLambda1();
                pipTransitionState$$ExternalSyntheticLambda1.f$0 = pipTransitionState;
                VarHandle.storeStoreFence();
                handler.post(pipTransitionState$$ExternalSyntheticLambda1);
                return;
            }
            return;
        }
        int i3 = 1;
        if (i2 != 6) {
            if (i2 != 7) {
                if (i2 != 8) {
                    return;
                }
                cancelPhysicsAnimation();
                settlePipBoundsAfterPhysicsAnimation(false);
                return;
            }
            PipUiEventLogger pipUiEventLogger = this.mPipUiEventLogger;
            if (pipBoundsState.getBounds().right > pipBoundsState.mPipDisplayLayoutState.getDisplayBounds().width() || pipBoundsState.getBounds().left < 0) {
                if (pipBoundsState.getBounds().left < 0 && pipBoundsState.mStashedState != 1) {
                    pipBoundsState.setStashed(1);
                    pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_LEFT);
                } else if (pipBoundsState.getBounds().left >= 0 && pipBoundsState.mStashedState != 2) {
                    pipBoundsState.setStashed(2);
                    pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_RIGHT);
                }
                this.mMenuController.hideMenu();
            }
            settlePipBoundsAfterPhysicsAnimation(false);
            return;
        }
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
        SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
        Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
        int i4 = bundle.getInt("animating_bounds_change_duration", 0);
        if (!this.mWaitingForFlingTransition) {
            if (this.mWaitingToPlayBoundsChangeTransition) {
                this.mWaitingToPlayBoundsChangeTransition = false;
                SurfaceControl surfaceControl = pipTransitionState.mPinnedTaskLeash;
                Preconditions.checkState(surfaceControl != null, "No leash cached by mPipTransitionState=" + pipTransitionState);
                PipResizeAnimator pipResizeAnimator = new PipResizeAnimator(this.mSurfaceTransactionHelper, surfaceControl, transaction, transaction2, rect, pipBoundsState.getBounds(), rect, i4, 0.0f);
                PipMotionHelper$$ExternalSyntheticLambda4 pipMotionHelper$$ExternalSyntheticLambda4 = new PipMotionHelper$$ExternalSyntheticLambda4();
                pipMotionHelper$$ExternalSyntheticLambda4.f$0 = this;
                pipMotionHelper$$ExternalSyntheticLambda4.f$1 = rect;
                VarHandle.storeStoreFence();
                pipResizeAnimator.mAnimationEndCallback = pipMotionHelper$$ExternalSyntheticLambda4;
                pipResizeAnimator.start();
                return;
            }
            return;
        }
        this.mWaitingForFlingTransition = false;
        SurfaceControl surfaceControl2 = pipTransitionState.mPinnedTaskLeash;
        transaction.merge(transaction2);
        transaction.setPosition(surfaceControl2, rect.left, rect.top);
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mSurfaceTransactionHelper;
        pipSurfaceTransactionHelper.round(transaction, surfaceControl2, true);
        pipSurfaceTransactionHelper.shadow(transaction, surfaceControl2, true);
        transaction.apply();
        settlePipBoundsAfterPhysicsAnimation(false);
        PipPerfHintController.PipHighPerfSession pipHighPerfSession2 = this.mPipHighPerfSession;
        if (pipHighPerfSession2 != null) {
            pipHighPerfSession2.close();
            this.mPipHighPerfSession = null;
        }
        pipScheduler.scheduleFinishPipBoundsChange(rect);
        PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(i3);
        pipMotionHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipTransitionState.setOnIdlePipTransitionStateRunnable(pipMotionHelper$$ExternalSyntheticLambda1);
    }

    public final void resizeAndAnimatePipUnchecked(Rect rect) {
        if (this.mPipBoundsState.mMotionBoundsState.isInMotion()) {
            return;
        }
        setAnimatingToBounds(rect);
        Bundle bundle = new Bundle();
        bundle.putBoolean("animating_bounds_change", true);
        bundle.putInt("animating_bounds_change_duration", 250);
        this.mPipTransitionState.setState(5, bundle);
    }

    public final void setAnimatingToBounds(Rect rect) {
        this.mPipBoundsState.mMotionBoundsState.mAnimatingToBounds.set(rect);
        this.mFloatingContentCoordinator.onContentMoved(this);
    }

    public final void settlePipBoundsAfterPhysicsAnimation(boolean z) {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (!z && pipBoundsState.mMotionBoundsState.isInMotion()) {
            pipBoundsState.mMotionBoundsState.mBoundsInMotion.setEmpty();
        }
        pipBoundsState.mMotionBoundsState.mAnimatingToBounds.setEmpty();
        this.mSpringingToTouch = false;
        this.mDismissalPending = false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void startBoundsAnimator(float f, float f2, Runnable runnable) {
        PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda2 = this.mResizePipUpdateListener;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (!this.mSpringingToTouch) {
            cancelPhysicsAnimation();
        }
        int i = (int) f;
        int i2 = (int) f2;
        setAnimatingToBounds(new Rect(i, i2, pipBoundsState.getBounds().width() + i, pipBoundsState.getBounds().height() + i2));
        if (!this.mTemporaryBoundsPhysicsAnimator.isRunning()) {
            PipPerfHintController pipPerfHintController = this.mPipPerfHintController;
            if (pipPerfHintController != null) {
                PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda0 = new PipMotionHelper$$ExternalSyntheticLambda0();
                pipMotionHelper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipMotionHelper$$ExternalSyntheticLambda0, "startBoundsAnimator");
            }
            int i3 = 0;
            if (runnable != null) {
                PhysicsAnimator physicsAnimator = this.mTemporaryBoundsPhysicsAnimator;
                physicsAnimator.updateListeners.add(pipMotionHelper$$ExternalSyntheticLambda2);
                PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(i3);
                pipMotionHelper$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimator.withEndActions(pipMotionHelper$$ExternalSyntheticLambda1, runnable);
            } else {
                PhysicsAnimator physicsAnimator2 = this.mTemporaryBoundsPhysicsAnimator;
                physicsAnimator2.updateListeners.add(pipMotionHelper$$ExternalSyntheticLambda2);
                PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda12 = new PipMotionHelper$$ExternalSyntheticLambda1(i3);
                pipMotionHelper$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimator2.withEndActions(pipMotionHelper$$ExternalSyntheticLambda12);
            }
        }
        this.mTemporaryBoundsPhysicsAnimator.start();
    }
}
