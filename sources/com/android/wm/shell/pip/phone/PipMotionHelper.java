package com.android.wm.shell.pip.phone;

import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipMotionHelper implements PipAppOpsListener.Callback, FloatingContentCoordinator.FloatingContent {
    public PhysicsAnimator.SpringConfig mAnimateToDismissSpringConfig;
    public PhysicsAnimator.SpringConfig mCatchUpSpringConfig;
    public PhysicsAnimator.SpringConfig mConflictResolutionSpringConfig;
    public Context mContext;
    public boolean mDismissalPending;
    public PhysicsAnimator.FlingConfig mFlingConfigX;
    public PhysicsAnimator.FlingConfig mFlingConfigY;
    public Rect mFloatingAllowedArea;
    public FloatingContentCoordinator mFloatingContentCoordinator;
    public AnonymousClass2 mMagnetizedPip;
    public PhonePipMenuController mMenuController;
    public PipBoundsState mPipBoundsState;
    public PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
    public PipPerfHintController mPipPerfHintController;
    public PipTaskOrganizer mPipTaskOrganizer;
    public AnonymousClass1 mPipTransitionCallback;
    public Runnable mPostPipTransitionCallback;
    public PipMotionHelper$$ExternalSyntheticLambda3 mResizePipUpdateListener;
    public PipSnapAlgorithm mSnapAlgorithm;
    public PhysicsAnimator.SpringConfig mSpringConfig;
    public boolean mSpringingToTouch;
    public PhysicsAnimator.FlingConfig mStashConfigX;
    public PhysicsAnimator mTemporaryBoundsPhysicsAnimator;
    public PipMotionHelper$$ExternalSyntheticLambda0 mUpdateBoundsCallback;

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipMotionHelper$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends MagnetizedObject {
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

    public final void animateToUnexpandedState(Rect rect, float f, Rect rect2, Rect rect3, boolean z) {
        PipSnapAlgorithm pipSnapAlgorithm = this.mSnapAlgorithm;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (f < 0.0f) {
            f = pipSnapAlgorithm.getSnapFraction(pipBoundsState.mStashedState, new Rect(pipBoundsState.getBounds()), rect3);
        }
        float f2 = f;
        int i = pipBoundsState.mStashedState;
        PipDisplayLayoutState pipDisplayLayoutState = pipBoundsState.mPipDisplayLayoutState;
        int i2 = pipBoundsState.mStashOffset;
        Rect displayBounds = pipDisplayLayoutState.getDisplayBounds();
        Rect rect4 = pipDisplayLayoutState.getDisplayLayout().mStableInsets;
        pipSnapAlgorithm.getClass();
        PipSnapAlgorithm.applySnapFraction(rect, rect2, f2, i, i2, displayBounds, rect4);
        if (z) {
            movePip(rect, false);
        } else {
            resizeAndAnimatePipUnchecked$1(rect);
        }
    }

    public final void cancelPhysicsAnimation$1() {
        this.mTemporaryBoundsPhysicsAnimator.cancel();
        this.mPipBoundsState.mMotionBoundsState.mAnimatingToBounds.setEmpty();
        this.mSpringingToTouch = false;
    }

    @Override // com.android.wm.shell.common.pip.PipAppOpsListener.Callback
    public final void dismissPip() {
        cancelPhysicsAnimation$1();
        this.mMenuController.hideMenu(2);
        this.mPipTaskOrganizer.removePip();
    }

    public final void expandLeavePip$1(boolean z, boolean z2) {
        cancelPhysicsAnimation$1();
        this.mMenuController.hideMenu(0);
        this.mPipTaskOrganizer.exitPip(z ? 0 : 300, z2);
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    public final Rect getAllowedFloatingBoundsRegion() {
        return this.mFloatingAllowedArea;
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    public final Rect getFloatingBoundsOnScreen() {
        return this.mPipBoundsState.getBounds();
    }

    public final void movePip(Rect rect, boolean z) {
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        PhysicsAnimator.SpringConfig springConfig = this.mCatchUpSpringConfig;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (!z) {
            this.mFloatingContentCoordinator.onContentMoved(this);
        }
        if (this.mSpringingToTouch) {
            PhysicsAnimator physicsAnimator = this.mTemporaryBoundsPhysicsAnimator;
            physicsAnimator.spring(FloatProperties.RECT_WIDTH, pipBoundsState.getBounds().width(), 0.0f, springConfig);
            physicsAnimator.spring(FloatProperties.RECT_HEIGHT, pipBoundsState.getBounds().height(), 0.0f, springConfig);
            physicsAnimator.spring(FloatProperties.RECT_X, rect.left, 0.0f, springConfig);
            physicsAnimator.spring(FloatProperties.RECT_Y, rect.top, 0.0f, springConfig);
            startBoundsAnimator$1(rect.left, rect.top, null);
            return;
        }
        cancelPhysicsAnimation$1();
        if (z) {
            pipBoundsState.mMotionBoundsState.setBoundsInMotion(rect);
            Rect bounds = pipBoundsState.getBounds();
            PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda0 = new PipMotionHelper$$ExternalSyntheticLambda0(2);
            pipMotionHelper$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            pipTaskOrganizer.scheduleUserResizePip(bounds, rect, 0.0f, pipMotionHelper$$ExternalSyntheticLambda0);
            return;
        }
        if (!rect.equals(pipBoundsState.getBounds())) {
            PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda02 = this.mUpdateBoundsCallback;
            PipMenuController pipMenuController = pipTaskOrganizer.mPipMenuController;
            if (pipTaskOrganizer.mToken != null && pipTaskOrganizer.mLeash != null) {
                pipTaskOrganizer.mPipBoundsState.setBounds(rect);
                SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) pipTaskOrganizer.mSurfaceControlTransactionFactory).getTransaction();
                PipSurfaceTransactionHelper pipSurfaceTransactionHelper = pipTaskOrganizer.mSurfaceTransactionHelper;
                pipSurfaceTransactionHelper.cropAndPosition(rect, transaction, pipTaskOrganizer.mLeash);
                pipSurfaceTransactionHelper.round(transaction, pipTaskOrganizer.mLeash, PipTransitionState.isInPip(pipTaskOrganizer.mPipTransitionState.mState));
                if (pipMenuController.isMenuVisible()) {
                    pipMenuController.resizePipMenu(rect, transaction, pipTaskOrganizer.mLeash);
                } else {
                    transaction.apply();
                }
                if (pipMotionHelper$$ExternalSyntheticLambda02 != null) {
                    pipMotionHelper$$ExternalSyntheticLambda02.accept(rect);
                }
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5014614599801648599L, 0, "PipTaskOrganizer");
            }
        }
        pipBoundsState.setBounds(rect);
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
        startBoundsAnimator$1(rect.left, rect.top, null);
    }

    public final void movetoTarget$1(float f, float f2, Runnable runnable, boolean z) {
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
        startBoundsAnimator$1(fWidth, Math.min(flingConfig.max, Math.max(flingConfig.min, f5 + (f2 / (flingConfig.friction * 4.2f)))), runnable);
    }

    public final void resizeAndAnimatePipUnchecked$1(Rect rect) {
        this.mPipTaskOrganizer.scheduleAnimateResizePip(rect, 250, 8);
        this.mPipBoundsState.mMotionBoundsState.mAnimatingToBounds.set(rect);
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
    public final void startBoundsAnimator$1(float f, float f2, Runnable runnable) {
        PipMotionHelper$$ExternalSyntheticLambda3 pipMotionHelper$$ExternalSyntheticLambda3 = this.mResizePipUpdateListener;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (!this.mSpringingToTouch) {
            cancelPhysicsAnimation$1();
        }
        int i = (int) f;
        int i2 = (int) f2;
        pipBoundsState.mMotionBoundsState.mAnimatingToBounds.set(new Rect(i, i2, pipBoundsState.getBounds().width() + i, pipBoundsState.getBounds().height() + i2));
        if (!this.mTemporaryBoundsPhysicsAnimator.isRunning()) {
            PipPerfHintController pipPerfHintController = this.mPipPerfHintController;
            int i3 = 0;
            if (pipPerfHintController != null) {
                PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda0 = new PipMotionHelper$$ExternalSyntheticLambda0(i3);
                pipMotionHelper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipMotionHelper$$ExternalSyntheticLambda0, "startBoundsAnimator");
            }
            if (runnable != null) {
                PhysicsAnimator physicsAnimator = this.mTemporaryBoundsPhysicsAnimator;
                physicsAnimator.updateListeners.add(pipMotionHelper$$ExternalSyntheticLambda3);
                PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(i3);
                pipMotionHelper$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimator.withEndActions(pipMotionHelper$$ExternalSyntheticLambda1, runnable);
            } else {
                PhysicsAnimator physicsAnimator2 = this.mTemporaryBoundsPhysicsAnimator;
                physicsAnimator2.updateListeners.add(pipMotionHelper$$ExternalSyntheticLambda3);
                PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda12 = new PipMotionHelper$$ExternalSyntheticLambda1(i3);
                pipMotionHelper$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimator2.withEndActions(pipMotionHelper$$ExternalSyntheticLambda12);
            }
        }
        this.mTemporaryBoundsPhysicsAnimator.start();
    }

    public final void synchronizePinnedStackBounds() {
        cancelPhysicsAnimation$1();
        this.mPipBoundsState.mMotionBoundsState.mBoundsInMotion.setEmpty();
        if (this.mPipTaskOrganizer.isInPip()) {
            this.mFloatingContentCoordinator.onContentMoved(this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipMotionHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements PipTransitionController.PipTransitionCallback {
        public /* synthetic */ PipMotionHelper this$0;

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionFinished(int i) {
            PipMotionHelper pipMotionHelper = this.this$0;
            Runnable runnable = pipMotionHelper.mPostPipTransitionCallback;
            if (runnable != null) {
                runnable.run();
                pipMotionHelper.mPostPipTransitionCallback = null;
            }
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionCanceled(int i) {
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionStarted(int i, Rect rect) {
        }
    }
}
