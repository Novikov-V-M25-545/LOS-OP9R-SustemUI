package com.android.systemui.navigationbar.gestural;

import android.R;
import android.graphics.Point;
import android.os.Handler;
import android.util.MathUtils;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.core.animation.Interpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.navigationbar.gestural.BackPanel;
import com.android.systemui.navigationbar.gestural.EdgePanelParams;
import com.android.systemui.plugins.NavigationEdgeBackPlugin;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BackPanelController extends ViewController implements NavigationEdgeBackPlugin {
    public NavigationEdgeBackPlugin.BackCallback backCallback;
    public ConfigurationController configurationController;
    public BackPanelController$configurationListener$1 configurationListener;
    public GestureState currentState;
    public Point displaySize;
    public float entryToActiveDelay;
    public BackPanelController$$ExternalSyntheticLambda0 entryToActiveDelayCalculation;
    public BackPanelController$failsafeRunnable$1 failsafeRunnable;
    public float fullyStretchedThreshold;
    public long gestureEntryTime;
    public long gestureInactiveTime;
    public boolean hasPassedDragSlop;
    public InteractionJankMonitor interactionJankMonitor;
    public boolean isLongSwipeEnabled;
    public WindowManager.LayoutParams layoutParams;
    public float longSwipeThreshold;
    public Handler mainHandler;
    public int minFlingDistance;
    public DelayedOnAnimationEndListener onAlphaEndSetGoneStateListener;
    public DelayedOnAnimationEndListener onEndSetCommittedStateListener;
    public DelayedOnAnimationEndListener onEndSetGoneStateListener;
    public EdgePanelParams params;
    public long pastThresholdWhileEntryOrInactiveTime;
    public Interpolator previousPreThresholdWidthInterpolator;
    public GestureState previousState;
    public float previousXTranslation;
    public float previousXTranslationOnActiveOffset;
    public float startX;
    public float startY;
    public SystemClock systemClock;
    public float totalTouchDeltaActive;
    public float totalTouchDeltaInactive;
    public float touchDeltaStartX;
    public boolean triggerLongSwipe;
    public VelocityTracker velocityTracker;
    public VibratorHelper vibratorHelper;
    public ViewConfiguration viewConfiguration;
    public WindowManager windowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DelayedOnAnimationEndListener implements DynamicAnimation.OnAnimationEndListener {
        public final Handler handler;
        public final Runnable runnable;

        public DelayedOnAnimationEndListener(Handler handler, Runnable runnable) {
            this.handler = handler;
            this.runnable = runnable;
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            dynamicAnimation.removeEndListener(this);
            if (z) {
                return;
            }
            this.handler.postDelayed(this.runnable, Math.max(0L, 0 - BackPanelController.this.getElapsedTimeSinceEntry()));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class GestureState {
        public static final /* synthetic */ GestureState[] $VALUES;
        public static final GestureState ACTIVE;
        public static final GestureState CANCELLED;
        public static final GestureState COMMITTED;
        public static final GestureState ENTRY;
        public static final GestureState FLUNG;
        public static final GestureState GONE;
        public static final GestureState INACTIVE;

        static {
            GestureState gestureState = new GestureState("GONE", 0);
            GONE = gestureState;
            GestureState gestureState2 = new GestureState("ENTRY", 1);
            ENTRY = gestureState2;
            GestureState gestureState3 = new GestureState("ACTIVE", 2);
            ACTIVE = gestureState3;
            GestureState gestureState4 = new GestureState("INACTIVE", 3);
            INACTIVE = gestureState4;
            GestureState gestureState5 = new GestureState("FLUNG", 4);
            FLUNG = gestureState5;
            GestureState gestureState6 = new GestureState("COMMITTED", 5);
            COMMITTED = gestureState6;
            GestureState gestureState7 = new GestureState("CANCELLED", 6);
            CANCELLED = gestureState7;
            GestureState[] gestureStateArr = {gestureState, gestureState2, gestureState3, gestureState4, gestureState5, gestureState6, gestureState7};
            $VALUES = gestureStateArr;
            EnumEntriesKt.enumEntries(gestureStateArr);
        }

        public static GestureState valueOf(String str) {
            return (GestureState) Enum.valueOf(GestureState.class, str);
        }

        public static GestureState[] values() {
            return (GestureState[]) $VALUES.clone();
        }
    }

    public static boolean isFlungAwayFromEdge$default(BackPanelController backPanelController, float f) {
        float fFloatValue;
        float f2 = backPanelController.touchDeltaStartX;
        float f3 = ((BackPanel) backPanelController.mView).isLeftPanel ? f - f2 : f2 - f;
        if (backPanelController.velocityTracker == null) {
            backPanelController.velocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = backPanelController.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            Float fValueOf = Float.valueOf(velocityTracker.getXVelocity());
            if (!((BackPanel) backPanelController.mView).isLeftPanel) {
                fValueOf = null;
            }
            fFloatValue = fValueOf != null ? fValueOf.floatValue() : velocityTracker.getXVelocity() * (-1);
        } else {
            fFloatValue = 0.0f;
        }
        return f3 > ((float) backPanelController.minFlingDistance) && ((fFloatValue > ((float) backPanelController.viewConfiguration.getScaledMinimumFlingVelocity()) ? 1 : (fFloatValue == ((float) backPanelController.viewConfiguration.getScaledMinimumFlingVelocity()) ? 0 : -1)) > 0);
    }

    public static boolean isPastThresholdToActive$default(BackPanelController backPanelController, boolean z, BackPanelController$$ExternalSyntheticLambda0 backPanelController$$ExternalSyntheticLambda0, int i) {
        Float fValueOf = Float.valueOf(160.0f);
        if ((i & 2) != 0) {
            fValueOf = null;
        }
        if ((i & 4) != 0) {
            backPanelController$$ExternalSyntheticLambda0 = new BackPanelController$$ExternalSyntheticLambda0(0);
            backPanelController$$ExternalSyntheticLambda0.f$0 = fValueOf;
            VarHandle.storeStoreFence();
        }
        SystemClock systemClock = backPanelController.systemClock;
        boolean z2 = backPanelController.pastThresholdWhileEntryOrInactiveTime == 0;
        if (!z) {
            backPanelController.pastThresholdWhileEntryOrInactiveTime = 0L;
            return false;
        }
        if (z2) {
            ((SystemClockImpl) systemClock).getClass();
            backPanelController.pastThresholdWhileEntryOrInactiveTime = android.os.SystemClock.uptimeMillis();
            backPanelController.entryToActiveDelay = ((Number) backPanelController$$ExternalSyntheticLambda0.invoke()).floatValue();
        }
        ((SystemClockImpl) systemClock).getClass();
        return ((float) (android.os.SystemClock.uptimeMillis() - backPanelController.pastThresholdWhileEntryOrInactiveTime)) > backPanelController.entryToActiveDelay;
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public final void dump(String str, PrintWriter printWriter) {
        printWriter.println(str + "BackPanelController:");
        printWriter.println(str + "  currentState=" + this.currentState);
        printWriter.println(str + "  isLeftPanel=" + ((BackPanel) this.mView).isLeftPanel);
    }

    public final BackPanel getBackPanelView$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        return (BackPanel) this.mView;
    }

    public final long getElapsedTimeSinceEntry() {
        ((SystemClockImpl) this.systemClock).getClass();
        return android.os.SystemClock.uptimeMillis() - this.gestureEntryTime;
    }

    @Override // com.android.systemui.plugins.Plugin
    public final void onDestroy() {
        this.mainHandler.removeCallbacks(this.failsafeRunnable);
        this.windowManager.removeView(this.mView);
    }

    /* JADX WARN: Removed duplicated region for block: B:278:0x044c  */
    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMotionEvent(android.view.MotionEvent r29) {
        /*
            Method dump skipped, instruction units count: 1388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.BackPanelController.onMotionEvent(android.view.MotionEvent):void");
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        updateConfiguration$1();
        ConfigurationController configurationController = this.configurationController;
        boolean zIsLayoutRtl = configurationController.isLayoutRtl();
        BackPanel backPanel = (BackPanel) this.mView;
        if (backPanel.arrowsPointLeft != zIsLayoutRtl) {
            backPanel.invalidate();
            backPanel.arrowsPointLeft = zIsLayoutRtl;
        }
        updateArrowState(GestureState.GONE, true);
        updateRestingArrowDimens();
        configurationController.addCallback(this.configurationListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.configurationController.removeCallback(this.configurationListener);
    }

    public final void playWithBackgroundWidthAnimation(DelayedOnAnimationEndListener delayedOnAnimationEndListener, long j) {
        Handler handler = this.mainHandler;
        if (j != 0) {
            BackPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1 backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1 = new BackPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1();
            backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1.this$0 = this;
            backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1.$onEnd$inlined = delayedOnAnimationEndListener;
            VarHandle.storeStoreFence();
            handler.postDelayed(backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1, j);
            return;
        }
        updateRestingArrowDimens();
        BackPanel backPanel = (BackPanel) this.mView;
        BackPanel.AnimatedFloat animatedFloat = backPanel.backgroundWidth;
        backPanel.getClass();
        SpringAnimation springAnimation = animatedFloat.animation;
        if (springAnimation.mRunning) {
            springAnimation.addEndListener(delayedOnAnimationEndListener);
            return;
        }
        delayedOnAnimationEndListener.runnable.run();
        BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$1 = this.failsafeRunnable;
        handler.removeCallbacks(backPanelController$failsafeRunnable$1);
        handler.postDelayed(backPanelController$failsafeRunnable$1, 350L);
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public final void setBackCallback(NavigationEdgeBackPlugin.BackCallback backCallback) {
        this.backCallback = backCallback;
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public final void setDisplaySize(Point point) {
        this.displaySize.set(point.x, point.y);
        this.fullyStretchedThreshold = Math.min(point.x, this.params.swipeProgressThreshold);
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public final void setIsLeftPanel(boolean z) {
        ((BackPanel) this.mView).isLeftPanel = z;
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams == null) {
            layoutParams = null;
        }
        layoutParams.gravity = z ? 51 : 53;
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public final void setLayoutParams(WindowManager.LayoutParams layoutParams) {
        this.layoutParams = layoutParams;
        this.windowManager.addView(this.mView, layoutParams);
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public final void setLongSwipeEnabled(boolean z) {
        float fMin;
        if (z) {
            float f = this.displaySize.x * 0.5f;
            WindowManager.LayoutParams layoutParams = this.layoutParams;
            if (layoutParams == null) {
                layoutParams = null;
            }
            fMin = MathUtils.min(f, layoutParams.width * 2.5f);
        } else {
            fMin = 0.0f;
        }
        this.longSwipeThreshold = fMin;
        boolean z2 = false;
        boolean z3 = fMin > 0.0f;
        this.isLongSwipeEnabled = z3;
        if (z3 && this.triggerLongSwipe) {
            z2 = true;
        }
        setTriggerLongSwipe(z2);
    }

    public final void setTriggerLongSwipe(boolean z) {
        if (this.triggerLongSwipe != z) {
            this.triggerLongSwipe = z;
            VibratorHelper vibratorHelper = this.vibratorHelper;
            View view = this.mView;
            vibratorHelper.getClass();
            view.performHapticFeedback(23);
            updateRestingArrowDimens();
            this.mainHandler.removeCallbacks(this.failsafeRunnable);
            Iterator it = ((BackPanel) this.mView).allAnimatedFloat.iterator();
            while (it.hasNext()) {
                ((BackPanel.AnimatedFloat) it.next()).animation.cancel();
            }
            ((BackPanel) this.mView).triggerLongSwipe = this.triggerLongSwipe;
            updateConfiguration$1();
            NavigationEdgeBackPlugin.BackCallback backCallback = this.backCallback;
            if (backCallback == null) {
                backCallback = null;
            }
            backCallback.setTriggerLongSwipe(this.triggerLongSwipe);
        }
    }

    public final void updateArrowState(GestureState gestureState, boolean z) {
        VibratorHelper vibratorHelper = this.vibratorHelper;
        SystemClock systemClock = this.systemClock;
        EdgePanelParams edgePanelParams = this.params;
        DelayedOnAnimationEndListener delayedOnAnimationEndListener = this.onEndSetGoneStateListener;
        Handler handler = this.mainHandler;
        if (z || this.currentState != gestureState) {
            this.previousState = this.currentState;
            this.currentState = gestureState;
            int iOrdinal = gestureState.ordinal();
            if (iOrdinal == 0) {
                this.interactionJankMonitor.end(88);
            } else if (iOrdinal == 1) {
                this.interactionJankMonitor.cancel(88);
                this.interactionJankMonitor.begin(this.mView, 88);
            }
            switch (this.currentState.ordinal()) {
                case 0:
                    break;
                case 1:
                case 3:
                    setTriggerLongSwipe(false);
                    NavigationEdgeBackPlugin.BackCallback backCallback = this.backCallback;
                    if (backCallback == null) {
                        backCallback = null;
                    }
                    backCallback.setTriggerBack(false);
                    break;
                case 2:
                    if (this.triggerLongSwipe) {
                        NavigationEdgeBackPlugin.BackCallback backCallback2 = this.backCallback;
                        if (backCallback2 == null) {
                            backCallback2 = null;
                        }
                        backCallback2.triggerBack(false);
                    }
                    NavigationEdgeBackPlugin.BackCallback backCallback3 = this.backCallback;
                    if (backCallback3 == null) {
                        backCallback3 = null;
                    }
                    backCallback3.setTriggerBack(true);
                    break;
                case 4:
                case 5:
                    if (this.previousState != GestureState.FLUNG) {
                        NavigationEdgeBackPlugin.BackCallback backCallback4 = this.backCallback;
                        if (backCallback4 == null) {
                            backCallback4 = null;
                        }
                        backCallback4.triggerBack(false);
                    }
                    break;
                case 6:
                    NavigationEdgeBackPlugin.BackCallback backCallback5 = this.backCallback;
                    if (backCallback5 == null) {
                        backCallback5 = null;
                    }
                    backCallback5.cancelBack();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            switch (this.currentState.ordinal()) {
                case 0:
                    updateRestingArrowDimens();
                    this.mView.setVisibility(8);
                    return;
                case 1:
                    this.mView.setVisibility(0);
                    updateRestingArrowDimens();
                    ((SystemClockImpl) systemClock).getClass();
                    this.gestureEntryTime = android.os.SystemClock.uptimeMillis();
                    return;
                case 2:
                    this.previousXTranslationOnActiveOffset = this.previousXTranslation;
                    updateRestingArrowDimens();
                    View view = this.mView;
                    vibratorHelper.getClass();
                    view.performHapticFeedback(23);
                    ((BackPanel) this.mView).popOffEdge(this.previousState == GestureState.INACTIVE ? 4.7f : 4.5f);
                    return;
                case 3:
                    ((SystemClockImpl) systemClock).getClass();
                    this.gestureInactiveTime = android.os.SystemClock.uptimeMillis();
                    this.totalTouchDeltaInactive = -edgePanelParams.deactivationTriggerThreshold;
                    ((BackPanel) this.mView).popOffEdge(-1.5f);
                    View view2 = this.mView;
                    vibratorHelper.getClass();
                    view2.performHapticFeedback(24);
                    updateRestingArrowDimens();
                    return;
                case 4:
                    if (this.previousState != GestureState.ACTIVE) {
                        View view3 = this.mView;
                        vibratorHelper.getClass();
                        view3.performHapticFeedback(23);
                    }
                    BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$1 = new BackPanelController$failsafeRunnable$1(6);
                    backPanelController$failsafeRunnable$1.this$0 = this;
                    VarHandle.storeStoreFence();
                    handler.postDelayed(backPanelController$failsafeRunnable$1, 60L);
                    handler.postDelayed(this.onEndSetCommittedStateListener.runnable, 160L);
                    updateRestingArrowDimens();
                    return;
                case 5:
                    if (this.previousState == GestureState.FLUNG) {
                        updateRestingArrowDimens();
                        handler.postDelayed(delayedOnAnimationEndListener.runnable, 120L);
                        return;
                    } else {
                        BackPanel backPanel = (BackPanel) this.mView;
                        backPanel.scalePivotX.snapTo(backPanel.backgroundWidth.pos / 2);
                        BackPanel.AnimatedFloat.stretchTo$default(backPanel.scale, 0.0f, Float.valueOf(3.0f), 4);
                        handler.postDelayed(this.onAlphaEndSetGoneStateListener.runnable, 80L);
                        return;
                    }
                case 6:
                    playWithBackgroundWidthAnimation(delayedOnAnimationEndListener, Math.max(0L, 200 - getElapsedTimeSinceEntry()));
                    EdgePanelParams.BackIndicatorDimens backIndicatorDimens = edgePanelParams.cancelledIndicator;
                    if (backIndicatorDimens == null) {
                        backIndicatorDimens = null;
                    }
                    Step step = backIndicatorDimens.arrowDimens.alphaSpring;
                    SpringForce springForce = step != null ? (SpringForce) step.get(0.0f).value : null;
                    BackPanel.AnimatedFloat animatedFloat = ((BackPanel) this.mView).arrowAlpha;
                    SpringAnimation springAnimation = animatedFloat.animation;
                    springAnimation.cancel();
                    springAnimation.mVelocity = 0.0f;
                    if (springForce != null) {
                        springAnimation.mSpring = springForce;
                    }
                    springAnimation.animateToFinalPosition(animatedFloat.restingPosition + 0.0f);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void updateConfiguration$1() {
        EdgePanelParams edgePanelParams = this.params;
        edgePanelParams.update(this.mView.getResources());
        BackPanel backPanel = (BackPanel) this.mView;
        backPanel.arrowPaint.setStrokeWidth(edgePanelParams.arrowThickness);
        boolean z = (backPanel.getResources().getConfiguration().uiMode & 48) == 32;
        backPanel.arrowPaint.setColor(backPanel.getContext().getColor(z ? R.color.materialColorOnSurfaceVariant : R.color.materialColorOnTertiary));
        backPanel.arrowBackgroundPaint.setColor(backPanel.getContext().getColor(z ? R.color.materialColorSurfaceContainer : R.color.materialColorSurfaceContainerLow));
        this.minFlingDistance = this.viewConfiguration.getScaledTouchSlop() * 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0261  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateRestingArrowDimens() {
        /*
            Method dump skipped, instruction units count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.BackPanelController.updateRestingArrowDimens():void");
    }

    public static /* synthetic */ void getCurrentState$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getParams$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
