package com.android.wm.shell.common.split;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.provider.DeviceConfig;
import android.util.AttributeSet;
import android.util.Property;
import android.view.GestureDetector;
import android.view.InsetsController;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.DensityKt;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.impl.GuaranteeState;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.DirectionalBuilderImpl;
import com.android.mechanics.spec.builder.MaterialSprings;
import com.android.mechanics.view.DistanceGestureContext;
import com.android.mechanics.view.ImperativeComputations;
import com.android.mechanics.view.ImperativeComputations$animationFrameDriver$1$1;
import com.android.mechanics.view.ViewMaterialSprings$Default;
import com.android.mechanics.view.ViewMotionBuilderContext;
import com.android.mechanics.view.ViewMotionValue;
import com.android.wm.shell.R;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class DividerView extends FrameLayout implements View.OnTouchListener {
    public static final AnonymousClass1 DIVIDER_HEIGHT_PROPERTY = new AnonymousClass1(Integer.class, "height");
    public final AnonymousClass2 mAnimatorListener;
    public final Rect mBackgroundRect;
    public DividerRoundedCorner mCorners;
    public DistanceGestureContext mDistanceGestureContext;
    public FrameLayout mDividerBar;
    public final Rect mDividerBounds;
    public GestureDetector mDoubleTapDetector;
    public DividerHandleView mHandle;
    public final AnonymousClass3 mHandleDelegate;
    public int mHandleRegionHeight;
    public int mHandleRegionWidth;
    public boolean mHideHandle;
    public boolean mInteractive;
    public int mLastDraggingPosition;
    public Integer mLastHoveredOverSnapPosition;
    public boolean mMoving;
    public final Paint mPaint;
    public boolean mSetTouchRegion;
    public SplitLayout mSplitLayout;
    public SplitWindowManager mSplitWindowManager;
    public int mStartPos;
    public final Rect mTempRect;
    public DividerTooltip mTooltip;
    public int mTouchElevation;
    public final int mTouchSlop;
    public VelocityTracker mVelocityTracker;
    public ViewMotionValue mViewMotionValue;

    /* JADX INFO: renamed from: com.android.wm.shell.common.split.DividerView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends Property {
        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((DividerView) obj).mDividerBar.getLayoutParams().height);
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            DividerView dividerView = (DividerView) obj;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dividerView.mDividerBar.getLayoutParams();
            marginLayoutParams.height = ((Integer) obj2).intValue();
            dividerView.mDividerBar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DoubleTapListener extends GestureDetector.SimpleOnGestureListener {
        public DoubleTapListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            AnimatorSet animatorSet;
            if (DividerView.this.mMoving || motionEvent.getAction() != 1) {
                return false;
            }
            SplitLayout splitLayout = DividerView.this.mSplitLayout;
            if (splitLayout != null && ((animatorSet = splitLayout.mSwapAnimator) == null || !animatorSet.isRunning())) {
                splitLayout.mSplitLayoutHandler.switchSplitPosition("double tap");
            }
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.android.wm.shell.common.split.DividerView$3] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.android.wm.shell.common.split.DividerView$2] */
    public DividerView(Context context) {
        super(context);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                int i;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                SplitLayout splitLayout = DividerView.this.mSplitLayout;
                DividerSnapAlgorithm dividerSnapAlgorithm = splitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.mAllowOffscreenRatios;
                DividerSnapAlgorithm.SnapTarget snapTarget = dividerSnapAlgorithm.mLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget2 = dividerSnapAlgorithm.mSecondLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget3 = dividerSnapAlgorithm.mSecondSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget4 = dividerSnapAlgorithm.mFirstSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget5 = dividerSnapAlgorithm.mMiddleTarget;
                boolean z2 = z && dividerSnapAlgorithm.mSnapMode == 5;
                if (splitLayout.mIsLeftRightSplit) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (snapTarget4 != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z2 && snapTarget2 != snapTarget5 && snapTarget2 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (snapTarget != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : R.id.action_move_tl_30, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (snapTarget4 != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (!z2 || snapTarget2 == snapTarget5 || snapTarget2 == null) {
                    i = R.id.action_move_tl_30;
                } else {
                    String string = ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30);
                    i = R.id.action_move_tl_30;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, string));
                }
                if (snapTarget != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : i, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
            @Override // android.view.View.AccessibilityDelegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean performAccessibilityAction(android.view.View r8, int r9, android.os.Bundle r10) {
                /*
                    r7 = this;
                    r0 = 2131361936(0x7f0a0090, float:1.8343638E38)
                    r1 = 1
                    if (r9 != r0) goto L1d
                    com.android.wm.shell.common.split.DividerView r7 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r7 = r7.mSplitLayout
                    android.animation.AnimatorSet r8 = r7.mSwapAnimator
                    if (r8 == 0) goto L15
                    boolean r8 = r8.isRunning()
                    if (r8 == 0) goto L15
                    return r1
                L15:
                    com.android.wm.shell.splitscreen.StageCoordinator r7 = r7.mSplitLayoutHandler
                    java.lang.String r8 = "double tap"
                    r7.switchSplitPosition(r8)
                    return r1
                L1d:
                    com.android.wm.shell.common.split.DividerView r0 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r0 = r0.mSplitLayout
                    com.android.wm.shell.common.split.DividerSnapAlgorithm r2 = r0.mDividerSnapAlgorithm
                    boolean r3 = r2.mAllowOffscreenRatios
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mFirstSplitTarget
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r5 = r2.mLastSplitTarget
                    if (r3 == 0) goto L32
                    int r3 = r2.mSnapMode
                    r6 = 5
                    if (r3 != r6) goto L32
                    r3 = r1
                    goto L33
                L32:
                    r3 = 0
                L33:
                    r6 = 2131361918(0x7f0a007e, float:1.8343602E38)
                    if (r9 != r6) goto L3b
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissEndTarget
                    goto L6e
                L3b:
                    r6 = 2131361917(0x7f0a007d, float:1.83436E38)
                    if (r9 != r6) goto L42
                L40:
                    r4 = r5
                    goto L6e
                L42:
                    r6 = 2131361916(0x7f0a007c, float:1.8343598E38)
                    if (r9 != r6) goto L4d
                    if (r3 == 0) goto L40
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r2 = r2.mSecondLastSplitTarget
                    r4 = r2
                    goto L6e
                L4d:
                    r5 = 2131361915(0x7f0a007b, float:1.8343596E38)
                    if (r9 != r5) goto L55
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mMiddleTarget
                    goto L6e
                L55:
                    r5 = 2131361914(0x7f0a007a, float:1.8343594E38)
                    if (r9 != r5) goto L5f
                    if (r3 == 0) goto L6e
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mSecondSplitTarget
                    goto L6e
                L5f:
                    r3 = 2131361913(0x7f0a0079, float:1.8343592E38)
                    if (r9 != r3) goto L65
                    goto L6e
                L65:
                    r3 = 2131361912(0x7f0a0078, float:1.834359E38)
                    if (r9 != r3) goto L6d
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissStartTarget
                    goto L6e
                L6d:
                    r4 = 0
                L6e:
                    if (r4 == 0) goto L7a
                    int r7 = r0.mDividerPosition
                    r8 = 250(0xfa, float:3.5E-43)
                    android.view.animation.Interpolator r9 = com.android.wm.shell.shared.animation.Interpolators.FAST_OUT_SLOW_IN
                    r0.snapToTarget(r7, r4, r8, r9)
                    return r1
                L7a:
                    boolean r7 = super.performAccessibilityAction(r8, r9, r10)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DividerView.AnonymousClass3.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
            }
        };
    }

    public final void cleanUpMagneticSnapFramework() {
        ViewMotionValue viewMotionValue = this.mViewMotionValue;
        if (viewMotionValue != null) {
            viewMotionValue.dispose();
        }
        this.mDistanceGestureContext = null;
        this.mViewMotionValue = null;
        this.mLastHoveredOverSnapPosition = null;
        if (this.mTooltip.getVisibility() == 8) {
            return;
        }
        this.mTooltip.setAlpha(0.0f);
        this.mTooltip.setVisibility(8);
    }

    public final void initSnapOnMove(int i, boolean z) {
        InputDirection inputDirection = i > 0 ? InputDirection.Max : InputDirection.Min;
        Context context = ((FrameLayout) this).mContext;
        float f = this.mStartPos;
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        DistanceGestureContext distanceGestureContext = new DistanceGestureContext();
        distanceGestureContext.directionChangeSlop = scaledTouchSlop;
        if (scaledTouchSlop <= 0.0f) {
            throw new IllegalArgumentException(("directionChangeSlop must be greater than 0, was " + scaledTouchSlop).toString());
        }
        ArrayList arrayList = new ArrayList();
        distanceGestureContext.callbacks = arrayList;
        distanceGestureContext.dragOffset = f;
        distanceGestureContext.direction = inputDirection;
        distanceGestureContext.furthestDragOffset = f;
        VarHandle.storeStoreFence();
        this.mDistanceGestureContext = distanceGestureContext;
        float f2 = this.mStartPos;
        DividerSnapAlgorithm dividerSnapAlgorithm = this.mSplitLayout.mDividerSnapAlgorithm;
        Resources resources = getResources();
        if (dividerSnapAlgorithm.mMotionSpec == null) {
            ArrayList arrayList2 = dividerSnapAlgorithm.mTargets;
            float f3 = MagneticDividerUtils.DEFAULT_MAGNETIC_ATTACH_THRESHOLD;
            float f4 = resources.getDisplayMetrics().density;
            MaterialSprings materialSprings = ViewMaterialSprings$Default.Spatial;
            MaterialSprings materialSprings2 = ViewMaterialSprings$Default.Effects;
            DensityImpl densityImplDensity = DensityKt.Density(f4, 1.0f);
            ViewMotionBuilderContext viewMotionBuilderContext = new ViewMotionBuilderContext();
            viewMotionBuilderContext.$$delegate_0 = densityImplDensity;
            viewMotionBuilderContext.spatial = materialSprings;
            viewMotionBuilderContext.effects = materialSprings2;
            VarHandle.storeStoreFence();
            DividerSnapAlgorithm.SnapTarget snapTarget = (DividerSnapAlgorithm.SnapTarget) CollectionsKt.first((List) arrayList2);
            float f5 = snapTarget.position;
            Mapping.Fixed fixed = new Mapping.Fixed(f5);
            List listSingletonList = Collections.singletonList(SemanticValueKt.with(MagneticDividerUtils.SNAP_POSITION_KEY, Integer.valueOf(snapTarget.snapPosition)));
            long j = MagneticDividerUtils.MagneticSpring;
            MagneticDividerUtils$$ExternalSyntheticLambda0 magneticDividerUtils$$ExternalSyntheticLambda0 = new MagneticDividerUtils$$ExternalSyntheticLambda0();
            magneticDividerUtils$$ExternalSyntheticLambda0.f$0 = arrayList2;
            magneticDividerUtils$$ExternalSyntheticLambda0.f$1 = viewMotionBuilderContext;
            magneticDividerUtils$$ExternalSyntheticLambda0.f$2 = f5;
            VarHandle.storeStoreFence();
            DirectionalBuilderImpl directionalBuilderImpl = new DirectionalBuilderImpl(j, listSingletonList);
            EmptyList emptyList = EmptyList.INSTANCE;
            directionalBuilderImpl.prepareBuilderFn(fixed, SegmentHaptics$None.INSTANCE, emptyList);
            magneticDividerUtils$$ExternalSyntheticLambda0.invoke(directionalBuilderImpl);
            Breakpoint breakpoint = Breakpoint.maxLimit;
            directionalBuilderImpl.m877finalizeBuilderFnVpjdckA(breakpoint.position, breakpoint.key, breakpoint.breakpointHaptics, breakpoint.spring, breakpoint.guarantee, emptyList);
            dividerSnapAlgorithm.mMotionSpec = new MotionSpec(directionalBuilderImpl.build(), null, 0L, null, null, 30);
        }
        MotionSpec motionSpec = dividerSnapAlgorithm.mMotionSpec;
        ViewMotionValue viewMotionValue = new ViewMotionValue();
        ImperativeComputations imperativeComputations = new ImperativeComputations();
        imperativeComputations.motionValue = viewMotionValue;
        imperativeComputations.gestureContext = distanceGestureContext;
        imperativeComputations.stableThreshold = 0.01f;
        imperativeComputations.label = "dividerView::pos";
        arrayList.add(imperativeComputations);
        imperativeComputations.spec = motionSpec;
        imperativeComputations.currentInput = f2;
        imperativeComputations.currentAnimationTimeNanos = -1L;
        imperativeComputations.lastSegment = motionSpec.segmentAtInput(f2, distanceGestureContext.direction);
        imperativeComputations.lastGuaranteeState = GuaranteeState.Inactive;
        DiscontinuityAnimation discontinuityAnimation = DiscontinuityAnimation.None;
        imperativeComputations.lastAnimation = discontinuityAnimation;
        imperativeComputations.lastSpringState = discontinuityAnimation.springStartState;
        imperativeComputations.lastFrameTimeNanos = -1L;
        imperativeComputations.lastInput = imperativeComputations.currentInput;
        imperativeComputations.lastGestureDragOffset = distanceGestureContext.dragOffset;
        imperativeComputations.lastDirection = distanceGestureContext.direction;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setFloatValues(Float.MIN_VALUE, Float.MAX_VALUE);
        valueAnimator.setDuration(Long.MAX_VALUE);
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.start();
        ImperativeComputations$animationFrameDriver$1$1 imperativeComputations$animationFrameDriver$1$1 = new ImperativeComputations$animationFrameDriver$1$1();
        imperativeComputations$animationFrameDriver$1$1.this$0 = imperativeComputations;
        imperativeComputations$animationFrameDriver$1$1.$this_apply = valueAnimator;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(imperativeComputations$animationFrameDriver$1$1);
        imperativeComputations.animationFrameDriver = valueAnimator;
        imperativeComputations.isActive = true;
        imperativeComputations.listeners = new ArrayList();
        VarHandle.storeStoreFence();
        viewMotionValue.impl = imperativeComputations;
        new AtomicInteger(0);
        VarHandle.storeStoreFence();
        this.mViewMotionValue = viewMotionValue;
        this.mLastHoveredOverSnapPosition = Integer.valueOf(this.mSplitLayout.calculateCurrentSnapPosition());
        this.mSplitLayout.calculateCurrentSnapPosition();
        ViewMotionValue viewMotionValue2 = this.mViewMotionValue;
        DividerView$$ExternalSyntheticLambda1 dividerView$$ExternalSyntheticLambda1 = new DividerView$$ExternalSyntheticLambda1();
        dividerView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ImperativeComputations imperativeComputations2 = viewMotionValue2.impl;
        if (!imperativeComputations2.isActive) {
            throw new IllegalStateException("Check failed.");
        }
        imperativeComputations2.listeners.add(dividerView$$ExternalSyntheticLambda1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(this.mBackgroundRect, this.mPaint);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mDividerBar = (FrameLayout) findViewById(R.id.divider_bar);
        this.mHandle = (DividerHandleView) findViewById(R.id.docked_divider_handle);
        this.mCorners = (DividerRoundedCorner) findViewById(R.id.docked_divider_rounded_corner);
        this.mTooltip = (DividerTooltip) findViewById(R.id.docked_divider_tooltip);
        this.mTouchElevation = getResources().getDimensionPixelSize(R.dimen.docked_stack_divider_lift_elevation);
        this.mDoubleTapDetector = new GestureDetector(getContext(), new DoubleTapListener());
        this.mInteractive = true;
        this.mHideHandle = false;
        setOnTouchListener(this);
        this.mHandle.setAccessibilityDelegate(this.mHandleDelegate);
        setWillNotDraw(false);
        this.mPaint.setColor(getResources().getColor(R.color.split_divider_background, null));
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (!DeviceConfig.getBoolean("systemui", "cursor_hover_states_enabled", false)) {
            return false;
        }
        if (motionEvent.getAction() == 9) {
            setHovering();
            return true;
        }
        if (motionEvent.getAction() != 10) {
            return false;
        }
        releaseHovering();
        return true;
    }

    public final void onInsetsChanged(InsetsState insetsState, boolean z) {
        this.mTempRect.set(this.mSplitLayout.mDividerBounds);
        if (!insetsState.isSourceOrDefaultVisible(InsetsSource.ID_IME, WindowInsets.Type.ime())) {
            for (int iSourceSize = insetsState.sourceSize() - 1; iSourceSize >= 0; iSourceSize--) {
                InsetsSource insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
                if (insetsSourceSourceAt.getType() == WindowInsets.Type.navigationBars() && insetsSourceSourceAt.hasFlags(2)) {
                    Rect rect = this.mTempRect;
                    rect.inset(insetsSourceSourceAt.calculateVisibleInsets(rect, rect));
                }
            }
        }
        if (this.mTempRect.equals(this.mDividerBounds)) {
            return;
        }
        if (z) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, DIVIDER_HEIGHT_PROPERTY, this.mDividerBounds.height(), this.mTempRect.height());
            objectAnimatorOfInt.setInterpolator(InsetsController.RESIZE_INTERPOLATOR);
            objectAnimatorOfInt.setDuration(300L);
            objectAnimatorOfInt.addListener(this.mAnimatorListener);
            objectAnimatorOfInt.start();
        } else {
            DIVIDER_HEIGHT_PROPERTY.set(this, Integer.valueOf(this.mTempRect.height()));
            this.mSetTouchRegion = true;
        }
        this.mDividerBounds.set(this.mTempRect);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mSetTouchRegion) {
            int iWidth = (this.mDividerBounds.width() - this.mHandleRegionWidth) / 2;
            int iHeight = this.mDividerBounds.height();
            int i5 = this.mHandleRegionHeight;
            int i6 = (iHeight - i5) / 2;
            this.mTempRect.set(iWidth, i6, this.mHandleRegionWidth + iWidth, i5 + i6);
            this.mSplitWindowManager.setTouchRegion(this.mTempRect);
            this.mSetTouchRegion = false;
        }
        if (z) {
            boolean z2 = this.mSplitLayout.mIsLeftRightSplit;
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width);
            int width = z2 ? (getWidth() - dimensionPixelSize) / 2 : 0;
            int height = z2 ? 0 : (getHeight() - dimensionPixelSize) / 2;
            this.mBackgroundRect.set(width, height, z2 ? width + dimensionPixelSize : getWidth(), z2 ? getHeight() : height + dimensionPixelSize);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return PointerIcon.getSystemIcon(getContext(), this.mSplitLayout.mIsLeftRightSplit ? 1014 : 1015);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (r8 != 3) goto L58;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DividerView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void releaseHovering() {
        this.mHandle.setHovering(false);
        this.mHandle.animate().setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setDuration(200L).translationZ(0.0f).start();
    }

    public final void releaseTouching() {
        this.mHandle.setTouching(false);
        this.mHandle.animate().setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setDuration(200L).translationZ(0.0f).start();
    }

    public void setHovering() {
        this.mHandle.setHovering(true);
        this.mHandle.animate().setInterpolator(Interpolators.TOUCH_RESPONSE).setDuration(150L).translationZ(this.mTouchElevation).start();
    }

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
    public final void setInteractive(boolean z, String str, boolean z2) {
        if (z == this.mInteractive) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6072005070485667526L, 12, z ? "interactive" : "non-interactive", Boolean.valueOf(z2), str);
        }
        this.mInteractive = z;
        this.mHideHandle = z2;
        int i = 0;
        if (!z && z2 && this.mMoving) {
            SplitLayout splitLayout = this.mSplitLayout;
            int i2 = splitLayout.mDividerPosition;
            int i3 = this.mLastDraggingPosition;
            Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
            DividerView$$ExternalSyntheticLambda0 dividerView$$ExternalSyntheticLambda0 = new DividerView$$ExternalSyntheticLambda0();
            dividerView$$ExternalSyntheticLambda0.f$0 = this;
            dividerView$$ExternalSyntheticLambda0.f$1 = i2;
            VarHandle.storeStoreFence();
            splitLayout.flingDividerPosition(i3, i2, 250, interpolator, dividerView$$ExternalSyntheticLambda0);
            this.mMoving = false;
        }
        releaseTouching();
        DividerHandleView dividerHandleView = this.mHandle;
        if (!this.mInteractive && this.mHideHandle) {
            i = 4;
        }
        dividerHandleView.setVisibility(i);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.android.wm.shell.common.split.DividerView$3] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.android.wm.shell.common.split.DividerView$2] */
    public DividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                int i;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                SplitLayout splitLayout = DividerView.this.mSplitLayout;
                DividerSnapAlgorithm dividerSnapAlgorithm = splitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.mAllowOffscreenRatios;
                DividerSnapAlgorithm.SnapTarget snapTarget = dividerSnapAlgorithm.mLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget2 = dividerSnapAlgorithm.mSecondLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget3 = dividerSnapAlgorithm.mSecondSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget4 = dividerSnapAlgorithm.mFirstSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget5 = dividerSnapAlgorithm.mMiddleTarget;
                boolean z2 = z && dividerSnapAlgorithm.mSnapMode == 5;
                if (splitLayout.mIsLeftRightSplit) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (snapTarget4 != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z2 && snapTarget2 != snapTarget5 && snapTarget2 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (snapTarget != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : R.id.action_move_tl_30, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (snapTarget4 != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (!z2 || snapTarget2 == snapTarget5 || snapTarget2 == null) {
                    i = R.id.action_move_tl_30;
                } else {
                    String string = ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30);
                    i = R.id.action_move_tl_30;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, string));
                }
                if (snapTarget != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : i, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View v, int v2, Bundle v3) {
                /*
                    this = this;
                    r0 = 2131361936(0x7f0a0090, float:1.8343638E38)
                    r1 = 1
                    if (r9 != r0) goto L1d
                    com.android.wm.shell.common.split.DividerView r7 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r7 = r7.mSplitLayout
                    android.animation.AnimatorSet r8 = r7.mSwapAnimator
                    if (r8 == 0) goto L15
                    boolean r8 = r8.isRunning()
                    if (r8 == 0) goto L15
                    return r1
                L15:
                    com.android.wm.shell.splitscreen.StageCoordinator r7 = r7.mSplitLayoutHandler
                    java.lang.String r8 = "double tap"
                    r7.switchSplitPosition(r8)
                    return r1
                L1d:
                    com.android.wm.shell.common.split.DividerView r0 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r0 = r0.mSplitLayout
                    com.android.wm.shell.common.split.DividerSnapAlgorithm r2 = r0.mDividerSnapAlgorithm
                    boolean r3 = r2.mAllowOffscreenRatios
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mFirstSplitTarget
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r5 = r2.mLastSplitTarget
                    if (r3 == 0) goto L32
                    int r3 = r2.mSnapMode
                    r6 = 5
                    if (r3 != r6) goto L32
                    r3 = r1
                    goto L33
                L32:
                    r3 = 0
                L33:
                    r6 = 2131361918(0x7f0a007e, float:1.8343602E38)
                    if (r9 != r6) goto L3b
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissEndTarget
                    goto L6e
                L3b:
                    r6 = 2131361917(0x7f0a007d, float:1.83436E38)
                    if (r9 != r6) goto L42
                L40:
                    r4 = r5
                    goto L6e
                L42:
                    r6 = 2131361916(0x7f0a007c, float:1.8343598E38)
                    if (r9 != r6) goto L4d
                    if (r3 == 0) goto L40
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r2 = r2.mSecondLastSplitTarget
                    r4 = r2
                    goto L6e
                L4d:
                    r5 = 2131361915(0x7f0a007b, float:1.8343596E38)
                    if (r9 != r5) goto L55
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mMiddleTarget
                    goto L6e
                L55:
                    r5 = 2131361914(0x7f0a007a, float:1.8343594E38)
                    if (r9 != r5) goto L5f
                    if (r3 == 0) goto L6e
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mSecondSplitTarget
                    goto L6e
                L5f:
                    r3 = 2131361913(0x7f0a0079, float:1.8343592E38)
                    if (r9 != r3) goto L65
                    goto L6e
                L65:
                    r3 = 2131361912(0x7f0a0078, float:1.834359E38)
                    if (r9 != r3) goto L6d
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissStartTarget
                    goto L6e
                L6d:
                    r4 = 0
                L6e:
                    if (r4 == 0) goto L7a
                    int r7 = r0.mDividerPosition
                    r8 = 250(0xfa, float:3.5E-43)
                    android.view.animation.Interpolator r9 = com.android.wm.shell.shared.animation.Interpolators.FAST_OUT_SLOW_IN
                    r0.snapToTarget(r7, r4, r8, r9)
                    return r1
                L7a:
                    boolean r7 = super.performAccessibilityAction(r8, r9, r10)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DividerView.AnonymousClass3.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.android.wm.shell.common.split.DividerView$3] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.android.wm.shell.common.split.DividerView$2] */
    public DividerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                int i2;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                SplitLayout splitLayout = DividerView.this.mSplitLayout;
                DividerSnapAlgorithm dividerSnapAlgorithm = splitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.mAllowOffscreenRatios;
                DividerSnapAlgorithm.SnapTarget snapTarget = dividerSnapAlgorithm.mLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget2 = dividerSnapAlgorithm.mSecondLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget3 = dividerSnapAlgorithm.mSecondSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget4 = dividerSnapAlgorithm.mFirstSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget5 = dividerSnapAlgorithm.mMiddleTarget;
                boolean z2 = z && dividerSnapAlgorithm.mSnapMode == 5;
                if (splitLayout.mIsLeftRightSplit) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (snapTarget4 != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z2 && snapTarget2 != snapTarget5 && snapTarget2 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (snapTarget != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : R.id.action_move_tl_30, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (snapTarget4 != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (!z2 || snapTarget2 == snapTarget5 || snapTarget2 == null) {
                    i2 = R.id.action_move_tl_30;
                } else {
                    String string = ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30);
                    i2 = R.id.action_move_tl_30;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, string));
                }
                if (snapTarget != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : i2, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View v, int v2, Bundle v3) {
                /*
                    this = this;
                    r0 = 2131361936(0x7f0a0090, float:1.8343638E38)
                    r1 = 1
                    if (r9 != r0) goto L1d
                    com.android.wm.shell.common.split.DividerView r7 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r7 = r7.mSplitLayout
                    android.animation.AnimatorSet r8 = r7.mSwapAnimator
                    if (r8 == 0) goto L15
                    boolean r8 = r8.isRunning()
                    if (r8 == 0) goto L15
                    return r1
                L15:
                    com.android.wm.shell.splitscreen.StageCoordinator r7 = r7.mSplitLayoutHandler
                    java.lang.String r8 = "double tap"
                    r7.switchSplitPosition(r8)
                    return r1
                L1d:
                    com.android.wm.shell.common.split.DividerView r0 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r0 = r0.mSplitLayout
                    com.android.wm.shell.common.split.DividerSnapAlgorithm r2 = r0.mDividerSnapAlgorithm
                    boolean r3 = r2.mAllowOffscreenRatios
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mFirstSplitTarget
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r5 = r2.mLastSplitTarget
                    if (r3 == 0) goto L32
                    int r3 = r2.mSnapMode
                    r6 = 5
                    if (r3 != r6) goto L32
                    r3 = r1
                    goto L33
                L32:
                    r3 = 0
                L33:
                    r6 = 2131361918(0x7f0a007e, float:1.8343602E38)
                    if (r9 != r6) goto L3b
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissEndTarget
                    goto L6e
                L3b:
                    r6 = 2131361917(0x7f0a007d, float:1.83436E38)
                    if (r9 != r6) goto L42
                L40:
                    r4 = r5
                    goto L6e
                L42:
                    r6 = 2131361916(0x7f0a007c, float:1.8343598E38)
                    if (r9 != r6) goto L4d
                    if (r3 == 0) goto L40
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r2 = r2.mSecondLastSplitTarget
                    r4 = r2
                    goto L6e
                L4d:
                    r5 = 2131361915(0x7f0a007b, float:1.8343596E38)
                    if (r9 != r5) goto L55
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mMiddleTarget
                    goto L6e
                L55:
                    r5 = 2131361914(0x7f0a007a, float:1.8343594E38)
                    if (r9 != r5) goto L5f
                    if (r3 == 0) goto L6e
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mSecondSplitTarget
                    goto L6e
                L5f:
                    r3 = 2131361913(0x7f0a0079, float:1.8343592E38)
                    if (r9 != r3) goto L65
                    goto L6e
                L65:
                    r3 = 2131361912(0x7f0a0078, float:1.834359E38)
                    if (r9 != r3) goto L6d
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissStartTarget
                    goto L6e
                L6d:
                    r4 = 0
                L6e:
                    if (r4 == 0) goto L7a
                    int r7 = r0.mDividerPosition
                    r8 = 250(0xfa, float:3.5E-43)
                    android.view.animation.Interpolator r9 = com.android.wm.shell.shared.animation.Interpolators.FAST_OUT_SLOW_IN
                    r0.snapToTarget(r7, r4, r8, r9)
                    return r1
                L7a:
                    boolean r7 = super.performAccessibilityAction(r8, r9, r10)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DividerView.AnonymousClass3.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.android.wm.shell.common.split.DividerView$3] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.android.wm.shell.common.split.DividerView$2] */
    public DividerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                int i22;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                SplitLayout splitLayout = DividerView.this.mSplitLayout;
                DividerSnapAlgorithm dividerSnapAlgorithm = splitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.mAllowOffscreenRatios;
                DividerSnapAlgorithm.SnapTarget snapTarget = dividerSnapAlgorithm.mLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget2 = dividerSnapAlgorithm.mSecondLastSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget3 = dividerSnapAlgorithm.mSecondSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget4 = dividerSnapAlgorithm.mFirstSplitTarget;
                DividerSnapAlgorithm.SnapTarget snapTarget5 = dividerSnapAlgorithm.mMiddleTarget;
                boolean z2 = z && dividerSnapAlgorithm.mSnapMode == 5;
                if (splitLayout.mIsLeftRightSplit) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (snapTarget4 != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z2 && snapTarget2 != snapTarget5 && snapTarget2 != null) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (snapTarget != snapTarget5) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : R.id.action_move_tl_30, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (snapTarget4 != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_90 : R.id.action_move_tl_70, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z2 && snapTarget3 != snapTarget5 && snapTarget3 != null) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.mTargets.size() - 2 > 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (!z2 || snapTarget2 == snapTarget5 || snapTarget2 == null) {
                    i22 = R.id.action_move_tl_30;
                } else {
                    String string = ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30);
                    i22 = R.id.action_move_tl_30;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, string));
                }
                if (snapTarget != snapTarget5) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(z2 ? R.id.action_move_tl_10 : i22, z2 ? ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View v, int v2, Bundle v3) {
                /*
                    this = this;
                    r0 = 2131361936(0x7f0a0090, float:1.8343638E38)
                    r1 = 1
                    if (r9 != r0) goto L1d
                    com.android.wm.shell.common.split.DividerView r7 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r7 = r7.mSplitLayout
                    android.animation.AnimatorSet r8 = r7.mSwapAnimator
                    if (r8 == 0) goto L15
                    boolean r8 = r8.isRunning()
                    if (r8 == 0) goto L15
                    return r1
                L15:
                    com.android.wm.shell.splitscreen.StageCoordinator r7 = r7.mSplitLayoutHandler
                    java.lang.String r8 = "double tap"
                    r7.switchSplitPosition(r8)
                    return r1
                L1d:
                    com.android.wm.shell.common.split.DividerView r0 = com.android.wm.shell.common.split.DividerView.this
                    com.android.wm.shell.common.split.SplitLayout r0 = r0.mSplitLayout
                    com.android.wm.shell.common.split.DividerSnapAlgorithm r2 = r0.mDividerSnapAlgorithm
                    boolean r3 = r2.mAllowOffscreenRatios
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mFirstSplitTarget
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r5 = r2.mLastSplitTarget
                    if (r3 == 0) goto L32
                    int r3 = r2.mSnapMode
                    r6 = 5
                    if (r3 != r6) goto L32
                    r3 = r1
                    goto L33
                L32:
                    r3 = 0
                L33:
                    r6 = 2131361918(0x7f0a007e, float:1.8343602E38)
                    if (r9 != r6) goto L3b
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissEndTarget
                    goto L6e
                L3b:
                    r6 = 2131361917(0x7f0a007d, float:1.83436E38)
                    if (r9 != r6) goto L42
                L40:
                    r4 = r5
                    goto L6e
                L42:
                    r6 = 2131361916(0x7f0a007c, float:1.8343598E38)
                    if (r9 != r6) goto L4d
                    if (r3 == 0) goto L40
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r2 = r2.mSecondLastSplitTarget
                    r4 = r2
                    goto L6e
                L4d:
                    r5 = 2131361915(0x7f0a007b, float:1.8343596E38)
                    if (r9 != r5) goto L55
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mMiddleTarget
                    goto L6e
                L55:
                    r5 = 2131361914(0x7f0a007a, float:1.8343594E38)
                    if (r9 != r5) goto L5f
                    if (r3 == 0) goto L6e
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mSecondSplitTarget
                    goto L6e
                L5f:
                    r3 = 2131361913(0x7f0a0079, float:1.8343592E38)
                    if (r9 != r3) goto L65
                    goto L6e
                L65:
                    r3 = 2131361912(0x7f0a0078, float:1.834359E38)
                    if (r9 != r3) goto L6d
                    com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r2.mDismissStartTarget
                    goto L6e
                L6d:
                    r4 = 0
                L6e:
                    if (r4 == 0) goto L7a
                    int r7 = r0.mDividerPosition
                    r8 = 250(0xfa, float:3.5E-43)
                    android.view.animation.Interpolator r9 = com.android.wm.shell.shared.animation.Interpolators.FAST_OUT_SLOW_IN
                    r0.snapToTarget(r7, r4, r8, r9)
                    return r1
                L7a:
                    boolean r7 = super.performAccessibilityAction(r8, r9, r10)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DividerView.AnonymousClass3.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
            }
        };
    }
}
