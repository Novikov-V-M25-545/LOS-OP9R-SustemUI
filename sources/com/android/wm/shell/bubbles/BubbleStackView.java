package com.android.wm.shell.bubbles;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.util.Property;
import android.view.Choreographer;
import android.view.InputChannel;
import android.view.InputMonitor;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.ScreenCaptureInternal;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.FrameworkStatsLog;
import com.android.launcher3.icons.BitmapInfo;
import com.android.systemui.model.SysUiState;
import com.android.systemui.wmshell.BubblesManager;
import com.android.systemui.wmshell.BubblesManager$5$$ExternalSyntheticLambda6;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.bubbles.animation.ExpandedAnimationController;
import com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.bubbles.animation.StackAnimationController;
import com.android.wm.shell.bubbles.animation.StackAnimationController$$ExternalSyntheticLambda2;
import com.android.wm.shell.bubbles.animation.StackAnimationController$$ExternalSyntheticLambda5;
import com.android.wm.shell.bubbles.animation.StackAnimationController$$ExternalSyntheticLambda7;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.logging.BubbleSessionTrackerImpl;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleStackView extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener {
    static final int FLYOUT_HIDE_AFTER = 5000;
    public BubbleStackView$$ExternalSyntheticLambda5 mAfterFlyoutHidden;
    public final BubbleStackView$$ExternalSyntheticLambda12 mAfterFlyoutTransitionSpring;
    public Runnable mAfterTransitionRunnable;
    public BubbleStackView$$ExternalSyntheticLambda0 mAnimateInFlyout;
    public final BubbleStackView$$ExternalSyntheticLambda0 mAnimateStashedState;
    public final BubbleStackView$$ExternalSyntheticLambda0 mAnimateTemporarilyInvisibleImmediate;
    public ScreenCaptureInternal.ScreenshotHardwareBuffer mAnimatingOutBubbleBuffer;
    public final ValueAnimator mAnimatingOutSurfaceAlphaAnimator;
    public final FrameLayout mAnimatingOutSurfaceContainer;
    public boolean mAnimatingOutSurfaceReady;
    public final SurfaceView mAnimatingOutSurfaceView;
    public final AnonymousClass6 mBubbleClickListener;
    public final PhysicsAnimationLayout mBubbleContainer;
    public final BubbleData mBubbleData;
    public final int mBubbleElevation;
    public final BubbleOverflow mBubbleOverflow;
    public int mBubbleSize;
    public BubbleViewProvider mBubbleToExpandAfterFlyoutCollapse;
    public final AnonymousClass7 mBubbleTouchListener;
    public final int mBubbleTouchPadding;
    public BubblesNavBarGestureTracker mBubblesNavBarGestureTracker;
    public final AnonymousClass7 mContainerSwipeListener;
    public final int mCornerRadius;
    public BubbleStackView$$ExternalSyntheticLambda44 mDelayedAnimation;
    public final ValueAnimator mDismissBubbleAnimator;
    public DismissView mDismissView;
    public BubbleController$$ExternalSyntheticLambda3 mExpandListener;
    public final ExpandedAnimationController mExpandedAnimationController;
    public BubbleViewProvider mExpandedBubble;
    public final ValueAnimator mExpandedViewAlphaAnimator;
    public final ExpandedViewAnimationControllerImpl mExpandedViewAnimationController;
    public final FrameLayout mExpandedViewContainer;
    public final AnimatableScaleMatrix mExpandedViewContainerMatrix;
    public final int mExpandedViewPadding;
    public boolean mExpandedViewTemporarilyHidden;
    public BubbleFlyoutView mFlyout;
    public final AnonymousClass6 mFlyoutClickListener;
    public final AnonymousClass3 mFlyoutCollapseProperty;
    public float mFlyoutDragDeltaX;
    public final AnonymousClass7 mFlyoutTouchListener;
    public final SpringAnimation mFlyoutTransitionSpring;
    public final BubbleStackView$$ExternalSyntheticLambda0 mHideFlyout;
    public final AnonymousClass4 mIndividualBubbleMagnetListener;
    public boolean mIsBubbleSwitchAnimating;
    public boolean mIsDraggingStack;
    public boolean mIsExpanded;
    public boolean mIsExpansionAnimating;
    public boolean mIsGestureInProgress;
    public boolean mIsImeVisible;
    public MagnetizedObject.MagneticTarget mMagneticTarget;
    public MagnetizedObject mMagnetizedObject;
    public final ShellExecutor mMainExecutor;
    public ViewGroup mManageDontBubbleView;
    public ManageEducationView mManageEduView;
    public ViewGroup mManageMenu;
    public final View mManageMenuScrim;
    public ImageView mManageSettingsIcon;
    public TextView mManageSettingsText;
    public ViewGroup mManageSettingsView;
    public final PhysicsAnimator.SpringConfig mManageSpringConfig;
    public final BubbleStackViewManager$Companion$fromBubbleController$1 mManager;
    public final BubbleStackView$$ExternalSyntheticLambda18 mOrientationChangedListener;
    public int mPointerIndexDown;
    public final BubblePositioner mPositioner;
    public RelativeStackPosition mRelativeStackPositionBeforeRotation;
    public boolean mRemovingLastBubbleWhileExpanded;
    public final PhysicsAnimator.SpringConfig mScaleInSpringConfig;
    public final PhysicsAnimator.SpringConfig mScaleOutSpringConfig;
    public final View mScrim;
    public ViewPropertyAnimator mScrimAnimation;
    public boolean mSensitiveNotificationProtectionActive;
    public final BubbleSessionTrackerImpl mSessionTracker;
    public boolean mShouldReorderBubblesAfterGestureCompletes;
    public boolean mShowedUserEducationInTouchListenerActive;
    public boolean mShowingManage;
    public final boolean mShowingOverflow;
    public final StackAnimationController mStackAnimationController;
    public StackEducationView mStackEduView;
    public BubbleStackView$$ExternalSyntheticLambda29 mStackEducationViewManager;
    public final AnonymousClass4 mStackMagnetListener;
    public boolean mStackOnLeftOrWillBe;
    public final StackViewState mStackViewState;
    public final AnonymousClass1 mSurfaceSynchronizer;
    public final AnonymousClass4 mSwipeUpListener;
    public final BubbleStackView$$ExternalSyntheticLambda11 mSystemGestureExcludeUpdater;
    public final List mSystemGestureExclusionRects;
    public final BubbleController mSysuiProxyProvider;
    public final Rect mTempRect;
    public boolean mTemporarilyInvisible;
    public final PhysicsAnimator.SpringConfig mTranslateSpringConfig;
    public BubbleController$$ExternalSyntheticLambda11 mUnbubbleConversationCallback;
    public View mViewBeingDismissed;
    public boolean mViewUpdatedRequested;
    public final AnonymousClass2 mViewUpdater;
    public static final PhysicsAnimator.SpringConfig FLYOUT_IME_ANIMATION_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(200.0f, 0.9f);
    public static final AnonymousClass1 DEFAULT_SURFACE_SYNCHRONIZER = new AnonymousClass1();

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {

        /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ChoreographerFrameCallbackC05061 implements Choreographer.FrameCallback {
            public int mFrameWait;
            public /* synthetic */ Runnable val$callback;

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                int i = this.mFrameWait - 1;
                this.mFrameWait = i;
                if (i > 0) {
                    Choreographer.getInstance().postFrameCallback(this);
                } else {
                    this.val$callback.run();
                }
            }
        }

        public static void syncSurfaceAndRun(Runnable runnable) {
            ChoreographerFrameCallbackC05061 choreographerFrameCallbackC05061 = new ChoreographerFrameCallbackC05061();
            choreographerFrameCallbackC05061.val$callback = runnable;
            choreographerFrameCallbackC05061.mFrameWait = 2;
            VarHandle.storeStoreFence();
            Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC05061);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$13, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass13 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BubbleStackView this$0;

        public /* synthetic */ AnonymousClass13(BubbleStackView bubbleStackView, int i) {
            this.$r8$classId = i;
            this.this$0 = bubbleStackView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 2:
                    super.onAnimationCancel(animator);
                    BubbleStackView.m2608$$Nest$mresetDismissAnimator(this.this$0);
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    BubbleExpandedView expandedView = this.this$0.getExpandedView();
                    if (expandedView != null && !this.this$0.mExpandedViewTemporarilyHidden) {
                        expandedView.setSurfaceZOrderedOnTop(false);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 8146331188896153203L, 0, String.valueOf(expandedView.getBubbleKey()));
                        }
                        expandedView.setAnimating(false);
                        break;
                    }
                    break;
                case 1:
                    this.this$0.releaseAnimatingOutBubbleBuffer();
                    break;
                default:
                    super.onAnimationEnd(animator);
                    BubbleStackView.m2608$$Nest$mresetDismissAnimator(this.this$0);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    BubbleExpandedView expandedView = this.this$0.getExpandedView();
                    if (expandedView != null) {
                        expandedView.setSurfaceZOrderedOnTop(true);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 1990180620272481653L, 0, String.valueOf(expandedView.getBubbleKey()));
                        }
                        expandedView.mIsAnimating = true;
                        this.this$0.mExpandedViewContainer.setVisibility(0);
                    }
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ BubbleStackView this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.this$0.getViewTreeObserver().removeOnPreDrawListener(this.this$0.mViewUpdater);
            this.this$0.updateExpandedView();
            this.this$0.mViewUpdatedRequested = false;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends FloatPropertyCompat {
        public /* synthetic */ BubbleStackView this$0;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return this.this$0.mFlyoutDragDeltaX;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            this.this$0.setFlyoutStateForDragLength(f);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements MagnetizedObject.MagnetListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BubbleStackView this$0;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        public void onMove(float f) {
            int iRound;
            BubbleExpandedView bubbleExpandedView;
            BubbleStackView bubbleStackView = this.this$0;
            if (bubbleStackView.isManageEduVisible() || bubbleStackView.isStackEduVisible()) {
                return;
            }
            if (bubbleStackView.mShowingManage) {
                bubbleStackView.showManageMenu(false);
            }
            float f2 = -Math.min(f, 0.0f);
            ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = bubbleStackView.mExpandedViewAnimationController;
            float f3 = (int) f2;
            BubbleExpandedView bubbleExpandedView2 = expandedViewAnimationControllerImpl.mExpandedView;
            if (bubbleExpandedView2 != null) {
                int contentHeight = bubbleExpandedView2.getContentHeight();
                if (Float.compare(f3, 0.0f) == 0) {
                    iRound = 0;
                } else {
                    float f4 = contentHeight;
                    float f5 = f3 / f4;
                    float fAbs = f5 / Math.abs(f5);
                    float fAbs2 = Math.abs(f5) - 1.0f;
                    float fAbs3 = ((fAbs2 * fAbs2 * fAbs2) + 1.0f) * fAbs;
                    if (Math.abs(fAbs3) >= 1.0f) {
                        fAbs3 /= Math.abs(fAbs3);
                    }
                    iRound = Math.round(fAbs3 * 0.07f * f4);
                }
                expandedViewAnimationControllerImpl.mDraggedAmount = iRound;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8974127699338313944L, 6, Double.valueOf(f3), Long.valueOf(iRound));
                }
                expandedViewAnimationControllerImpl.setCollapsedAmount(expandedViewAnimationControllerImpl.mDraggedAmount);
                if (!expandedViewAnimationControllerImpl.mNotifiedAboutThreshold && (bubbleExpandedView = expandedViewAnimationControllerImpl.mExpandedView) != null && expandedViewAnimationControllerImpl.mDraggedAmount > bubbleExpandedView.getContentHeight() * 0.02f) {
                    expandedViewAnimationControllerImpl.mNotifiedAboutThreshold = true;
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -287698628829432196L, 0, null);
                    }
                    BubbleExpandedView bubbleExpandedView3 = expandedViewAnimationControllerImpl.mExpandedView;
                    if (bubbleExpandedView3 != null) {
                        bubbleExpandedView3.performHapticFeedback(11);
                    }
                }
            }
            if (bubbleStackView.mScrimAnimation == null) {
                bubbleStackView.mScrim.setAlpha(bubbleStackView.getExpandedView() != null ? Math.max(0.32f - ((f2 / r8.getContentHeight()) * 0.11999999f), 0.2f) : 0.32f);
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            int i = 1;
            switch (this.$r8$classId) {
                case 0:
                    BubbleStackView bubbleStackView = this.this$0;
                    Object obj = magnetizedObject.underlyingObject;
                    if (obj instanceof View) {
                        View view = (View) obj;
                        ExpandedAnimationController expandedAnimationController = bubbleStackView.mExpandedAnimationController;
                        float height = bubbleStackView.mDismissView.getHeight();
                        BubbleStackView$$ExternalSyntheticLambda3 bubbleStackView$$ExternalSyntheticLambda3 = new BubbleStackView$$ExternalSyntheticLambda3(2);
                        bubbleStackView$$ExternalSyntheticLambda3.f$0 = this;
                        bubbleStackView$$ExternalSyntheticLambda3.f$1 = view;
                        VarHandle.storeStoreFence();
                        PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild = expandedAnimationController.animationForChild(view);
                        physicsPropertyAnimatorAnimationForChild.mStiffness = 10000.0f;
                        physicsPropertyAnimatorAnimationForChild.property(DynamicAnimation.SCALE_X, 0.0f, new Runnable[0]);
                        physicsPropertyAnimatorAnimationForChild.property(DynamicAnimation.SCALE_Y, 0.0f, new Runnable[0]);
                        physicsPropertyAnimatorAnimationForChild.translationY(view.getTranslationY() + height, new Runnable[0]);
                        physicsPropertyAnimatorAnimationForChild.property(DynamicAnimation.ALPHA, 0.0f, bubbleStackView$$ExternalSyntheticLambda3);
                        physicsPropertyAnimatorAnimationForChild.start(new Runnable[0]);
                        expandedAnimationController.updateBubblePositions();
                    }
                    bubbleStackView.mDismissView.hide();
                    break;
                default:
                    BubbleStackView bubbleStackView2 = this.this$0;
                    StackAnimationController stackAnimationController = bubbleStackView2.mStackAnimationController;
                    float height2 = bubbleStackView2.mDismissView.getHeight();
                    BubbleStackView$$ExternalSyntheticLambda56 bubbleStackView$$ExternalSyntheticLambda56 = new BubbleStackView$$ExternalSyntheticLambda56(i);
                    bubbleStackView$$ExternalSyntheticLambda56.f$0 = this;
                    VarHandle.storeStoreFence();
                    stackAnimationController.getClass();
                    StackAnimationController$$ExternalSyntheticLambda7 stackAnimationController$$ExternalSyntheticLambda7 = new StackAnimationController$$ExternalSyntheticLambda7();
                    stackAnimationController$$ExternalSyntheticLambda7.f$0 = stackAnimationController;
                    stackAnimationController$$ExternalSyntheticLambda7.f$1 = height2;
                    VarHandle.storeStoreFence();
                    stackAnimationController.animationsForChildrenFromIndex(false, stackAnimationController$$ExternalSyntheticLambda7).startAll(new Runnable[]{bubbleStackView$$ExternalSyntheticLambda56});
                    bubbleStackView2.mDismissView.hide();
                    break;
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            switch (this.$r8$classId) {
                case 0:
                    Object obj = magnetizedObject.underlyingObject;
                    if (obj instanceof View) {
                        BubbleStackView.m2607$$Nest$manimateDismissBubble(this.this$0, (View) obj, true);
                    }
                    break;
                default:
                    BubbleStackView bubbleStackView = this.this$0;
                    BubbleStackView.m2607$$Nest$manimateDismissBubble(bubbleStackView, bubbleStackView.mBubbleContainer, true);
                    break;
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject, float f, float f2, boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    BubbleStackView bubbleStackView = this.this$0;
                    Object obj = magnetizedObject.underlyingObject;
                    if (obj instanceof View) {
                        View view = (View) obj;
                        BubbleStackView.m2607$$Nest$manimateDismissBubble(bubbleStackView, view, false);
                        if (!z) {
                            bubbleStackView.mExpandedAnimationController.mSpringToTouchOnNextMotionEvent = true;
                        } else {
                            bubbleStackView.mExpandedAnimationController.snapBubbleBack(view, f, f2);
                            bubbleStackView.mDismissView.hide();
                        }
                    }
                    break;
                default:
                    BubbleStackView bubbleStackView2 = this.this$0;
                    BubbleStackView.m2607$$Nest$manimateDismissBubble(bubbleStackView2, bubbleStackView2.mBubbleContainer, false);
                    if (!z) {
                        bubbleStackView2.mStackAnimationController.mSpringToTouchOnNextMotionEvent = true;
                    } else {
                        StackAnimationController stackAnimationController = bubbleStackView2.mStackAnimationController;
                        stackAnimationController.flingStackThenSpringToEdge(stackAnimationController.mStackPosition.x, f, f2);
                        bubbleStackView2.mDismissView.hide();
                    }
                    break;
            }
        }

        public void onUp(float f) {
            BubbleStackView bubbleStackView = this.this$0;
            ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = bubbleStackView.mExpandedViewAnimationController;
            if (f < 0.0f) {
                expandedViewAnimationControllerImpl.getClass();
                expandedViewAnimationControllerImpl.mSwipeUpVelocity = Math.abs(f);
                expandedViewAnimationControllerImpl.mSwipeDownVelocity = 0.0f;
            } else {
                expandedViewAnimationControllerImpl.mSwipeUpVelocity = 0.0f;
                expandedViewAnimationControllerImpl.mSwipeDownVelocity = f;
            }
            ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl2 = bubbleStackView.mExpandedViewAnimationController;
            float f2 = expandedViewAnimationControllerImpl2.mSwipeDownVelocity;
            int i = expandedViewAnimationControllerImpl2.mMinFlingVelocity;
            float f3 = i;
            if (f2 <= f3) {
                float f4 = expandedViewAnimationControllerImpl2.mSwipeUpVelocity;
                if (f4 <= f3) {
                    if (expandedViewAnimationControllerImpl2.mExpandedView == null || expandedViewAnimationControllerImpl2.mDraggedAmount <= r0.getContentHeight() * 0.02f) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -4284314353285188051L, 0, null);
                        }
                    } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8066306625404848681L, 1, Long.valueOf(expandedViewAnimationControllerImpl2.mDraggedAmount));
                    }
                } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 5757023429076269063L, 6, Double.valueOf(f4), Long.valueOf(i));
                }
                bubbleStackView.mBubbleData.setExpanded(false);
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 4717174592761508124L, 6, Double.valueOf(f2), Long.valueOf(i));
            }
            bubbleStackView.mExpandedViewAnimationController.animateBackToExpanded();
            if (bubbleStackView.mScrimAnimation == null) {
                bubbleStackView.showScrim(true, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BubbleStackView this$0;

        public /* synthetic */ AnonymousClass6(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    BubbleStackView bubbleStackView = this.this$0;
                    bubbleStackView.mIsDraggingStack = false;
                    bubbleStackView.mMagnetizedObject = null;
                    if (!bubbleStackView.mIsExpansionAnimating && !bubbleStackView.mIsBubbleSwitchAnimating) {
                        List list = bubbleStackView.mBubbleData.mBubbles;
                        BubbleData$$ExternalSyntheticLambda7 bubbleData$$ExternalSyntheticLambda7 = new BubbleData$$ExternalSyntheticLambda7(2);
                        bubbleData$$ExternalSyntheticLambda7.f$0 = view;
                        VarHandle.storeStoreFence();
                        Bubble bubbleWithPredicate = BubbleData.getBubbleWithPredicate(list, bubbleData$$ExternalSyntheticLambda7);
                        if (bubbleWithPredicate != null) {
                            BubbleViewProvider bubbleViewProvider = this.this$0.mExpandedBubble;
                            boolean z = bubbleViewProvider != null && bubbleWithPredicate.mKey.equals(bubbleViewProvider.getKey());
                            BubbleStackView bubbleStackView2 = this.this$0;
                            if (bubbleStackView2.mIsExpanded) {
                                ExpandedAnimationController expandedAnimationController = bubbleStackView2.mExpandedAnimationController;
                                expandedAnimationController.mBubbleDraggedOutEnough = false;
                                expandedAnimationController.mMagnetizedBubbleDraggingOut = null;
                                expandedAnimationController.updateBubblePositions();
                            }
                            BubbleStackView bubbleStackView3 = this.this$0;
                            if (bubbleStackView3.mIsExpanded && !z) {
                                BubbleData bubbleData = bubbleStackView3.mBubbleData;
                                if (bubbleWithPredicate == bubbleData.mSelectedBubble) {
                                    bubbleStackView3.setSelectedBubble(bubbleWithPredicate);
                                } else {
                                    bubbleData.setSelectedBubbleInternal(bubbleWithPredicate);
                                    bubbleData.dispatchPendingChanges();
                                }
                            } else {
                                if (!bubbleStackView3.maybeShowStackEdu()) {
                                    BubbleStackView bubbleStackView4 = this.this$0;
                                    if (!bubbleStackView4.mShowedUserEducationInTouchListenerActive) {
                                        bubbleStackView4.mBubbleData.setExpanded(!r7.mExpanded);
                                    }
                                }
                                this.this$0.mShowedUserEducationInTouchListenerActive = false;
                            }
                            break;
                        }
                    }
                    break;
                default:
                    if (this.this$0.maybeShowStackEdu()) {
                        this.this$0.mBubbleToExpandAfterFlyoutCollapse = null;
                    } else {
                        BubbleStackView bubbleStackView5 = this.this$0;
                        bubbleStackView5.mBubbleToExpandAfterFlyoutCollapse = bubbleStackView5.mBubbleData.mSelectedBubble;
                    }
                    BubbleStackView bubbleStackView6 = this.this$0;
                    bubbleStackView6.mFlyout.removeCallbacks(bubbleStackView6.mHideFlyout);
                    this.this$0.mHideFlyout.run();
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RelativeStackPosition {
        public final boolean mOnLeft;
        public final float mVerticalOffsetPercent;

        public RelativeStackPosition(PointF pointF, RectF rectF) {
            this.mOnLeft = pointF.x < rectF.width() / 2.0f;
            this.mVerticalOffsetPercent = Math.max(0.0f, Math.min(1.0f, (pointF.y - rectF.top) / rectF.height()));
        }

        public final PointF getAbsolutePositionInRegion(RectF rectF) {
            return new PointF(this.mOnLeft ? rectF.left : rectF.right, (rectF.height() * this.mVerticalOffsetPercent) + rectF.top);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StackViewState {
        public int numberOfBubbles;
        public boolean onLeft;
        public int selectedIndex;
    }

    /* JADX INFO: renamed from: $r8$lambda$-ZjLLUhyp4r_AkRY0JyfFRuPR2U, reason: not valid java name */
    public static void m2606$r8$lambda$ZjLLUhyp4r_AkRY0JyfFRuPR2U(BubbleStackView bubbleStackView) {
        bubbleStackView.showManageMenu(false);
        BubbleData bubbleData = bubbleStackView.mBubbleData;
        BubbleViewProvider bubbleViewProvider = bubbleData.mSelectedBubble;
        if (bubbleViewProvider == null || !bubbleData.hasBubbleInStackWithKey(bubbleViewProvider.getKey())) {
            return;
        }
        Bubble bubble = (Bubble) bubbleViewProvider;
        Intent settingsIntent = bubble.getSettingsIntent(((FrameLayout) bubbleStackView).mContext);
        bubbleStackView.mBubbleData.setExpanded(false);
        ((FrameLayout) bubbleStackView).mContext.startActivityAsUser(settingsIntent, bubble.mUser);
        bubbleStackView.logBubbleEvent(bubbleViewProvider, 9);
    }

    public static void $r8$lambda$icWgOO4ej8lTU6OehLURc3qiEVE(BubbleStackView bubbleStackView) {
        if (bubbleStackView.mIsExpanded && bubbleStackView.getExpandedView() != null) {
            BubbleViewProvider bubbleViewProvider = bubbleStackView.mBubbleData.mSelectedBubble;
            boolean z = false;
            if ((bubbleViewProvider instanceof Bubble) && ((Bubble) bubbleViewProvider).isChat()) {
                Context context = ((FrameLayout) bubbleStackView).mContext;
                boolean z2 = (!context.getSharedPreferences(context.getPackageName(), 0).getBoolean("HasSeenBubblesManageOnboarding", false) || BubbleDebugConfig.forceShowUserEducation(((FrameLayout) bubbleStackView).mContext)) && bubbleStackView.getExpandedView() != null;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -7905516184626643472L, 3, Boolean.valueOf(z2));
                }
                if (z2 && BubbleDebugConfig.neverShowUserEducation(((FrameLayout) bubbleStackView).mContext)) {
                    Log.w("Bubbles", "Want to show manage edu, but it is forced hidden");
                } else {
                    z = z2;
                }
            }
            if (z) {
                if (bubbleStackView.mManageEduView == null) {
                    ManageEducationView manageEducationView = new ManageEducationView(((FrameLayout) bubbleStackView).mContext, bubbleStackView.mPositioner);
                    bubbleStackView.mManageEduView = manageEducationView;
                    bubbleStackView.addView(manageEducationView);
                }
                BubbleExpandedView expandedView = bubbleStackView.getExpandedView();
                if (expandedView != null) {
                    bubbleStackView.mManageEduView.show(expandedView, bubbleStackView.mStackAnimationController.isStackOnLeftSide());
                }
            }
        }
        bubbleStackView.updateOverflowDotVisibility(true);
    }

    public static void $r8$lambda$kPR5FW85iC9j27VRHv6SqSdUz9E(BubbleStackView bubbleStackView) {
        RelativeStackPosition relativeStackPosition;
        BubblePositioner bubblePositioner = bubbleStackView.mPositioner;
        Context context = ((FrameLayout) bubbleStackView).mContext;
        bubblePositioner.update(DeviceConfig.Companion.create(context, (WindowManager) context.getSystemService(WindowManager.class)));
        bubbleStackView.onDisplaySizeChanged();
        bubbleStackView.mExpandedAnimationController.updateResources();
        ExpandedAnimationController expandedAnimationController = bubbleStackView.mExpandedAnimationController;
        if (expandedAnimationController.mLayout != null) {
            expandedAnimationController.updateBubblePositions();
        }
        StackAnimationController stackAnimationController = bubbleStackView.mStackAnimationController;
        PhysicsAnimationLayout physicsAnimationLayout = stackAnimationController.mLayout;
        if (physicsAnimationLayout != null) {
            stackAnimationController.mBubblePaddingTop = physicsAnimationLayout.getContext().getResources().getDimensionPixelSize(R.dimen.bubble_padding_top);
            PhysicsAnimationLayout physicsAnimationLayout2 = stackAnimationController.mLayout;
            if (physicsAnimationLayout2 != null && stackAnimationController.mMagnetizedStack != null) {
                int i = physicsAnimationLayout2.getResources().getDisplayMetrics().widthPixels;
                stackAnimationController.mMagnetizedStack.flingToTargetWidthPercent = i >= 2000 ? 6.0f : i >= 1500 ? 4.5f : 3.0f;
            }
        }
        bubbleStackView.mBubbleOverflow.updateResources();
        if (!bubbleStackView.isStackEduVisible() && (relativeStackPosition = bubbleStackView.mRelativeStackPositionBeforeRotation) != null) {
            StackAnimationController stackAnimationController2 = bubbleStackView.mStackAnimationController;
            stackAnimationController2.setStackPosition(relativeStackPosition.getAbsolutePositionInRegion(stackAnimationController2.mPositioner.getAllowableStackPositionRegion(stackAnimationController2.mBubbleCountSupplier.f$0.getBubbleCount())));
            bubbleStackView.mRelativeStackPositionBeforeRotation = null;
        }
        if (bubbleStackView.mIsExpanded) {
            bubbleStackView.hideFlyoutImmediate();
            bubbleStackView.mExpandedViewContainer.setAlpha(0.0f);
            bubbleStackView.updateExpandedView();
            bubbleStackView.updateOverflowVisibility();
            bubbleStackView.updatePointerPosition(false);
            bubbleStackView.requestUpdate();
            if (bubbleStackView.mShowingManage) {
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(10);
                bubbleStackView$$ExternalSyntheticLambda0.f$0 = bubbleStackView;
                VarHandle.storeStoreFence();
                bubbleStackView.post(bubbleStackView$$ExternalSyntheticLambda0);
            } else {
                bubbleStackView.showManageMenu(false);
            }
            PointF expandedBubbleXY = bubbleStackView.mPositioner.getExpandedBubbleXY(bubbleStackView.getBubbleIndex(bubbleStackView.mExpandedBubble), bubbleStackView.getState());
            BubblePositioner bubblePositioner2 = bubbleStackView.mPositioner;
            float expandedViewY = bubblePositioner2.getExpandedViewY(bubbleStackView.mExpandedBubble, bubblePositioner2.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x);
            bubbleStackView.mExpandedViewContainer.setTranslationX(0.0f);
            bubbleStackView.mExpandedViewContainer.setTranslationY(expandedViewY);
            bubbleStackView.mExpandedViewContainer.setAlpha(1.0f);
        }
        bubbleStackView.removeOnLayoutChangeListener(bubbleStackView.mOrientationChangedListener);
    }

    /* JADX INFO: renamed from: -$$Nest$manimateDismissBubble, reason: not valid java name */
    public static void m2607$$Nest$manimateDismissBubble(BubbleStackView bubbleStackView, View view, boolean z) {
        bubbleStackView.mViewBeingDismissed = view;
        if (view == null) {
            return;
        }
        if (z) {
            bubbleStackView.mDismissBubbleAnimator.removeAllListeners();
            bubbleStackView.mDismissBubbleAnimator.start();
        } else {
            bubbleStackView.mDismissBubbleAnimator.removeAllListeners();
            bubbleStackView.mDismissBubbleAnimator.addListener(new AnonymousClass13(bubbleStackView, 2));
            bubbleStackView.mDismissBubbleAnimator.reverse();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mresetDismissAnimator, reason: not valid java name */
    public static void m2608$$Nest$mresetDismissAnimator(BubbleStackView bubbleStackView) {
        bubbleStackView.mDismissBubbleAnimator.removeAllListeners();
        bubbleStackView.mDismissBubbleAnimator.cancel();
        View view = bubbleStackView.mViewBeingDismissed;
        if (view != null) {
            view.setAlpha(1.0f);
            bubbleStackView.mViewBeingDismissed = null;
        }
        DismissView dismissView = bubbleStackView.mDismissView;
        if (dismissView != null) {
            dismissView.circle.setScaleX(1.0f);
            bubbleStackView.mDismissView.circle.setScaleY(1.0f);
        }
    }

    public BubbleStackView(Context context, BubbleStackViewManager$Companion$fromBubbleController$1 bubbleStackViewManager$Companion$fromBubbleController$1, BubblePositioner bubblePositioner, BubbleData bubbleData, FloatingContentCoordinator floatingContentCoordinator, BubbleController bubbleController, ShellExecutor shellExecutor, BubbleSessionTrackerImpl bubbleSessionTrackerImpl) {
        PhysicsAnimationLayout physicsAnimationLayout;
        super(context);
        this.mScaleInSpringConfig = new PhysicsAnimator.SpringConfig(300.0f, 0.9f);
        this.mScaleOutSpringConfig = new PhysicsAnimator.SpringConfig(900.0f, 1.0f);
        this.mTranslateSpringConfig = new PhysicsAnimator.SpringConfig(50.0f, 1.0f);
        this.mAfterTransitionRunnable = null;
        this.mStackViewState = new StackViewState();
        AnimatableScaleMatrix animatableScaleMatrix = new AnimatableScaleMatrix();
        animatableScaleMatrix.mScaleX = 1.0f;
        animatableScaleMatrix.mScaleY = 1.0f;
        animatableScaleMatrix.mPivotX = 0.0f;
        animatableScaleMatrix.mPivotY = 0.0f;
        this.mExpandedViewContainerMatrix = animatableScaleMatrix;
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mAnimatingOutSurfaceAlphaAnimator = valueAnimatorOfFloat;
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(22);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideFlyout = bubbleStackView$$ExternalSyntheticLambda0;
        this.mBubbleToExpandAfterFlyoutCollapse = null;
        int i2 = 0;
        this.mIsImeVisible = false;
        int i3 = 1;
        this.mStackOnLeftOrWillBe = true;
        this.mIsGestureInProgress = false;
        this.mTemporarilyInvisible = false;
        this.mIsDraggingStack = false;
        this.mExpandedViewTemporarilyHidden = false;
        this.mRemovingLastBubbleWhileExpanded = false;
        this.mSensitiveNotificationProtectionActive = false;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mExpandedViewAlphaAnimator = valueAnimatorOfFloat2;
        this.mPointerIndexDown = -1;
        this.mShouldReorderBubblesAfterGestureCompletes = false;
        this.mViewUpdatedRequested = false;
        this.mIsExpansionAnimating = false;
        this.mIsBubbleSwitchAnimating = false;
        this.mTempRect = new Rect();
        this.mSystemGestureExclusionRects = Collections.singletonList(new Rect());
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mViewUpdater = anonymousClass2;
        BubbleStackView$$ExternalSyntheticLambda11 bubbleStackView$$ExternalSyntheticLambda11 = new BubbleStackView$$ExternalSyntheticLambda11();
        bubbleStackView$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemGestureExcludeUpdater = bubbleStackView$$ExternalSyntheticLambda11;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFlyoutCollapseProperty = anonymousClass3;
        SpringAnimation springAnimation = new SpringAnimation(this, anonymousClass3);
        this.mFlyoutTransitionSpring = springAnimation;
        this.mFlyoutDragDeltaX = 0.0f;
        BubbleStackView$$ExternalSyntheticLambda12 bubbleStackView$$ExternalSyntheticLambda12 = new BubbleStackView$$ExternalSyntheticLambda12();
        bubbleStackView$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAfterFlyoutTransitionSpring = bubbleStackView$$ExternalSyntheticLambda12;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(i2);
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mIndividualBubbleMagnetListener = anonymousClass4;
        AnonymousClass4 anonymousClass42 = new AnonymousClass4(i3);
        anonymousClass42.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStackMagnetListener = anonymousClass42;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6(i2);
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBubbleClickListener = anonymousClass6;
        this.mBubbleTouchListener = new AnonymousClass7(this, 0);
        this.mContainerSwipeListener = new AnonymousClass7(this, 2);
        AnonymousClass4 anonymousClass43 = new AnonymousClass4(i);
        anonymousClass43.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSwipeUpListener = anonymousClass43;
        AnonymousClass6 anonymousClass62 = new AnonymousClass6(i3);
        anonymousClass62.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFlyoutClickListener = anonymousClass62;
        this.mFlyoutTouchListener = new AnonymousClass7(this, 1);
        this.mShowingManage = false;
        this.mShowedUserEducationInTouchListenerActive = false;
        this.mManageSpringConfig = new PhysicsAnimator.SpringConfig(1500.0f, 0.75f);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(i3);
        bubbleStackView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimateTemporarilyInvisibleImmediate = bubbleStackView$$ExternalSyntheticLambda02;
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda03 = new BubbleStackView$$ExternalSyntheticLambda0(i);
        bubbleStackView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimateStashedState = bubbleStackView$$ExternalSyntheticLambda03;
        this.mMainExecutor = shellExecutor;
        this.mManager = bubbleStackViewManager$Companion$fromBubbleController$1;
        this.mPositioner = bubblePositioner;
        this.mBubbleData = bubbleData;
        this.mSysuiProxyProvider = bubbleController;
        this.mSessionTracker = bubbleSessionTrackerImpl;
        Resources resources = getResources();
        this.mBubbleSize = resources.getDimensionPixelSize(R.dimen.bubble_size);
        int i4 = bubblePositioner.mBubbleElevation;
        this.mBubbleElevation = i4;
        this.mBubbleTouchPadding = resources.getDimensionPixelSize(R.dimen.bubble_touch_padding);
        this.mExpandedViewPadding = resources.getDimensionPixelSize(R.dimen.bubble_expanded_view_padding);
        TypedArray typedArrayObtainStyledAttributes = ((FrameLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.attr.dialogCornerRadius});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.mCornerRadius = dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda04 = new BubbleStackView$$ExternalSyntheticLambda0(3);
        bubbleStackView$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        BubbleStackView$$ExternalSyntheticLambda16 bubbleStackView$$ExternalSyntheticLambda16 = new BubbleStackView$$ExternalSyntheticLambda16();
        bubbleStackView$$ExternalSyntheticLambda16.f$0 = this;
        VarHandle.storeStoreFence();
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda05 = new BubbleStackView$$ExternalSyntheticLambda0(4);
        bubbleStackView$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        StackAnimationController stackAnimationController = new StackAnimationController();
        stackAnimationController.mAnimateOutSpringConfig = new PhysicsAnimator.SpringConfig(700.0f, 1.0f);
        stackAnimationController.mStackPosition = new PointF(-1.0f, -1.0f);
        stackAnimationController.mAnimatingToBounds = new Rect();
        stackAnimationController.mStackMovedToStartPosition = false;
        stackAnimationController.mPreImeY = -1.4E-45f;
        stackAnimationController.mStackPositionAnimations = new HashMap();
        stackAnimationController.mIsMovingFromFlinging = false;
        stackAnimationController.mFirstBubbleSpringingToTouch = false;
        stackAnimationController.mSpringToTouchOnNextMotionEvent = false;
        StackAnimationController.AnonymousClass1 anonymousClass1 = new StackAnimationController.AnonymousClass1();
        anonymousClass1.this$0 = stackAnimationController;
        anonymousClass1.mFloatingBoundsOnScreen = new Rect();
        VarHandle.storeStoreFence();
        stackAnimationController.mStackFloatingContent = anonymousClass1;
        stackAnimationController.mFloatingContentCoordinator = floatingContentCoordinator;
        stackAnimationController.mBubbleCountSupplier = bubbleStackView$$ExternalSyntheticLambda16;
        stackAnimationController.mOnBubbleAnimatedOutAction = bubbleStackView$$ExternalSyntheticLambda04;
        stackAnimationController.mOnStackAnimationFinished = bubbleStackView$$ExternalSyntheticLambda05;
        stackAnimationController.mPositioner = bubblePositioner;
        VarHandle.storeStoreFence();
        this.mStackAnimationController = stackAnimationController;
        ExpandedAnimationController expandedAnimationController = new ExpandedAnimationController();
        expandedAnimationController.mAnimateOutSpringConfig = new PhysicsAnimator.SpringConfig(400.0f, 1.0f);
        expandedAnimationController.mAnimatingExpand = false;
        expandedAnimationController.mPreparingToCollapse = false;
        expandedAnimationController.mAnimatingCollapse = false;
        expandedAnimationController.mFadeBubblesDuringCollapse = false;
        expandedAnimationController.mSpringingBubbleToTouch = false;
        expandedAnimationController.mSpringToTouchOnNextMotionEvent = false;
        expandedAnimationController.mBubbleDraggedOutEnough = false;
        expandedAnimationController.mPositioner = bubblePositioner;
        expandedAnimationController.updateResources();
        expandedAnimationController.mOnBubbleAnimatedOutAction = bubbleStackView$$ExternalSyntheticLambda04;
        expandedAnimationController.mCollapsePoint = bubblePositioner.getDefaultStartPosition(false);
        expandedAnimationController.mBubbleStackView = this;
        VarHandle.storeStoreFence();
        this.mExpandedAnimationController = expandedAnimationController;
        ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = new ExpandedViewAnimationControllerImpl();
        expandedViewAnimationControllerImpl.mFlingAnimationUtils = new FlingAnimationUtils(context.getResources().getDisplayMetrics(), 0.25f);
        expandedViewAnimationControllerImpl.mMinFlingVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        expandedViewAnimationControllerImpl.mPositioner = bubblePositioner;
        VarHandle.storeStoreFence();
        this.mExpandedViewAnimationController = expandedViewAnimationControllerImpl;
        this.mSurfaceSynchronizer = DEFAULT_SURFACE_SYNCHRONIZER;
        setLayoutDirection(0);
        PhysicsAnimationLayout physicsAnimationLayout2 = new PhysicsAnimationLayout(context);
        physicsAnimationLayout2.mEndActionForProperty = new HashMap();
        VarHandle.storeStoreFence();
        this.mBubbleContainer = physicsAnimationLayout2;
        physicsAnimationLayout2.setActiveController(stackAnimationController);
        float f = i4;
        physicsAnimationLayout2.setElevation(f);
        physicsAnimationLayout2.setClipChildren(false);
        addView(physicsAnimationLayout2, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.mExpandedViewContainer = frameLayout;
        frameLayout.setElevation(f);
        frameLayout.setClipChildren(false);
        addView(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.mAnimatingOutSurfaceContainer = frameLayout2;
        frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        addView(frameLayout2);
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.mAnimatingOutSurfaceView = surfaceView;
        surfaceView.setZOrderOnTop(true);
        surfaceView.setCornerRadius(ScreenDecorationsUtils.supportsRoundedCornersOnWindows(((FrameLayout) this).mContext.getResources()) ? dimensionPixelSize : 0.0f);
        surfaceView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        SurfaceHolder holder = surfaceView.getHolder();
        AnonymousClass12 anonymousClass12 = new AnonymousClass12();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        holder.addCallback(anonymousClass12);
        frameLayout2.addView(surfaceView);
        frameLayout2.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        setUpManageMenu();
        setUpFlyout();
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(200.0f);
        springForce.setDampingRatio(0.75f);
        springAnimation.mSpring = springForce;
        springAnimation.addEndListener(bubbleStackView$$ExternalSyntheticLambda12);
        setUpDismissView();
        setClipChildren(false);
        setFocusable(true);
        physicsAnimationLayout2.bringToFront();
        BubbleOverflow bubbleOverflow = bubbleData.mOverflow;
        this.mBubbleOverflow = bubbleOverflow;
        this.mShowingOverflow = true;
        BadgedImageView iconView = bubbleOverflow.getIconView$1();
        if (iconView != null && (physicsAnimationLayout = (PhysicsAnimationLayout) iconView.getParent()) != null) {
            physicsAnimationLayout.removeViewNoAnimation(iconView);
        }
        BadgedImageView iconView2 = bubbleOverflow.getIconView$1();
        int childCount = physicsAnimationLayout2.getChildCount();
        int i5 = this.mBubbleSize;
        physicsAnimationLayout2.addViewInternal(iconView2, childCount, new FrameLayout.LayoutParams(i5, i5), false);
        updateOverflow();
        BadgedImageView iconView3 = bubbleOverflow.getIconView$1();
        BubbleStackView$$ExternalSyntheticLambda8 bubbleStackView$$ExternalSyntheticLambda8 = new BubbleStackView$$ExternalSyntheticLambda8(4);
        bubbleStackView$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        iconView3.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda8);
        View view = new View(getContext());
        this.mScrim = view;
        view.setImportantForAccessibility(2);
        view.setBackgroundDrawable(new ColorDrawable(getResources().getColor(android.R.color.system_neutral1_1000)));
        addView(view);
        view.setAlpha(0.0f);
        View view2 = new View(getContext());
        this.mManageMenuScrim = view2;
        view2.setImportantForAccessibility(2);
        view2.setBackgroundDrawable(new ColorDrawable(getResources().getColor(android.R.color.system_neutral1_1000)));
        addView(view2, new FrameLayout.LayoutParams(-1, -1));
        view2.setAlpha(0.0f);
        view2.setVisibility(4);
        BubbleStackView$$ExternalSyntheticLambda18 bubbleStackView$$ExternalSyntheticLambda18 = new BubbleStackView$$ExternalSyntheticLambda18();
        bubbleStackView$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrientationChangedListener = bubbleStackView$$ExternalSyntheticLambda18;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mDismissBubbleAnimator = valueAnimatorOfFloat3;
        BubbleStackView$$ExternalSyntheticLambda19 bubbleStackView$$ExternalSyntheticLambda19 = new BubbleStackView$$ExternalSyntheticLambda19();
        bubbleStackView$$ExternalSyntheticLambda19.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda19.f$1 = getResources().getDimensionPixelSize(R.dimen.dismiss_circle_small) / getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size);
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda19);
        BubbleStackView$$ExternalSyntheticLambda8 bubbleStackView$$ExternalSyntheticLambda82 = new BubbleStackView$$ExternalSyntheticLambda8(0);
        bubbleStackView$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(bubbleStackView$$ExternalSyntheticLambda82);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        TimeInterpolator timeInterpolator = Interpolators.PANEL_CLOSE_ACCELERATED;
        viewPropertyAnimatorAnimate.setInterpolator(timeInterpolator).setDuration(320L);
        valueAnimatorOfFloat2.setDuration(150L);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i6 = 0;
        valueAnimatorOfFloat2.addListener(new AnonymousClass13(this, i6));
        BubbleStackView$$ExternalSyntheticLambda9 bubbleStackView$$ExternalSyntheticLambda9 = new BubbleStackView$$ExternalSyntheticLambda9(i6);
        bubbleStackView$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda9);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        int i7 = 1;
        BubbleStackView$$ExternalSyntheticLambda9 bubbleStackView$$ExternalSyntheticLambda92 = new BubbleStackView$$ExternalSyntheticLambda9(i7);
        bubbleStackView$$ExternalSyntheticLambda92.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda92);
        valueAnimatorOfFloat.addListener(new AnonymousClass13(this, i7));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addBubble(com.android.wm.shell.bubbles.Bubble r7) {
        /*
            r6 = this;
            int r0 = r6.getBubbleCount()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto La
            r0 = r1
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L1e
            boolean r3 = r6.shouldShowStackEdu()
            if (r3 == 0) goto L1e
            com.android.wm.shell.bubbles.animation.StackAnimationController r3 = r6.mStackAnimationController
            com.android.wm.shell.bubbles.BubblePositioner r4 = r6.mPositioner
            android.graphics.PointF r4 = r4.getDefaultStartPosition(r2)
            r3.setStackPosition(r4)
        L1e:
            com.android.wm.shell.bubbles.BadgedImageView r3 = r7.mIconView
            if (r3 != 0) goto L23
            return
        L23:
            if (r0 == 0) goto L54
            com.android.wm.shell.bubbles.Bubble$BubbleType r3 = r7.mType
            com.android.wm.shell.bubbles.Bubble$BubbleType r4 = com.android.wm.shell.bubbles.Bubble.BubbleType.TYPE_NOTE
            if (r3 != r4) goto L54
            com.android.wm.shell.bubbles.BubblePositioner r3 = r6.mPositioner
            android.graphics.PointF r4 = r3.getDefaultStartPosition(r2)
            android.graphics.PointF r3 = r3.mRestingStackPosition
            if (r3 == 0) goto L3c
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3c
            goto L54
        L3c:
            com.android.wm.shell.bubbles.BubblePositioner r0 = r6.mPositioner
            android.graphics.PointF r0 = r0.getDefaultStartPosition(r1)
            com.android.wm.shell.bubbles.BubblePositioner r3 = r6.mPositioner
            boolean r3 = r3.isStackOnLeft(r0)
            r6.mStackOnLeftOrWillBe = r3
            com.android.wm.shell.bubbles.animation.StackAnimationController r3 = r6.mStackAnimationController
            r3.setStackPosition(r0)
            com.android.wm.shell.bubbles.animation.ExpandedAnimationController r3 = r6.mExpandedAnimationController
            r3.mCollapsePoint = r0
            goto L5e
        L54:
            if (r0 == 0) goto L5e
            com.android.wm.shell.bubbles.animation.StackAnimationController r0 = r6.mStackAnimationController
            boolean r0 = r0.isStackOnLeftSide()
            r6.mStackOnLeftOrWillBe = r0
        L5e:
            com.android.wm.shell.bubbles.BadgedImageView r0 = r7.mIconView
            com.android.wm.shell.bubbles.animation.StackAnimationController r3 = r6.mStackAnimationController
            android.graphics.PointF r3 = r3.mStackPosition
            float r3 = r3.x
            r0.setTranslationX(r3)
            com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout r0 = r6.mBubbleContainer
            com.android.wm.shell.bubbles.BadgedImageView r3 = r7.mIconView
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            com.android.wm.shell.bubbles.BubblePositioner r5 = r6.mPositioner
            int r5 = r5.mBubbleSize
            r4.<init>(r5, r5)
            r0.addViewInternal(r3, r2, r4, r2)
            com.android.wm.shell.bubbles.BadgedImageView r0 = r7.mIconView
            boolean r2 = r6.mStackOnLeftOrWillBe
            r2 = r2 ^ r1
            r0.mBadgeOnLeft = r2
            com.android.launcher3.icons.DotRenderer$DrawParams r3 = r0.mDrawParams
            r3.leftAlign = r2
            r0.invalidate()
            r0.showBadge()
            com.android.wm.shell.bubbles.BadgedImageView r0 = r7.mIconView
            com.android.wm.shell.bubbles.BubbleStackView$6 r2 = r6.mBubbleClickListener
            r0.setOnClickListener(r2)
            com.android.wm.shell.bubbles.BadgedImageView r0 = r7.mIconView
            com.android.wm.shell.bubbles.BubbleStackView$7 r2 = r6.mBubbleTouchListener
            r0.setOnTouchListener(r2)
            boolean r0 = r6.mIsExpanded
            r6.updateBubbleShadows(r0)
            r6.animateInFlyoutForBubble(r7)
            r6.requestUpdate()
            r6.logBubbleEvent(r7, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleStackView.addBubble(com.android.wm.shell.bubbles.Bubble):void");
    }

    public final void animateFlyoutCollapsed(float f, boolean z) {
        float f2;
        boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
        this.mFlyoutTransitionSpring.mSpring.setStiffness(this.mBubbleToExpandAfterFlyoutCollapse != null ? 1500.0f : 200.0f);
        SpringAnimation springAnimation = this.mFlyoutTransitionSpring;
        springAnimation.mValue = this.mFlyoutDragDeltaX;
        springAnimation.mStartValueIsSet = true;
        springAnimation.mVelocity = f;
        if (z) {
            int width = this.mFlyout.getWidth();
            if (zIsStackOnLeftSide) {
                width = -width;
            }
            f2 = width;
        } else {
            f2 = 0.0f;
        }
        springAnimation.animateToFinalPosition(f2);
    }

    public void animateInFlyoutForBubble(Bubble bubble) {
        Bubble.FlyoutMessage flyoutMessage = bubble.mFlyoutMessage;
        BadgedImageView badgedImageView = bubble.mIconView;
        BadgedImageView.SuppressionFlag suppressionFlag = BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE;
        if (flyoutMessage == null || flyoutMessage.message == null || !bubble.showFlyout() || isStackEduVisible() || this.mIsExpanded || this.mIsExpansionAnimating || this.mIsGestureInProgress || this.mSensitiveNotificationProtectionActive || this.mBubbleToExpandAfterFlyoutCollapse != null || badgedImageView == null) {
            if (badgedImageView == null || this.mFlyout.getVisibility() == 0) {
                return;
            }
            badgedImageView.removeDotSuppressionFlag(suppressionFlag);
            return;
        }
        int i = 1;
        int i2 = 0;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -5321455237929157307L, 0, String.valueOf(bubble.mKey));
        }
        this.mFlyoutDragDeltaX = 0.0f;
        this.mFlyout.removeCallbacks(this.mAnimateInFlyout);
        BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda5 = this.mAfterFlyoutHidden;
        if (bubbleStackView$$ExternalSyntheticLambda5 != null) {
            bubbleStackView$$ExternalSyntheticLambda5.run();
            this.mAfterFlyoutHidden = null;
        }
        BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda52 = new BubbleStackView$$ExternalSyntheticLambda5(i2);
        bubbleStackView$$ExternalSyntheticLambda52.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda52.f$1 = bubble;
        VarHandle.storeStoreFence();
        this.mAfterFlyoutHidden = bubbleStackView$$ExternalSyntheticLambda52;
        BadgedImageView badgedImageView2 = bubble.mIconView;
        if (badgedImageView2.mDotSuppressionFlags.add(suppressionFlag)) {
            badgedImageView2.updateDotVisibility(false);
        }
        BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda53 = new BubbleStackView$$ExternalSyntheticLambda5(i);
        bubbleStackView$$ExternalSyntheticLambda53.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda53.f$1 = bubble;
        VarHandle.storeStoreFence();
        post(bubbleStackView$$ExternalSyntheticLambda53);
        this.mFlyout.removeCallbacks(this.mHideFlyout);
        this.mFlyout.postDelayed(this.mHideFlyout, 5000L);
        logBubbleEvent(bubble, 16);
    }

    public final void animateShadows() {
        int bubbleCount = getBubbleCount();
        for (int i = 0; i < bubbleCount; i++) {
            BadgedImageView badgedImageView = (BadgedImageView) this.mBubbleContainer.getChildAt(i);
            if (i >= 2) {
                badgedImageView.animate().translationZ(0.0f).start();
            }
        }
    }

    public final void dismissBubbleIfExists(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider == null || !this.mBubbleData.hasBubbleInStackWithKey(bubbleViewProvider.getKey())) {
            return;
        }
        if (this.mIsExpanded && Collections.unmodifiableList(this.mBubbleData.mBubbles).size() > 1 && bubbleViewProvider.equals(this.mExpandedBubble)) {
            this.mIsBubbleSwitchAnimating = true;
        }
        this.mBubbleData.dismissBubbleWithKey(1, bubbleViewProvider.getKey());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getActionIndex() != this.mPointerIndexDown) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.mPointerIndexDown = motionEvent.getActionIndex();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.mPointerIndexDown = -1;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!zDispatchTouchEvent && !this.mIsExpanded && this.mIsGestureInProgress) {
            zDispatchTouchEvent = this.mBubbleTouchListener.onTouch(this, motionEvent);
        }
        boolean z = (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true;
        this.mIsGestureInProgress = z;
        if (this.mShouldReorderBubblesAfterGestureCompletes && !z) {
            this.mShouldReorderBubblesAfterGestureCompletes = false;
            updateBubbleOrderInternal(Collections.unmodifiableList(this.mBubbleData.mBubbles), false);
        }
        return zDispatchTouchEvent;
    }

    public final int getBubbleCount() {
        int childCount = this.mBubbleContainer.getChildCount();
        return this.mShowingOverflow ? childCount - 1 : childCount;
    }

    public final int getBubbleIndex(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider == null) {
            return -1;
        }
        return this.mBubbleContainer.indexOfChild(bubbleViewProvider.getIconView$1());
    }

    public BubbleViewProvider getExpandedBubble() {
        return this.mExpandedBubble;
    }

    public final BubbleExpandedView getExpandedView() {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider != null) {
            return bubbleViewProvider.getExpandedView();
        }
        return null;
    }

    public final StackViewState getState() {
        this.mStackViewState.numberOfBubbles = this.mBubbleContainer.getChildCount();
        this.mStackViewState.selectedIndex = getBubbleIndex(this.mExpandedBubble);
        StackViewState stackViewState = this.mStackViewState;
        stackViewState.onLeft = this.mStackOnLeftOrWillBe;
        return stackViewState;
    }

    public final void hideFlyoutImmediate() {
        this.mFlyout.removeCallbacks(this.mAnimateInFlyout);
        BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda5 = this.mAfterFlyoutHidden;
        if (bubbleStackView$$ExternalSyntheticLambda5 != null) {
            bubbleStackView$$ExternalSyntheticLambda5.run();
            this.mAfterFlyoutHidden = null;
        }
        this.mFlyout.removeCallbacks(this.mAnimateInFlyout);
        this.mFlyout.removeCallbacks(this.mHideFlyout);
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda52 = bubbleFlyoutView.mOnHide;
        if (bubbleStackView$$ExternalSyntheticLambda52 != null) {
            bubbleStackView$$ExternalSyntheticLambda52.run();
            bubbleFlyoutView.mOnHide = null;
        }
        bubbleFlyoutView.setVisibility(8);
    }

    public boolean isManageEduVisible() {
        ManageEducationView manageEducationView = this.mManageEduView;
        return manageEducationView != null && manageEducationView.getVisibility() == 0;
    }

    public boolean isManageMenuDontBubbleVisible() {
        ViewGroup viewGroup = this.mManageDontBubbleView;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    public boolean isManageMenuSettingsVisible() {
        ViewGroup viewGroup = this.mManageSettingsView;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    public boolean isStackEduVisible() {
        StackEducationView stackEducationView = this.mStackEduView;
        return stackEducationView != null && stackEducationView.getVisibility() == 0;
    }

    public final void logBubbleEvent(BubbleViewProvider bubbleViewProvider, int i) {
        String str = (bubbleViewProvider == null || !(bubbleViewProvider instanceof Bubble)) ? "null" : ((Bubble) bubbleViewProvider).mPackageName;
        BubbleData bubbleData = this.mBubbleData;
        int bubbleCount = getBubbleCount();
        int bubbleIndex = getBubbleIndex(bubbleViewProvider);
        BigDecimal bigDecimal = new BigDecimal(this.mPositioner.mPositionRect.width() > 0 ? this.mStackAnimationController.mStackPosition.x / r1 : 0.0f);
        RoundingMode roundingMode = RoundingMode.CEILING;
        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
        float fFloatValue = bigDecimal.setScale(4, roundingMode2).floatValue();
        float fFloatValue2 = new BigDecimal(this.mPositioner.mPositionRect.height() > 0 ? this.mStackAnimationController.mStackPosition.y / r1 : 0.0f).setScale(4, roundingMode2).floatValue();
        BubbleLogger bubbleLogger = bubbleData.mLogger;
        if (bubbleViewProvider == null) {
            bubbleLogger.getClass();
            FrameworkStatsLog.write(149, str, (String) null, 0, 0, bubbleCount, i, fFloatValue, fFloatValue2, false, false, false);
        } else if (bubbleViewProvider.getKey().equals("Overflow")) {
            if (i == 3) {
                bubbleLogger.mUiEventLogger.log(BubbleLogger.Event.BUBBLE_OVERFLOW_SELECTED, bubbleData.mCurrentUserId, str);
            }
        } else {
            Bubble bubble = (Bubble) bubbleViewProvider;
            bubbleLogger.getClass();
            FrameworkStatsLog.write(149, str, bubble.mChannelId, bubble.mNotificationId, bubbleIndex, bubbleCount, i, fFloatValue, fFloatValue2, bubble.showInShade(), false, false);
        }
    }

    public final boolean maybeShowStackEdu() {
        if (!shouldShowStackEdu() || this.mIsExpanded) {
            return false;
        }
        if (this.mStackEduView == null) {
            BubbleStackViewManager$Companion$fromBubbleController$1 bubbleStackViewManager$Companion$fromBubbleController$1 = this.mManager;
            Objects.requireNonNull(bubbleStackViewManager$Companion$fromBubbleController$1);
            BubbleStackView$$ExternalSyntheticLambda29 bubbleStackView$$ExternalSyntheticLambda29 = new BubbleStackView$$ExternalSyntheticLambda29();
            bubbleStackView$$ExternalSyntheticLambda29.f$0 = bubbleStackViewManager$Companion$fromBubbleController$1;
            VarHandle.storeStoreFence();
            this.mStackEducationViewManager = bubbleStackView$$ExternalSyntheticLambda29;
            StackEducationView stackEducationView = new StackEducationView(((FrameLayout) this).mContext, this.mPositioner, this.mStackEducationViewManager);
            this.mStackEduView = stackEducationView;
            addView(stackEducationView);
        }
        return showStackEdu();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WindowManager windowManager = (WindowManager) ((FrameLayout) this).mContext.getSystemService(WindowManager.class);
        BubblePositioner bubblePositioner = this.mPositioner;
        Context context = ((FrameLayout) this).mContext;
        Objects.requireNonNull(windowManager);
        bubblePositioner.update(DeviceConfig.Companion.create(context, windowManager));
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
        getViewTreeObserver().addOnDrawListener(this.mSystemGestureExcludeUpdater);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        this.mTempRect.setEmpty();
        Rect rect = this.mTempRect;
        if (isStackEduVisible()) {
            rect.set(0, 0, getWidth(), getHeight());
        } else {
            if (this.mIsExpanded) {
                this.mBubbleContainer.getBoundsOnScreen(rect);
                int i = rect.bottom;
                BubblePositioner bubblePositioner = this.mPositioner;
                rect.bottom = i - (bubblePositioner.mImeVisible ? bubblePositioner.mImeHeight : 0);
            } else if (getBubbleCount() > 0 || this.mBubbleData.isShowingOverflow()) {
                this.mBubbleContainer.getChildAt(0).getBoundsOnScreen(rect);
                int i2 = rect.top;
                int i3 = this.mBubbleTouchPadding;
                rect.top = i2 - i3;
                rect.left -= i3;
                rect.right += i3;
                rect.bottom += i3;
            }
            if (this.mFlyout.getVisibility() == 0) {
                Rect rect2 = new Rect();
                this.mFlyout.getBoundsOnScreen(rect2);
                rect.union(rect2);
            }
        }
        internalInsetsInfo.touchableRegion.set(this.mTempRect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.mViewUpdater);
        getViewTreeObserver().removeOnDrawListener(this.mSystemGestureExcludeUpdater);
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        stopMonitoringSwipeUpGesture();
    }

    public final void onDisplaySizeChanged() {
        updateOverflow();
        setUpFlyout();
        setUpDismissView();
        updateUserEdu();
        this.mBubbleSize = this.mPositioner.mBubbleSize;
        for (Bubble bubble : Collections.unmodifiableList(this.mBubbleData.mBubbles)) {
            BadgedImageView badgedImageView = bubble.mIconView;
            if (badgedImageView == null) {
                Log.w("Bubbles", "Display size changed. Icon null: " + bubble);
            } else {
                int i = this.mBubbleSize;
                badgedImageView.setLayoutParams(new FrameLayout.LayoutParams(i, i));
                BubbleExpandedView bubbleExpandedView = bubble.mExpandedView;
                if (bubbleExpandedView != null) {
                    bubbleExpandedView.updateDimensions();
                }
            }
        }
        if (this.mShowingOverflow) {
            BadgedImageView iconView = this.mBubbleOverflow.getIconView$1();
            int i2 = this.mBubbleSize;
            iconView.setLayoutParams(new FrameLayout.LayoutParams(i2, i2));
        }
        this.mExpandedAnimationController.updateResources();
        StackAnimationController stackAnimationController = this.mStackAnimationController;
        PhysicsAnimationLayout physicsAnimationLayout = stackAnimationController.mLayout;
        if (physicsAnimationLayout != null) {
            stackAnimationController.mBubblePaddingTop = physicsAnimationLayout.getContext().getResources().getDimensionPixelSize(R.dimen.bubble_padding_top);
            PhysicsAnimationLayout physicsAnimationLayout2 = stackAnimationController.mLayout;
            if (physicsAnimationLayout2 != null && stackAnimationController.mMagnetizedStack != null) {
                int i3 = physicsAnimationLayout2.getResources().getDisplayMetrics().widthPixels;
                stackAnimationController.mMagnetizedStack.flingToTargetWidthPercent = i3 >= 2000 ? 6.0f : i3 >= 1500 ? 4.5f : 3.0f;
            }
        }
        this.mDismissView.updateResources();
        this.mMagneticTarget.magneticFieldRadiusPx = this.mBubbleSize * 2;
        int i4 = 0;
        if (!isStackEduVisible()) {
            StackAnimationController stackAnimationController2 = this.mStackAnimationController;
            PointF restingPosition = this.mPositioner.getRestingPosition();
            RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(getBubbleCount());
            boolean z = restingPosition.x < allowableStackPositionRegion.width() / 2.0f;
            float fMax = Math.max(0.0f, Math.min(1.0f, (restingPosition.y - allowableStackPositionRegion.top) / allowableStackPositionRegion.height()));
            RectF allowableStackPositionRegion2 = stackAnimationController2.mPositioner.getAllowableStackPositionRegion(stackAnimationController2.mBubbleCountSupplier.f$0.getBubbleCount());
            stackAnimationController2.setStackPosition(new PointF(z ? allowableStackPositionRegion2.left : allowableStackPositionRegion2.right, (allowableStackPositionRegion2.height() * fMax) + allowableStackPositionRegion2.top));
        }
        if (this.mIsExpanded) {
            updateExpandedView();
        }
        setUpManageMenu();
        if (this.mShowingManage) {
            BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(i4);
            bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            post(bubbleStackView$$ExternalSyntheticLambda0);
        }
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        setupLocalMenu(accessibilityNodeInfo);
    }

    public final void onOrientationChanged() {
        this.mRelativeStackPositionBeforeRotation = new RelativeStackPosition(this.mPositioner.getRestingPosition(), this.mPositioner.getAllowableStackPositionRegion(getBubbleCount()));
        addOnLayoutChangeListener(this.mOrientationChangedListener);
        hideFlyoutImmediate();
    }

    public final boolean performAccessibilityActionInternal(int i, Bundle bundle) {
        if (super.performAccessibilityActionInternal(i, bundle)) {
            return true;
        }
        RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(getBubbleCount());
        if (i == 1048576) {
            this.mBubbleData.dismissAll(6);
            announceForAccessibility(getResources().getString(R.string.accessibility_bubble_dismissed));
            return true;
        }
        if (i == 524288) {
            this.mBubbleData.setExpanded(false);
            return true;
        }
        if (i == 262144) {
            this.mBubbleData.setExpanded(true);
            return true;
        }
        if (i == R.id.action_move_top_left) {
            this.mStackAnimationController.springStack(allowableStackPositionRegion.left, allowableStackPositionRegion.top, 700.0f);
            return true;
        }
        if (i == R.id.action_move_top_right) {
            this.mStackAnimationController.springStack(allowableStackPositionRegion.right, allowableStackPositionRegion.top, 700.0f);
            return true;
        }
        if (i == R.id.action_move_bottom_left) {
            this.mStackAnimationController.springStack(allowableStackPositionRegion.left, allowableStackPositionRegion.bottom, 700.0f);
            return true;
        }
        if (i != R.id.action_move_bottom_right) {
            return false;
        }
        this.mStackAnimationController.springStack(allowableStackPositionRegion.right, allowableStackPositionRegion.bottom, 700.0f);
        return true;
    }

    public final void releaseAnimatingOutBubbleBuffer() {
        ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer = this.mAnimatingOutBubbleBuffer;
        if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer().isClosed()) {
            return;
        }
        this.mAnimatingOutBubbleBuffer.getHardwareBuffer().close();
    }

    public final void requestUpdate() {
        if (this.mViewUpdatedRequested || this.mIsExpansionAnimating) {
            return;
        }
        this.mViewUpdatedRequested = true;
        getViewTreeObserver().addOnPreDrawListener(this.mViewUpdater);
        invalidate();
    }

    public final void screenshotAnimatingOutBubbleIntoSurface(BubbleStackView$$ExternalSyntheticLambda1 bubbleStackView$$ExternalSyntheticLambda1) {
        float paddingLeft;
        int[] locationOnScreen;
        BubbleExpandedView expandedView = getExpandedView();
        if (!this.mIsExpanded || expandedView == null) {
            bubbleStackView$$ExternalSyntheticLambda1.accept(Boolean.FALSE);
            return;
        }
        if (this.mAnimatingOutBubbleBuffer != null) {
            releaseAnimatingOutBubbleBuffer();
        }
        try {
            this.mAnimatingOutBubbleBuffer = expandedView.snapshotActivitySurface();
        } catch (Exception e) {
            Log.wtf("Bubbles", e);
            bubbleStackView$$ExternalSyntheticLambda1.accept(Boolean.FALSE);
        }
        ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer = this.mAnimatingOutBubbleBuffer;
        if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer() == null) {
            bubbleStackView$$ExternalSyntheticLambda1.accept(Boolean.FALSE);
            return;
        }
        PhysicsAnimator.Companion.getInstance(this.mAnimatingOutSurfaceContainer).cancel();
        this.mAnimatingOutSurfaceContainer.setScaleX(1.0f);
        this.mAnimatingOutSurfaceContainer.setScaleY(1.0f);
        if (this.mPositioner.showBubblesVertically() && this.mStackOnLeftOrWillBe) {
            int paddingLeft2 = this.mExpandedViewContainer.getPaddingLeft();
            BubblePositioner bubblePositioner = this.mPositioner;
            paddingLeft = (bubblePositioner.mPointerHeight - bubblePositioner.mPointerOverlap) + paddingLeft2;
        } else {
            paddingLeft = this.mExpandedViewContainer.getPaddingLeft();
        }
        this.mAnimatingOutSurfaceContainer.setTranslationX(paddingLeft);
        this.mAnimatingOutSurfaceContainer.setTranslationY(0.0f);
        int i = 0;
        if (expandedView.mIsOverflow) {
            locationOnScreen = expandedView.mOverflowView.getLocationOnScreen();
        } else {
            TaskView taskView = expandedView.mTaskView;
            locationOnScreen = taskView != null ? taskView.getLocationOnScreen() : new int[]{0, 0};
        }
        this.mAnimatingOutSurfaceContainer.setTranslationY(locationOnScreen[1] - this.mAnimatingOutSurfaceView.getLocationOnScreen()[1]);
        this.mAnimatingOutSurfaceView.getLayoutParams().width = this.mAnimatingOutBubbleBuffer.getHardwareBuffer().getWidth();
        this.mAnimatingOutSurfaceView.getLayoutParams().height = this.mAnimatingOutBubbleBuffer.getHardwareBuffer().getHeight();
        this.mAnimatingOutSurfaceView.requestLayout();
        BubbleStackView$$ExternalSyntheticLambda33 bubbleStackView$$ExternalSyntheticLambda33 = new BubbleStackView$$ExternalSyntheticLambda33(i);
        bubbleStackView$$ExternalSyntheticLambda33.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda33.f$1 = bubbleStackView$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        post(bubbleStackView$$ExternalSyntheticLambda33);
    }

    public final void setExpanded(boolean z, boolean z2) {
        if (!z) {
            releaseAnimatingOutBubbleBuffer();
        }
        boolean z3 = this.mIsExpanded;
        if (z == z3) {
            return;
        }
        if (z3) {
            stopMonitoringSwipeUpGesture();
        }
        BubbleStackView$$ExternalSyntheticLambda20 bubbleStackView$$ExternalSyntheticLambda20 = new BubbleStackView$$ExternalSyntheticLambda20();
        bubbleStackView$$ExternalSyntheticLambda20.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda20.f$1 = z;
        bubbleStackView$$ExternalSyntheticLambda20.f$2 = z3;
        bubbleStackView$$ExternalSyntheticLambda20.f$3 = z2;
        VarHandle.storeStoreFence();
        if (this.mPositioner.mImeVisible) {
            this.mManager.$controller.hideCurrentInputMethod(bubbleStackView$$ExternalSyntheticLambda20);
            return;
        }
        BubbleController bubbleController = this.mManager.$controller;
        BubbleLog.d$default(4, "BubbleController.clearImeHiddenRunnable() runnable=%s", new Object[]{bubbleController.mOnImeHidden});
        bubbleController.mOnImeHidden = null;
        bubbleStackView$$ExternalSyntheticLambda20.run();
    }

    public final void setFlyoutStateForDragLength(float f) {
        if (this.mFlyout.getWidth() <= 0) {
            return;
        }
        boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
        this.mFlyoutDragDeltaX = f;
        if (zIsStackOnLeftSide) {
            f = -f;
        }
        float width = f / this.mFlyout.getWidth();
        float width2 = 0.0f;
        this.mFlyout.setCollapsePercent(Math.min(1.0f, Math.max(0.0f, width)));
        if (width < 0.0f || width > 1.0f) {
            boolean z = false;
            boolean z2 = width > 1.0f;
            if ((zIsStackOnLeftSide && width > 1.0f) || (!zIsStackOnLeftSide && width < 0.0f)) {
                z = true;
            }
            width2 = (this.mFlyout.getWidth() / (8.0f / (z2 ? 2 : 1))) * (z2 ? width - 1.0f : width * (-1.0f)) * (z ? -1 : 1);
        }
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        bubbleFlyoutView.setTranslationX(bubbleFlyoutView.mRestingTranslationX + width2);
    }

    public final void setImeVisible(boolean z) {
        float f;
        if (this.mIsImeVisible == z) {
            return;
        }
        this.mIsImeVisible = z;
        int i = 1;
        if ((this.mIsExpansionAnimating || this.mIsBubbleSwitchAnimating) && this.mIsExpanded) {
            ExpandedAnimationController expandedAnimationController = this.mExpandedAnimationController;
            BubbleStackView$$ExternalSyntheticLambda22 bubbleStackView$$ExternalSyntheticLambda22 = new BubbleStackView$$ExternalSyntheticLambda22(i);
            bubbleStackView$$ExternalSyntheticLambda22.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda22.f$1 = z;
            VarHandle.storeStoreFence();
            expandedAnimationController.mPreparingToCollapse = false;
            expandedAnimationController.mAnimatingCollapse = false;
            expandedAnimationController.mAnimatingExpand = true;
            expandedAnimationController.mAfterExpand = bubbleStackView$$ExternalSyntheticLambda22;
            expandedAnimationController.startOrUpdatePathAnimation(true);
            return;
        }
        if (!this.mIsExpanded && getBubbleCount() > 0) {
            StackAnimationController stackAnimationController = this.mStackAnimationController;
            float f2 = stackAnimationController.mPositioner.getAllowableStackPositionRegion(stackAnimationController.mBubbleCountSupplier.f$0.getBubbleCount()).bottom;
            if (z) {
                float f3 = stackAnimationController.mStackPosition.y;
                if (f3 > f2 && stackAnimationController.mPreImeY == -1.4E-45f) {
                    stackAnimationController.mPreImeY = f3;
                    f = f2;
                }
                f = -1.4E-45f;
            } else {
                f2 = stackAnimationController.mPreImeY;
                if (f2 != -1.4E-45f) {
                    stackAnimationController.mPreImeY = -1.4E-45f;
                    f = f2;
                }
                f = -1.4E-45f;
            }
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_Y;
            if (f != -1.4E-45f) {
                SpringForce springForce = stackAnimationController.getSpringForce(null);
                springForce.setStiffness(200.0f);
                stackAnimationController.springFirstBubbleWithStackFollowing(anonymousClass1, springForce, 0.0f, f, new Runnable[0]);
                stackAnimationController.notifyFloatingCoordinatorStackAnimatingTo(stackAnimationController.mStackPosition.x, f);
            }
            if (f == -1.4E-45f) {
                f = stackAnimationController.mStackPosition.y;
            }
            float f4 = f - this.mStackAnimationController.mStackPosition.y;
            if (this.mFlyout.getVisibility() == 0) {
                PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(this.mFlyout);
                companion.spring(anonymousClass1, this.mFlyout.getTranslationY() + f4, 0.0f, FLYOUT_IME_ANIMATION_SPRING_CONFIG);
                companion.start();
            }
        }
        if (this.mIsExpanded) {
            this.mExpandedViewAnimationController.animateForImeVisibilityChange(z);
            BubbleExpandedView expandedView = getExpandedView();
            if (expandedView != null) {
                expandedView.mImeVisible = z;
                if (!z && expandedView.mNeedsNewHeight) {
                    expandedView.updateHeight();
                }
            }
            if (!this.mPositioner.showBubblesVertically() || expandedView == null) {
                return;
            }
            float expandedViewY = this.mPositioner.getExpandedViewY(this.mExpandedBubble, this.mPositioner.getExpandedBubbleXY(getState().selectedIndex, getState()).y);
            expandedView.mImeVisible = z;
            if (!z && expandedView.mNeedsNewHeight) {
                expandedView.updateHeight();
            }
            if (!expandedView.mUsingMaxHeight) {
                this.mExpandedViewContainer.animate().translationY(expandedViewY);
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.mBubbleContainer.getChildCount(); i2++) {
                arrayList.add(ObjectAnimator.ofFloat(this.mBubbleContainer.getChildAt(i2), (Property<View, Float>) FrameLayout.TRANSLATION_Y, this.mPositioner.getExpandedBubbleXY(i2, getState()).y));
            }
            updatePointerPosition(true);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.start();
        }
    }

    public final void setSelectedBubble(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider == null) {
            this.mBubbleData.mShowingOverflow = false;
            return;
        }
        if (this.mExpandedBubble == bubbleViewProvider) {
            return;
        }
        if (bubbleViewProvider.getKey().equals("Overflow")) {
            this.mBubbleData.mShowingOverflow = true;
        } else {
            this.mBubbleData.mShowingOverflow = false;
        }
        if (this.mIsExpanded && this.mIsExpansionAnimating) {
            ((HandlerExecutor) this.mMainExecutor).removeCallbacks(this.mDelayedAnimation);
            this.mIsExpansionAnimating = false;
            this.mIsBubbleSwitchAnimating = false;
            PhysicsAnimator.Companion.getInstance(this.mAnimatingOutSurfaceView).cancel();
            PhysicsAnimator.Companion.getInstance(this.mExpandedViewContainerMatrix).cancel();
            this.mExpandedViewContainer.setAnimationMatrix(null);
        }
        showManageMenu(false);
        BubbleExpandedView expandedView = getExpandedView();
        if (!this.mIsExpanded || expandedView == null || this.mExpandedViewTemporarilyHidden) {
            showNewlySelectedBubble(bubbleViewProvider);
            return;
        }
        expandedView.setSurfaceZOrderedOnTop(true);
        try {
            BubbleStackView$$ExternalSyntheticLambda1 bubbleStackView$$ExternalSyntheticLambda1 = new BubbleStackView$$ExternalSyntheticLambda1();
            bubbleStackView$$ExternalSyntheticLambda1.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda1.f$1 = bubbleViewProvider;
            VarHandle.storeStoreFence();
            screenshotAnimatingOutBubbleIntoSurface(bubbleStackView$$ExternalSyntheticLambda1);
        } catch (Exception e) {
            showNewlySelectedBubble(bubbleViewProvider);
            e.printStackTrace();
        }
    }

    public final void setUpDismissView() {
        if (this.mDismissView != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2967535126400715584L, 0, null);
            }
            removeView(this.mDismissView);
        }
        DismissView dismissView = new DismissView(getContext());
        this.mDismissView = dismissView;
        dismissView.config = DismissViewUtils.defaultConfig;
        dismissView.setLayoutParams(new FrameLayout.LayoutParams(-1, dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height), 80));
        dismissView.updatePadding();
        int color = dismissView.getContext().getColor(android.R.color.system_neutral1_900);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb((int) 178.5f, Color.red(color), Color.green(color), Color.blue(color)), 0});
        gradientDrawable.setDither(true);
        gradientDrawable.setAlpha(0);
        dismissView.gradientDrawable = gradientDrawable;
        dismissView.setBackground(gradientDrawable);
        dismissView.circle.setId(R.id.dismiss_view);
        DismissCircleView dismissCircleView = dismissView.circle;
        dismissCircleView.mBackgroundResId = R.drawable.floating_dismiss_background;
        dismissCircleView.mIconSizeResId = R.dimen.floating_dismiss_icon_size;
        dismissCircleView.setBackground(dismissCircleView.getContext().getDrawable(R.drawable.floating_dismiss_background));
        dismissCircleView.mIconView.setImageDrawable(dismissCircleView.getContext().getDrawable(R.drawable.floating_dismiss_ic_close));
        int dimensionPixelSize = dismissCircleView.getResources().getDimensionPixelSize(dismissCircleView.mIconSizeResId);
        dismissCircleView.mIconView.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 17));
        int dimensionPixelSize2 = dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_background_size);
        dismissView.circle.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2, 81));
        dismissView.circle.setTranslationY(dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height));
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.bubble_elevation);
        addView(this.mDismissView);
        this.mDismissView.setElevation(dimensionPixelSize3);
        this.mMagneticTarget = new MagnetizedObject.MagneticTarget(this.mDismissView.circle, Settings.Secure.getInt(getContext().getContentResolver(), "bubble_dismiss_radius", this.mBubbleSize * 2));
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2417714293875984264L, 5, Long.valueOf(this.mDismissView.hashCode()), Long.valueOf(this.mMagneticTarget.hashCode()));
        }
        this.mBubbleContainer.bringToFront();
    }

    public final void setUpFlyout() {
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        if (bubbleFlyoutView != null) {
            removeView(bubbleFlyoutView);
        }
        BubbleFlyoutView bubbleFlyoutView2 = new BubbleFlyoutView(getContext(), this.mPositioner);
        this.mFlyout = bubbleFlyoutView2;
        bubbleFlyoutView2.setVisibility(8);
        this.mFlyout.setOnClickListener(this.mFlyoutClickListener);
        this.mFlyout.setOnTouchListener(this.mFlyoutTouchListener);
        addView(this.mFlyout, new FrameLayout.LayoutParams(-2, -2));
    }

    public final void setUpManageMenu() {
        ViewGroup viewGroup = this.mManageMenu;
        if (viewGroup != null) {
            removeView(viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.bubble_manage_menu, (ViewGroup) this, false);
        this.mManageMenu = viewGroup2;
        viewGroup2.setVisibility(4);
        this.mManageMenu.getBackground().setColorFilter(((FrameLayout) this).mContext.getColor(android.R.color.materialColorSurfaceVariant), PorterDuff.Mode.SRC_IN);
        PhysicsAnimator.Companion.getInstance(this.mManageMenu).defaultSpring = this.mManageSpringConfig;
        this.mManageMenu.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.BubbleStackView.15
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), BubbleStackView.this.mCornerRadius);
            }
        });
        this.mManageMenu.setClipToOutline(true);
        View viewFindViewById = this.mManageMenu.findViewById(R.id.bubble_manage_menu_dismiss_container);
        BubbleStackView$$ExternalSyntheticLambda8 bubbleStackView$$ExternalSyntheticLambda8 = new BubbleStackView$$ExternalSyntheticLambda8(1);
        bubbleStackView$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda8);
        View viewFindViewById2 = this.mManageMenu.findViewById(R.id.bubble_manage_menu_dont_bubble_container);
        BubbleStackView$$ExternalSyntheticLambda8 bubbleStackView$$ExternalSyntheticLambda82 = new BubbleStackView$$ExternalSyntheticLambda8(2);
        bubbleStackView$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById2.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda82);
        this.mManageDontBubbleView = (ViewGroup) this.mManageMenu.findViewById(R.id.bubble_manage_menu_dont_bubble_container);
        ViewGroup viewGroup3 = (ViewGroup) this.mManageMenu.findViewById(R.id.bubble_manage_menu_settings_container);
        this.mManageSettingsView = viewGroup3;
        BubbleStackView$$ExternalSyntheticLambda8 bubbleStackView$$ExternalSyntheticLambda83 = new BubbleStackView$$ExternalSyntheticLambda8(3);
        bubbleStackView$$ExternalSyntheticLambda83.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup3.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda83);
        this.mManageSettingsIcon = (ImageView) this.mManageMenu.findViewById(R.id.bubble_manage_menu_settings_icon);
        this.mManageSettingsText = (TextView) this.mManageMenu.findViewById(R.id.bubble_manage_menu_settings_name);
        this.mManageMenu.findViewById(R.id.bubble_manage_menu_fullscreen_container).setVisibility(8);
        this.mManageMenu.setLayoutDirection(3);
        addView(this.mManageMenu);
        TextView textView = (TextView) findViewById(R.id.manage_dismiss);
        TypefaceUtils$FontFamily typefaceUtils$FontFamily = TypefaceUtils$FontFamily.GSF_LABEL_LARGE;
        TypefaceUtils$Companion.setTypeface$default(textView, typefaceUtils$FontFamily);
        TypefaceUtils$Companion.setTypeface$default((TextView) findViewById(R.id.manage_dont_bubble), typefaceUtils$FontFamily);
        TypefaceUtils$Companion.setTypeface$default(this.mManageSettingsText, typefaceUtils$FontFamily);
        TypefaceUtils$Companion.setTypeface$default((TextView) findViewById(R.id.bubble_manage_menu_fullscreen_title), typefaceUtils$FontFamily);
    }

    public final void setupLocalMenu(AccessibilityNodeInfo accessibilityNodeInfo) {
        Resources resources = ((FrameLayout) this).mContext.getResources();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_top_left, resources.getString(R.string.bubble_accessibility_action_move_top_left)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_top_right, resources.getString(R.string.bubble_accessibility_action_move_top_right)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bottom_left, resources.getString(R.string.bubble_accessibility_action_move_bottom_left)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bottom_right, resources.getString(R.string.bubble_accessibility_action_move_bottom_right)));
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_DISMISS);
        if (this.mIsExpanded) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
        } else {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
        }
    }

    public final boolean shouldShowStackEdu() {
        BubbleViewProvider bubbleViewProvider = this.mBubbleData.mSelectedBubble;
        if (!(bubbleViewProvider instanceof Bubble) || !((Bubble) bubbleViewProvider).isChat()) {
            return false;
        }
        Context context = ((FrameLayout) this).mContext;
        boolean z = !context.getSharedPreferences(context.getPackageName(), 0).getBoolean("HasSeenBubblesOnboarding", false) || BubbleDebugConfig.forceShowUserEducation(((FrameLayout) this).mContext);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -2015221824233916174L, 3, Boolean.valueOf(z));
        }
        if (!z || !BubbleDebugConfig.neverShowUserEducation(((FrameLayout) this).mContext)) {
            return z;
        }
        Log.w("Bubbles", "Want to show stack edu, but it is forced hidden");
        return false;
    }

    public void showManageMenu(boolean z) {
        float f;
        int i = 1;
        int i2 = 0;
        if ((this.mManageMenu.getVisibility() == 0) == z) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 8308446801302991999L, 3, Boolean.valueOf(z), String.valueOf(bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null"));
        }
        this.mShowingManage = z;
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            this.mManageMenu.setVisibility(4);
            this.mManageMenuScrim.setVisibility(4);
            BubblesManager.AnonymousClass5 anonymousClass5 = this.mSysuiProxyProvider.mSysuiProxy;
            Executor executor = anonymousClass5.val$sysuiMainExecutor;
            SysUiState sysUiState = anonymousClass5.val$sysUiState;
            BubblesManager$5$$ExternalSyntheticLambda6 bubblesManager$5$$ExternalSyntheticLambda6 = new BubblesManager$5$$ExternalSyntheticLambda6(i);
            bubblesManager$5$$ExternalSyntheticLambda6.f$0 = anonymousClass5;
            bubblesManager$5$$ExternalSyntheticLambda6.f$1 = sysUiState;
            bubblesManager$5$$ExternalSyntheticLambda6.f$2 = false;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda6);
            return;
        }
        if (z) {
            this.mManageMenuScrim.setVisibility(0);
            this.mManageMenuScrim.setTranslationZ(this.mManageMenu.getElevation() - 1.0f);
        }
        BubbleStackView$$ExternalSyntheticLambda22 bubbleStackView$$ExternalSyntheticLambda22 = new BubbleStackView$$ExternalSyntheticLambda22(i2);
        bubbleStackView$$ExternalSyntheticLambda22.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda22.f$1 = z;
        VarHandle.storeStoreFence();
        BubblesManager.AnonymousClass5 anonymousClass52 = this.mSysuiProxyProvider.mSysuiProxy;
        Executor executor2 = anonymousClass52.val$sysuiMainExecutor;
        SysUiState sysUiState2 = anonymousClass52.val$sysUiState;
        BubblesManager$5$$ExternalSyntheticLambda6 bubblesManager$5$$ExternalSyntheticLambda62 = new BubblesManager$5$$ExternalSyntheticLambda6(i);
        bubblesManager$5$$ExternalSyntheticLambda62.f$0 = anonymousClass52;
        bubblesManager$5$$ExternalSyntheticLambda62.f$1 = sysUiState2;
        bubblesManager$5$$ExternalSyntheticLambda62.f$2 = z;
        VarHandle.storeStoreFence();
        executor2.execute(bubblesManager$5$$ExternalSyntheticLambda62);
        this.mManageMenuScrim.animate().setInterpolator(z ? Interpolators.ALPHA_IN : Interpolators.ALPHA_OUT).alpha(z ? 0.32f : 0.0f).withEndAction(bubbleStackView$$ExternalSyntheticLambda22).start();
        int i3 = 6;
        if (z) {
            Bubble bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(this.mExpandedBubble.getKey());
            if (bubbleInStackWithKey == null || !bubbleInStackWithKey.isChat()) {
                this.mManageDontBubbleView.setVisibility(8);
                this.mManageSettingsView.setVisibility(8);
            } else {
                this.mManageDontBubbleView.setVisibility(0);
                BitmapInfo bitmapInfo = bubbleInStackWithKey.mRawBadgeBitmap;
                this.mManageSettingsIcon.setImageDrawable(bitmapInfo == null ? null : BitmapInfo.newIcon$default(bitmapInfo, getContext(), 0, 6));
                this.mManageSettingsText.setText(getResources().getString(R.string.bubbles_app_settings, bubbleInStackWithKey.mAppName));
                this.mManageSettingsView.setVisibility(0);
            }
        }
        TaskView taskView = expandedView.mTaskView;
        if (taskView != null) {
            taskView.setObscuredTouchRect(this.mShowingManage ? new Rect(0, 0, getWidth(), getHeight()) : null);
        }
        boolean z2 = getResources().getConfiguration().getLayoutDirection() == 0;
        expandedView.mManageButton.getBoundsOnScreen(this.mTempRect);
        float marginStart = ((LinearLayout.LayoutParams) expandedView.mManageButton.getLayoutParams()).getMarginStart();
        if (z2) {
            f = this.mTempRect.left;
        } else {
            f = this.mTempRect.right + marginStart;
            marginStart = this.mManageMenu.getWidth();
        }
        float f2 = f - marginStart;
        float height = 0.0f;
        for (int i4 = 0; i4 < this.mManageMenu.getChildCount(); i4++) {
            if (this.mManageMenu.getChildAt(i4).getVisibility() == 0) {
                height += r11.getHeight();
            }
        }
        float f3 = this.mTempRect.bottom - height;
        float width = (this.mManageMenu.getWidth() * (z2 ? 1 : -1)) / 4.0f;
        DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_Y;
        DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_X;
        DynamicAnimation.AnonymousClass1 anonymousClass13 = DynamicAnimation.SCALE_Y;
        DynamicAnimation.AnonymousClass1 anonymousClass14 = DynamicAnimation.SCALE_X;
        DynamicAnimation.AnonymousClass1 anonymousClass15 = DynamicAnimation.ALPHA;
        if (!z) {
            PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(this.mManageMenu);
            companion.spring(anonymousClass15, 0.0f);
            companion.spring(anonymousClass14, 0.5f);
            companion.spring(anonymousClass13, 0.5f);
            companion.spring(anonymousClass12, f2 - width);
            companion.spring(anonymousClass1, (height / 4.0f) + f3);
            BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(7);
            bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            companion.withEndActions(bubbleStackView$$ExternalSyntheticLambda0);
            companion.start();
            return;
        }
        this.mManageMenu.setScaleX(0.5f);
        this.mManageMenu.setScaleY(0.5f);
        this.mManageMenu.setTranslationX(f2 - width);
        this.mManageMenu.setTranslationY((height / 4.0f) + f3);
        this.mManageMenu.setAlpha(0.0f);
        PhysicsAnimator companion2 = PhysicsAnimator.Companion.getInstance(this.mManageMenu);
        companion2.spring(anonymousClass15, 1.0f);
        companion2.spring(anonymousClass14, 1.0f);
        companion2.spring(anonymousClass13, 1.0f);
        companion2.spring(anonymousClass12, f2);
        companion2.spring(anonymousClass1, f3);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(i3);
        bubbleStackView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        companion2.withEndActions(bubbleStackView$$ExternalSyntheticLambda02);
        companion2.start();
        this.mManageMenu.setVisibility(0);
    }

    public final void showNewlySelectedBubble(BubbleViewProvider bubbleViewProvider) {
        BubbleViewProvider bubbleViewProvider2 = this.mExpandedBubble;
        this.mExpandedBubble = bubbleViewProvider;
        ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = this.mExpandedViewAnimationController;
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedViewAnimationControllerImpl.mExpandedView != null) {
            AnimatorSet animatorSet = expandedViewAnimationControllerImpl.mCollapseAnimation;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            SpringAnimation springAnimation = expandedViewAnimationControllerImpl.mBackToExpandedAnimation;
            if (springAnimation != null) {
                springAnimation.cancel();
            }
            expandedViewAnimationControllerImpl.reset();
        }
        expandedViewAnimationControllerImpl.mExpandedView = expandedView;
        String key = bubbleViewProvider2 != null ? bubbleViewProvider2.getKey() : "null";
        BubbleViewProvider bubbleViewProvider3 = this.mExpandedBubble;
        String key2 = bubbleViewProvider3 != null ? bubbleViewProvider3.getKey() : "null";
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 6917798123885378812L, 48, String.valueOf(key2), String.valueOf(key), Boolean.valueOf(this.mIsExpanded));
        }
        if (this.mIsExpanded) {
            BubbleStackView$$ExternalSyntheticLambda32 bubbleStackView$$ExternalSyntheticLambda32 = new BubbleStackView$$ExternalSyntheticLambda32(0);
            bubbleStackView$$ExternalSyntheticLambda32.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda32.f$1 = bubbleViewProvider2;
            bubbleStackView$$ExternalSyntheticLambda32.f$2 = bubbleViewProvider;
            VarHandle.storeStoreFence();
            if (this.mPositioner.mImeVisible) {
                this.mManager.$controller.hideCurrentInputMethod(bubbleStackView$$ExternalSyntheticLambda32);
            } else {
                bubbleStackView$$ExternalSyntheticLambda32.run();
            }
        }
    }

    public final void showScrim(boolean z, final BubbleStackView$$ExternalSyntheticLambda31 bubbleStackView$$ExternalSyntheticLambda31) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.BubbleStackView.18
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                BubbleStackView.this.mScrimAnimation = null;
                Runnable runnable = bubbleStackView$$ExternalSyntheticLambda31;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        ViewPropertyAnimator viewPropertyAnimator = this.mScrimAnimation;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.mScrim.animate();
            this.mScrimAnimation = viewPropertyAnimatorAnimate;
            viewPropertyAnimatorAnimate.setInterpolator(Interpolators.ALPHA_IN).alpha(0.32f).setListener(animatorListenerAdapter).start();
        } else {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = this.mScrim.animate();
            this.mScrimAnimation = viewPropertyAnimatorAnimate2;
            viewPropertyAnimatorAnimate2.alpha(0.0f).setInterpolator(Interpolators.ALPHA_OUT).setListener(animatorListenerAdapter).start();
        }
    }

    public final boolean showStackEdu() {
        this.mBubbleContainer.bringToFront();
        PointF startPosition = this.mPositioner.getStartPosition(this.mStackAnimationController.isStackOnLeftSide() ? BubblePositioner.StackPinnedEdge.LEFT : BubblePositioner.StackPinnedEdge.RIGHT);
        this.mStackAnimationController.springStack(startPosition.x, startPosition.y, 700.0f);
        StackEducationView stackEducationView = this.mStackEduView;
        stackEducationView.isHiding = false;
        if (stackEducationView.getVisibility() == 0) {
            return false;
        }
        stackEducationView.manager.updateWindowFlagsForBackpress(true);
        ViewGroup.LayoutParams layoutParams = stackEducationView.getLayoutParams();
        DeviceConfig deviceConfig = stackEducationView.positioner.mDeviceConfig;
        layoutParams.width = (deviceConfig.isLargeScreen || deviceConfig.isLandscape) ? stackEducationView.getContext().getResources().getDimensionPixelSize(R.dimen.bubbles_user_education_width) : -1;
        boolean zIsStackOnLeft = stackEducationView.positioner.isStackOnLeft(startPosition);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) stackEducationView.view$delegate.getValue()).getLayoutParams();
        int dimensionPixelSize = stackEducationView.getResources().getDimensionPixelSize(R.dimen.bubble_user_education_margin_horizontal);
        marginLayoutParams.leftMargin = zIsStackOnLeft ? 0 : dimensionPixelSize;
        if (!zIsStackOnLeft) {
            dimensionPixelSize = 0;
        }
        marginLayoutParams.rightMargin = dimensionPixelSize;
        int dimensionPixelSize2 = stackEducationView.getContext().getResources().getDimensionPixelSize(R.dimen.bubble_user_education_stack_padding);
        stackEducationView.setAlpha(0.0f);
        stackEducationView.setVisibility(0);
        ((View) stackEducationView.view$delegate.getValue()).setBackgroundResource(zIsStackOnLeft ? R.drawable.bubble_stack_user_education_bg : R.drawable.bubble_stack_user_education_bg_rtl);
        StackEducationView$show$2 stackEducationView$show$2 = new StackEducationView$show$2();
        stackEducationView$show$2.this$0 = stackEducationView;
        stackEducationView$show$2.$isStackOnLeft = zIsStackOnLeft;
        stackEducationView$show$2.$stackPadding = dimensionPixelSize2;
        stackEducationView$show$2.$stackPosition = startPosition;
        VarHandle.storeStoreFence();
        stackEducationView.post(stackEducationView$show$2);
        stackEducationView.getContext().getSharedPreferences(stackEducationView.getContext().getPackageName(), 0).edit().putBoolean("HasSeenBubblesOnboarding", true).apply();
        return true;
    }

    public final void startMonitoringSwipeUpGesture() {
        stopMonitoringSwipeUpGestureInternal();
        if (((FrameLayout) this).mContext.getResources().getInteger(android.R.integer.config_notificationsBatteryMediumARGB) == 2) {
            Context context = ((FrameLayout) this).mContext;
            BubblePositioner bubblePositioner = this.mPositioner;
            BubblesNavBarGestureTracker bubblesNavBarGestureTracker = new BubblesNavBarGestureTracker();
            InputManager inputManager = (InputManager) context.getSystemService(InputManager.class);
            bubblesNavBarGestureTracker.mInputManager = inputManager;
            VarHandle.storeStoreFence();
            this.mBubblesNavBarGestureTracker = bubblesNavBarGestureTracker;
            AnonymousClass4 anonymousClass4 = this.mSwipeUpListener;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 6702023880190540565L, 0, null);
            }
            BubblesNavBarInputEventReceiver bubblesNavBarInputEventReceiver = bubblesNavBarGestureTracker.mInputEventReceiver;
            if (bubblesNavBarInputEventReceiver != null) {
                bubblesNavBarGestureTracker.mInputEventReceiver = null;
                bubblesNavBarInputEventReceiver.dispose();
            }
            InputMonitor inputMonitor = bubblesNavBarGestureTracker.mInputMonitor;
            if (inputMonitor != null) {
                bubblesNavBarGestureTracker.mInputMonitor = null;
                inputMonitor.dispose();
            }
            InputMonitor inputMonitorMonitorGestureInput = inputManager.monitorGestureInput("bubbles-gesture", context.getDisplayId());
            bubblesNavBarGestureTracker.mInputMonitor = inputMonitorMonitorGestureInput;
            InputChannel inputChannel = inputMonitorMonitorGestureInput.getInputChannel();
            BubblesNavBarGestureTracker$$ExternalSyntheticLambda0 bubblesNavBarGestureTracker$$ExternalSyntheticLambda0 = new BubblesNavBarGestureTracker$$ExternalSyntheticLambda0();
            bubblesNavBarGestureTracker$$ExternalSyntheticLambda0.f$0 = bubblesNavBarGestureTracker;
            VarHandle.storeStoreFence();
            BubblesNavBarMotionEventHandler bubblesNavBarMotionEventHandler = new BubblesNavBarMotionEventHandler();
            bubblesNavBarMotionEventHandler.mTouchDown = new PointF();
            bubblesNavBarMotionEventHandler.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            bubblesNavBarMotionEventHandler.mPositioner = bubblePositioner;
            bubblesNavBarMotionEventHandler.mOnInterceptTouch = bubblesNavBarGestureTracker$$ExternalSyntheticLambda0;
            bubblesNavBarMotionEventHandler.mMotionEventListener = anonymousClass4;
            VarHandle.storeStoreFence();
            BubblesNavBarInputEventReceiver bubblesNavBarInputEventReceiver2 = new BubblesNavBarInputEventReceiver(inputChannel, Looper.myLooper(), Choreographer.getInstance());
            bubblesNavBarInputEventReceiver2.mMotionEventHandler = bubblesNavBarMotionEventHandler;
            VarHandle.storeStoreFence();
            bubblesNavBarGestureTracker.mInputEventReceiver = bubblesNavBarInputEventReceiver2;
            setOnTouchListener(this.mContainerSwipeListener);
        }
    }

    public void stopMonitoringSwipeUpGesture() {
        stopMonitoringSwipeUpGestureInternal();
    }

    public final void stopMonitoringSwipeUpGestureInternal() {
        BubblesNavBarGestureTracker bubblesNavBarGestureTracker = this.mBubblesNavBarGestureTracker;
        if (bubblesNavBarGestureTracker != null) {
            this.mBubblesNavBarGestureTracker = null;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -3631850868647903454L, 0, null);
            }
            BubblesNavBarInputEventReceiver bubblesNavBarInputEventReceiver = bubblesNavBarGestureTracker.mInputEventReceiver;
            if (bubblesNavBarInputEventReceiver != null) {
                bubblesNavBarGestureTracker.mInputEventReceiver = null;
                bubblesNavBarInputEventReceiver.dispose();
            }
            InputMonitor inputMonitor = bubblesNavBarGestureTracker.mInputMonitor;
            if (inputMonitor != null) {
                bubblesNavBarGestureTracker.mInputMonitor = null;
                inputMonitor.dispose();
            }
            setOnTouchListener(null);
        }
    }

    public final void updateBadges(boolean z) {
        int bubbleCount = getBubbleCount();
        for (int i = 0; i < bubbleCount; i++) {
            BadgedImageView badgedImageView = (BadgedImageView) this.mBubbleContainer.getChildAt(i);
            if (this.mIsExpanded) {
                badgedImageView.showDotAndBadge(this.mPositioner.showBubblesVertically() && !this.mStackOnLeftOrWillBe);
            } else if (z) {
                if (i == 0) {
                    badgedImageView.showDotAndBadge(!this.mStackOnLeftOrWillBe);
                } else {
                    badgedImageView.hideDotAndBadge(!this.mStackOnLeftOrWillBe);
                }
            }
        }
    }

    public final void updateBubbleOrderInternal(List list, boolean z) {
        boolean z2;
        int i = 0;
        BubbleStackView$$ExternalSyntheticLambda3 bubbleStackView$$ExternalSyntheticLambda3 = new BubbleStackView$$ExternalSyntheticLambda3(i);
        bubbleStackView$$ExternalSyntheticLambda3.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda3.f$1 = list;
        VarHandle.storeStoreFence();
        if (this.mIsExpanded || this.mIsExpansionAnimating) {
            bubbleStackView$$ExternalSyntheticLambda3.run();
            updateBadges(false);
            updateBubbleShadows(true);
        } else {
            List list2 = (List) list.stream().map(new BubbleStackView$$ExternalSyntheticLambda4()).collect(Collectors.toList());
            StackAnimationController stackAnimationController = this.mStackAnimationController;
            stackAnimationController.getClass();
            StackAnimationController$$ExternalSyntheticLambda2 stackAnimationController$$ExternalSyntheticLambda2 = new StackAnimationController$$ExternalSyntheticLambda2(i);
            stackAnimationController$$ExternalSyntheticLambda2.f$0 = stackAnimationController;
            stackAnimationController$$ExternalSyntheticLambda2.f$1 = list2;
            VarHandle.storeStoreFence();
            boolean z3 = false;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                View view = (View) list2.get(i2);
                if (view != null) {
                    if (i2 == stackAnimationController.mLayout.indexOfChild(view)) {
                        stackAnimationController.moveToFinalIndex(view, i2, bubbleStackView$$ExternalSyntheticLambda3);
                        z2 = false;
                    } else {
                        if (i2 == 0) {
                            ViewPropertyAnimator duration = view.animate().translationY(stackAnimationController.mStackPosition.y - stackAnimationController.mSwapAnimationOffset).setDuration(300L);
                            StackAnimationController$$ExternalSyntheticLambda5 stackAnimationController$$ExternalSyntheticLambda5 = new StackAnimationController$$ExternalSyntheticLambda5();
                            stackAnimationController$$ExternalSyntheticLambda5.f$0 = stackAnimationController;
                            stackAnimationController$$ExternalSyntheticLambda5.f$1 = stackAnimationController$$ExternalSyntheticLambda2;
                            stackAnimationController$$ExternalSyntheticLambda5.f$2 = view;
                            stackAnimationController$$ExternalSyntheticLambda5.f$3 = bubbleStackView$$ExternalSyntheticLambda3;
                            VarHandle.storeStoreFence();
                            view.setTag(R.id.reorder_animator_tag, duration.withEndAction(stackAnimationController$$ExternalSyntheticLambda5));
                        } else {
                            stackAnimationController.moveToFinalIndex(view, i2, bubbleStackView$$ExternalSyntheticLambda3);
                        }
                        z2 = true;
                    }
                    z3 |= z2;
                } else {
                    Log.w("Bubbs.StackCtrl", "bubbleViews[" + i2 + "] is null");
                }
            }
            if (!z3) {
                stackAnimationController$$ExternalSyntheticLambda2.run();
            }
        }
        if (z) {
            updatePointerPosition(false);
        }
    }

    public final void updateBubbleShadows(boolean z) {
        float f;
        int i;
        int childCount = this.mBubbleContainer.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            BadgedImageView badgedImageView = (BadgedImageView) this.mBubbleContainer.getChildAt(i2);
            BubbleViewProvider bubbleViewProvider = badgedImageView.mBubble;
            boolean zEquals = "Overflow".equals(bubbleViewProvider != null ? bubbleViewProvider.getKey() : null);
            MagnetizedObject magnetizedObject = this.mMagnetizedObject;
            if (magnetizedObject == null || !magnetizedObject.underlyingObject.equals(badgedImageView)) {
                BubblePositioner bubblePositioner = this.mPositioner;
                bubblePositioner.getClass();
                if (zEquals) {
                    f = 0.0f;
                    badgedImageView.setZ(f);
                } else {
                    if (z) {
                        i = bubblePositioner.mMaxBubbles;
                    } else {
                        if (i2 < 2) {
                            i = bubblePositioner.mMaxBubbles * bubblePositioner.mBubbleElevation;
                        }
                        f = 0.0f;
                        badgedImageView.setZ(f);
                    }
                    f = i - i2;
                    badgedImageView.setZ(f);
                }
            } else {
                badgedImageView.setZ((this.mPositioner.mMaxBubbles * this.mBubbleElevation) + 1);
            }
        }
    }

    public final void updateExpandedBubble() {
        this.mExpandedViewContainer.removeAllViews();
        BubbleExpandedView expandedView = getExpandedView();
        if (!this.mIsExpanded || expandedView == null) {
            return;
        }
        expandedView.setContentVisibility(false);
        expandedView.setAnimating(!this.mIsExpansionAnimating);
        this.mExpandedViewContainerMatrix.setScaleX(0.0f);
        this.mExpandedViewContainerMatrix.setScaleY(0.0f);
        this.mExpandedViewContainerMatrix.setTranslate(0.0f, 0.0f);
        this.mExpandedViewContainer.setVisibility(4);
        this.mExpandedViewContainer.setAlpha(0.0f);
        this.mExpandedViewContainer.addView(expandedView);
        if (this.mIsExpansionAnimating) {
            return;
        }
        this.mIsBubbleSwitchAnimating = true;
        AnonymousClass1 anonymousClass1 = this.mSurfaceSynchronizer;
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(8);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        anonymousClass1.getClass();
        AnonymousClass1.syncSurfaceAndRun(bubbleStackView$$ExternalSyntheticLambda0);
    }

    public final void updateExpandedView() {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        int i = 1;
        int[] expandedViewContainerPadding = this.mPositioner.getExpandedViewContainerPadding(this.mStackAnimationController.isStackOnLeftSide(), bubbleViewProvider != null && "Overflow".equals(bubbleViewProvider.getKey()));
        int i2 = 2;
        this.mExpandedViewContainer.setPadding(expandedViewContainerPadding[0], expandedViewContainerPadding[1], expandedViewContainerPadding[2], expandedViewContainerPadding[3]);
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(getBubbleIndex(this.mExpandedBubble), getState());
            FrameLayout frameLayout = this.mExpandedViewContainer;
            BubblePositioner bubblePositioner = this.mPositioner;
            frameLayout.setTranslationY(bubblePositioner.getExpandedViewY(this.mExpandedBubble, bubblePositioner.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x));
            this.mExpandedViewContainer.setTranslationX(0.0f);
            if (expandedView.mTaskView != null) {
                int taskViewContentWidth = expandedView.mPositioner.getTaskViewContentWidth(expandedView.mPositioner.isStackOnLeft(expandedView.mStackView.mStackAnimationController.mStackPosition));
                if (expandedView.mTaskView.getWidth() != taskViewContentWidth) {
                    expandedView.mTaskView.setLayoutParams(new FrameLayout.LayoutParams(taskViewContentWidth, -1));
                }
            }
            expandedView.mExpandedViewContainerLocation = this.mExpandedViewContainer.getLocationOnScreen();
            expandedView.updateHeight();
            TaskView taskView = expandedView.mTaskView;
            if (taskView != null && taskView.getVisibility() == 0 && expandedView.mTaskView.isAttachedToWindow()) {
                BubbleExpandedView$$ExternalSyntheticLambda1 bubbleExpandedView$$ExternalSyntheticLambda1 = new BubbleExpandedView$$ExternalSyntheticLambda1(i);
                bubbleExpandedView$$ExternalSyntheticLambda1.f$0 = expandedView;
                VarHandle.storeStoreFence();
                expandedView.post(bubbleExpandedView$$ExternalSyntheticLambda1);
            }
            if (expandedView.mIsOverflow) {
                BubbleExpandedView$$ExternalSyntheticLambda1 bubbleExpandedView$$ExternalSyntheticLambda12 = new BubbleExpandedView$$ExternalSyntheticLambda1(i2);
                bubbleExpandedView$$ExternalSyntheticLambda12.f$0 = expandedView;
                VarHandle.storeStoreFence();
                expandedView.post(bubbleExpandedView$$ExternalSyntheticLambda12);
            }
            updatePointerPosition(false);
        }
        this.mStackOnLeftOrWillBe = this.mStackAnimationController.isStackOnLeftSide();
    }

    public final void updateOverflow() {
        BadgedImageView iconView;
        BubbleOverflow bubbleOverflow = this.mBubbleOverflow;
        bubbleOverflow.updateResources();
        BubbleExpandedView bubbleExpandedView = bubbleOverflow.expandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.applyThemeAttrs();
        }
        BubbleBarExpandedView bubbleBarExpandedView = bubbleOverflow.bubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.applyThemeAttrs();
        }
        BadgedImageView iconView2 = bubbleOverflow.getIconView$1();
        if (iconView2 != null) {
            iconView2.mBubbleIcon.setImageResource(R.drawable.bubble_ic_overflow_button);
        }
        bubbleOverflow.updateBtnTheme();
        if (this.mShowingOverflow && (iconView = this.mBubbleOverflow.getIconView$1()) != null) {
            ViewGroup viewGroup = (ViewGroup) iconView.getParent();
            if (viewGroup != null && viewGroup != this.mBubbleContainer) {
                Log.w("Bubbles", "Found an unexpected parent for the overflow icon before reordering. Removing it directly. Parent = " + viewGroup);
                if (viewGroup instanceof PhysicsAnimationLayout) {
                    ((PhysicsAnimationLayout) viewGroup).removeViewNoAnimation(iconView);
                } else {
                    viewGroup.removeView(iconView);
                }
            }
            this.mBubbleContainer.reorderView(iconView, r1.getChildCount() - 1);
        }
        updateOverflowVisibility();
    }

    public final void updateOverflowDotVisibility(boolean z) {
        if (this.mShowingOverflow) {
            BubbleOverflow bubbleOverflow = this.mBubbleOverflow;
            if (bubbleOverflow.showDot) {
                BadgedImageView iconView = bubbleOverflow.getIconView$1();
                float f = z ? 1.0f : 0.0f;
                BubbleStackView$$ExternalSyntheticLambda22 bubbleStackView$$ExternalSyntheticLambda22 = new BubbleStackView$$ExternalSyntheticLambda22(2);
                bubbleStackView$$ExternalSyntheticLambda22.f$0 = this;
                bubbleStackView$$ExternalSyntheticLambda22.f$1 = z;
                VarHandle.storeStoreFence();
                iconView.animateDotScale(f, bubbleStackView$$ExternalSyntheticLambda22);
            }
        }
    }

    public final void updateOverflowVisibility() {
        int i = (this.mShowingOverflow && (this.mIsExpanded || this.mBubbleData.isShowingOverflow())) ? 0 : 8;
        BadgedImageView badgedImageView = this.mBubbleOverflow.overflowBtn;
        if (badgedImageView != null) {
            badgedImageView.setVisibility(i);
        }
    }

    public final void updatePointerPosition(boolean z) {
        int bubbleIndex;
        BubbleExpandedView expandedView = getExpandedView();
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider == null || expandedView == null || (bubbleIndex = getBubbleIndex(bubbleViewProvider)) == -1) {
            return;
        }
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(bubbleIndex, getState());
        expandedView.setPointerPosition(this.mPositioner.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x, this.mStackOnLeftOrWillBe, z);
    }

    public final void updateTemporarilyInvisibleAnimation(boolean z) {
        removeCallbacks(this.mAnimateTemporarilyInvisibleImmediate);
        if (this.mIsDraggingStack) {
            return;
        }
        postDelayed(this.mAnimateTemporarilyInvisibleImmediate, (!(this.mTemporarilyInvisible && this.mFlyout.getVisibility() != 0) || z) ? 0L : 1000L);
    }

    public final void updateUserEdu() {
        if (isStackEduVisible()) {
            StackEducationView stackEducationView = this.mStackEduView;
            if (!stackEducationView.isHiding) {
                removeView(stackEducationView);
                BubbleStackViewManager$Companion$fromBubbleController$1 bubbleStackViewManager$Companion$fromBubbleController$1 = this.mManager;
                Objects.requireNonNull(bubbleStackViewManager$Companion$fromBubbleController$1);
                BubbleStackView$$ExternalSyntheticLambda29 bubbleStackView$$ExternalSyntheticLambda29 = new BubbleStackView$$ExternalSyntheticLambda29();
                bubbleStackView$$ExternalSyntheticLambda29.f$0 = bubbleStackViewManager$Companion$fromBubbleController$1;
                VarHandle.storeStoreFence();
                this.mStackEducationViewManager = bubbleStackView$$ExternalSyntheticLambda29;
                StackEducationView stackEducationView2 = new StackEducationView(((FrameLayout) this).mContext, this.mPositioner, this.mStackEducationViewManager);
                this.mStackEduView = stackEducationView2;
                addView(stackEducationView2);
                showStackEdu();
            }
        }
        if (isManageEduVisible()) {
            removeView(this.mManageEduView);
            ManageEducationView manageEducationView = new ManageEducationView(((FrameLayout) this).mContext, this.mPositioner);
            this.mManageEduView = manageEducationView;
            addView(manageEducationView);
            BubbleExpandedView expandedView = getExpandedView();
            if (expandedView == null) {
                return;
            }
            this.mManageEduView.show(expandedView, this.mStackAnimationController.isStackOnLeftSide());
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements View.OnTouchListener {
        public final /* synthetic */ int $r8$classId;
        public boolean movedEnough;
        public boolean performedLongClick;
        public final /* synthetic */ BubbleStackView this$0;
        public PointF touchDown;
        public final PointF viewPositionOnTouchDown = new PointF();
        public final VelocityTracker velocityTracker = VelocityTracker.obtain();
        public int touchSlop = -1;

        public AnonymousClass7(BubbleStackView bubbleStackView, int i) {
            this.$r8$classId = i;
            this.this$0 = bubbleStackView;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:116:0x026f  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01b2  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01c2  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01cf  */
        /* JADX WARN: Type inference failed for: r18v0, types: [com.android.wm.shell.bubbles.animation.StackAnimationController$2, com.android.wm.shell.shared.magnetictarget.MagnetizedObject] */
        /* JADX WARN: Type inference failed for: r8v5, types: [com.android.wm.shell.bubbles.animation.ExpandedAnimationController$1, com.android.wm.shell.shared.magnetictarget.MagnetizedObject] */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onTouch(final android.view.View r25, android.view.MotionEvent r26) {
            /*
                Method dump skipped, instruction units count: 1758
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleStackView.AnonymousClass7.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }

        public final void onCancel$com$android$wm$shell$shared$bubbles$RelativeTouchListener(View view) {
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleStackView$12, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass12 implements SurfaceHolder.Callback {
        public /* synthetic */ BubbleStackView this$0;

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            this.this$0.mAnimatingOutSurfaceReady = true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            this.this$0.mAnimatingOutSurfaceReady = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }
    }
}
