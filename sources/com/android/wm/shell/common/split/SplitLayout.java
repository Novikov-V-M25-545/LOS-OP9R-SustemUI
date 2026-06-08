package com.android.wm.shell.common.split;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Display;
import android.view.InsetsController;
import android.view.InsetsSource;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.RoundedCorner;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitStatusBarHider;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.splitscreen.StageCoordinator$$ExternalSyntheticLambda11;
import com.android.wm.shell.splitscreen.StageCoordinator$$ExternalSyntheticLambda7;
import com.android.wm.shell.splitscreen.StageTaskListener;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitLayout implements DisplayInsetsController.OnInsetsChangedListener {
    public boolean mAllowLeftRightSplitInPortrait;
    public List mContentBounds;
    public Context mContext;
    public int mDensity;
    public DesktopState mDesktopState;
    public boolean mDimNonImeSide;
    public DisplayController mDisplayController;
    public DisplayImeController mDisplayImeController;
    public Rect mDividerBounds;
    public ValueAnimator mDividerFlingAnimator;
    public int mDividerInsets;
    public int mDividerPosition;
    public int mDividerSize;
    DividerSnapAlgorithm mDividerSnapAlgorithm;
    public int mDividerWindowWidth;
    public boolean mFreezeDividerWindow;
    public Handler mHandler;
    public ImePositionProcessor mImePositionProcessor;
    public boolean mInitialized;
    public InsetsState mInsetsState;
    public InteractionJankMonitor mInteractionJankMonitor;
    public Rect mInvisibleBounds;
    public boolean mIsLargeScreen;
    public boolean mIsLeftRightSplit;
    public MSDLPlayer mMSDLPlayer;
    public List mOffscreenTouchZones;
    public int mOrientation;
    public StageCoordinator.AnonymousClass1 mParentContainerCallbacks;
    public Insets mPinnedTaskbarInsets;
    public Rect mRootBounds;
    public int mRotation;
    public StageCoordinator mSplitLayoutHandler;
    public SplitState mSplitState;
    public SplitWindowManager mSplitWindowManager;
    public List mStageBounds;
    public SplitStatusBarHider mStatusBarHider;
    public ResizingEffectPolicy mSurfaceEffectPolicy;
    public AnimatorSet mSwapAnimator;
    public ShellTaskOrganizer mTaskOrganizer;
    public Rect mTempRect;
    public int mUiMode;
    public WindowContainerToken mWinToken1;
    public WindowContainerToken mWinToken2;
    public static final Interpolator SHRINK_INTERPOLATOR = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
    public static final Interpolator GROW_INTERPOLATOR = new PathInterpolator(0.45f, 0.0f, 0.5f, 1.0f);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ImePositionProcessor implements DisplayImeController.ImePositionProcessor {
        public float mDimValue1;
        public float mDimValue2;
        public int mDisplayId;
        public int mEndImeTop;
        public boolean mHasImeFocus;
        public boolean mImeShown;
        public float mLastDim1;
        public float mLastDim2;
        public int mLastYOffset;
        public int mStartImeTop;
        public float mTargetDim1;
        public float mTargetDim2;
        public int mTargetYOffset;
        public int mYOffsetForIme;
        public /* synthetic */ SplitLayout this$0;

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public final void onImeControlTargetChanged(int i, boolean z) {
            SplitLayout splitLayout = this.this$0;
            StageCoordinator stageCoordinator = splitLayout.mSplitLayoutHandler;
            if (i == this.mDisplayId && !z && this.mImeShown) {
                reset();
                DividerView dividerView = splitLayout.mSplitWindowManager.mDividerView;
                if (dividerView != null) {
                    dividerView.setInteractive(true, "onImeControlTargetChanged", true);
                }
                stageCoordinator.setLayoutOffsetTarget(0, splitLayout);
                stageCoordinator.onLayoutPositionChanging(splitLayout);
            }
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public final void onImeEndPositioning(int i, boolean z) {
            SplitLayout splitLayout = this.this$0;
            StageCoordinator stageCoordinator = splitLayout.mSplitLayoutHandler;
            if (i != this.mDisplayId || z) {
                return;
            }
            if (this.mHasImeFocus || !this.mImeShown) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -9149866949618287148L, 3, Boolean.valueOf(z));
                }
                onProgress(1.0f);
                stageCoordinator.onLayoutPositionChanging(splitLayout);
                if (this.mImeShown) {
                    return;
                }
                stageCoordinator.setExcludeImeInsets(false);
            }
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public final void onImePositionChanged(int i, int i2) {
            if (!(i == this.mDisplayId && this.mHasImeFocus) && this.mImeShown) {
                return;
            }
            onProgress((i2 - this.mStartImeTop) / (this.mEndImeTop - r3));
            SplitLayout splitLayout = this.this$0;
            splitLayout.mSplitLayoutHandler.onLayoutPositionChanging(splitLayout);
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public final void onImeRequested(int i, boolean z) {
            if (i != this.mDisplayId) {
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4191550307873537023L, 0, String.valueOf(z));
            }
            this.this$0.mSplitLayoutHandler.setExcludeImeInsets(true);
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public final int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2) {
            SplitLayout splitLayout = this.this$0;
            boolean z3 = splitLayout.mDimNonImeSide;
            StageCoordinator stageCoordinator = splitLayout.mSplitLayoutHandler;
            int i4 = this.mDisplayId;
            if (i == i4 && splitLayout.mInitialized) {
                int splitItemPosition = stageCoordinator.getSplitItemPosition(splitLayout.mTaskOrganizer.getImeLayeringTarget(i4));
                boolean z4 = splitItemPosition != -1;
                this.mHasImeFocus = z4;
                if (z4 || !z) {
                    int i5 = z ? i2 : i3;
                    this.mStartImeTop = i5;
                    if (z) {
                        i2 = i3;
                    }
                    this.mEndImeTop = i2;
                    this.mImeShown = z;
                    this.mLastDim1 = this.mDimValue1;
                    this.mTargetDim1 = (splitItemPosition == 1 && z && z3) ? 0.3f : 0.0f;
                    this.mLastDim2 = this.mDimValue2;
                    this.mTargetDim2 = (splitItemPosition == 0 && z && z3) ? 0.3f : 0.0f;
                    this.mLastYOffset = this.mYOffsetForIme;
                    int i6 = (splitItemPosition != 1 || z2 || splitLayout.mIsLeftRightSplit || !z) ? 0 : -Math.min(Math.abs(i2 - i5), (int) Math.max(splitLayout.getTopLeftBounds().bottom - (splitLayout.getTopLeftBounds().height() * 0.3f), 0.0f));
                    this.mTargetYOffset = i6;
                    int i7 = this.mLastYOffset;
                    if (i6 != i7) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 506703508172978242L, 5, Long.valueOf(i7), Long.valueOf(i6));
                        }
                        stageCoordinator.setLayoutOffsetTarget(this.mTargetYOffset, splitLayout);
                    }
                    boolean z5 = (this.mImeShown && this.mHasImeFocus && !z2) ? false : true;
                    DividerView dividerView = splitLayout.mSplitWindowManager.mDividerView;
                    if (dividerView != null) {
                        dividerView.setInteractive(z5, "onImeStartPositioning", true);
                    }
                    if (this.mImeShown) {
                        stageCoordinator.setExcludeImeInsets(false);
                    }
                    if (this.mTargetYOffset != this.mLastYOffset) {
                        return 1;
                    }
                }
            }
            return 0;
        }

        public final void onProgress(float f) {
            if (!this.this$0.mSplitState.currentStateHasOffscreenApps()) {
                float f2 = this.mLastDim1;
                this.mDimValue1 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(this.mTargetDim1, f2, f, f2);
                float f3 = this.mLastDim2;
                this.mDimValue2 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(this.mTargetDim2, f3, f, f3);
            }
            float f4 = this.mLastYOffset;
            this.mYOffsetForIme = (int) AndroidFlingSpline$$ExternalSyntheticOutline0.m(this.mTargetYOffset, f4, f, f4);
        }

        public final void reset() {
            this.mHasImeFocus = false;
            this.mImeShown = false;
            this.mTargetYOffset = 0;
            this.mLastYOffset = 0;
            this.mYOffsetForIme = 0;
            this.mTargetDim1 = 0.0f;
            this.mLastDim1 = 0.0f;
            this.mDimValue1 = 0.0f;
            this.mTargetDim2 = 0.0f;
            this.mLastDim2 = 0.0f;
            this.mDimValue2 = 0.0f;
        }
    }

    public final int calculateCurrentSnapPosition() {
        return this.mDividerSnapAlgorithm.snap(this.mDividerPosition, true).snapPosition;
    }

    public final DividerSnapAlgorithm.SnapTarget findSnapTarget(float f, int i) {
        DividerSnapAlgorithm dividerSnapAlgorithm = this.mDividerSnapAlgorithm;
        DividerSnapAlgorithm.SnapTarget snapTarget = dividerSnapAlgorithm.mDismissEndTarget;
        DividerSnapAlgorithm.SnapTarget snapTarget2 = dividerSnapAlgorithm.mDismissStartTarget;
        float f2 = dividerSnapAlgorithm.mMinDismissVelocityPxPerSecond;
        if (i >= dividerSnapAlgorithm.mFirstSplitTarget.position || f >= (-f2)) {
            if (i <= dividerSnapAlgorithm.mLastSplitTarget.position || f <= f2) {
                if (Math.abs(f) < dividerSnapAlgorithm.mMinFlingVelocityPxPerSecond) {
                    return dividerSnapAlgorithm.snap(i, false);
                }
                if (f < 0.0f) {
                    for (int size = dividerSnapAlgorithm.mTargets.size() - 1; size >= 0; size--) {
                        DividerSnapAlgorithm.SnapTarget snapTarget3 = (DividerSnapAlgorithm.SnapTarget) dividerSnapAlgorithm.mTargets.get(size);
                        if (snapTarget3.position < i) {
                            return snapTarget3;
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < dividerSnapAlgorithm.mTargets.size(); i2++) {
                        DividerSnapAlgorithm.SnapTarget snapTarget4 = (DividerSnapAlgorithm.SnapTarget) dividerSnapAlgorithm.mTargets.get(i2);
                        if (snapTarget4.position > i) {
                            return snapTarget4;
                        }
                    }
                }
            }
            return snapTarget;
        }
        return snapTarget2;
    }

    public void flingDividerPosition(int i, int i2, int i3, Interpolator interpolator, final Runnable runnable) {
        if (i == i2) {
            if (runnable != null) {
                runnable.run();
            }
            this.mInteractionJankMonitor.end(52);
            return;
        }
        ValueAnimator valueAnimator = this.mDividerFlingAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofInt(i, i2).setDuration(i3);
        this.mDividerFlingAnimator = duration;
        duration.setInterpolator(interpolator);
        DividerView dividerView = this.mSplitWindowManager.mDividerView;
        boolean z = (dividerView != null && dividerView.mMoving) || (this.mSplitState.mState == 100);
        ValueAnimator valueAnimator2 = this.mDividerFlingAnimator;
        SplitLayout$$ExternalSyntheticLambda4 splitLayout$$ExternalSyntheticLambda4 = new SplitLayout$$ExternalSyntheticLambda4();
        splitLayout$$ExternalSyntheticLambda4.f$0 = this;
        splitLayout$$ExternalSyntheticLambda4.f$1 = z;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(splitLayout$$ExternalSyntheticLambda4);
        this.mDividerFlingAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                SplitLayout splitLayout = SplitLayout.this;
                splitLayout.mDividerFlingAnimator = null;
                StageCoordinator.this.notifySplitAnimationStatus(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                SplitLayout.this.mInteractionJankMonitor.end(52);
                SplitLayout splitLayout = SplitLayout.this;
                splitLayout.mDividerFlingAnimator = null;
                StageCoordinator.this.notifySplitAnimationStatus(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                StageCoordinator.this.notifySplitAnimationStatus(true);
            }
        });
        this.mDividerFlingAnimator.start();
    }

    public final void flingDividerToCenter(StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda7) {
        DividerSnapAlgorithm.SnapTarget snapTarget = this.mDividerSnapAlgorithm.mMiddleTarget;
        int i = snapTarget.position;
        int i2 = this.mDividerPosition;
        Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
        SplitLayout$$ExternalSyntheticLambda10 splitLayout$$ExternalSyntheticLambda10 = new SplitLayout$$ExternalSyntheticLambda10();
        splitLayout$$ExternalSyntheticLambda10.f$0 = this;
        splitLayout$$ExternalSyntheticLambda10.f$1 = i;
        splitLayout$$ExternalSyntheticLambda10.f$2 = snapTarget;
        splitLayout$$ExternalSyntheticLambda10.f$3 = stageCoordinator$$ExternalSyntheticLambda7;
        VarHandle.storeStoreFence();
        flingDividerPosition(i2, i, 450, interpolator, splitLayout$$ExternalSyntheticLambda10);
    }

    public final void flingDividerToDismiss(int i, boolean z) {
        int i2 = z ? this.mDividerSnapAlgorithm.mDismissEndTarget.position : this.mDividerSnapAlgorithm.mDismissStartTarget.position;
        int i3 = this.mDividerPosition;
        Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
        SplitLayout$$ExternalSyntheticLambda0 splitLayout$$ExternalSyntheticLambda0 = new SplitLayout$$ExternalSyntheticLambda0();
        splitLayout$$ExternalSyntheticLambda0.f$0 = this;
        splitLayout$$ExternalSyntheticLambda0.f$1 = z;
        splitLayout$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        flingDividerPosition(i3, i2, 450, interpolator, splitLayout$$ExternalSyntheticLambda0);
    }

    public final void flingDividerToOtherSide(int i) {
        if (this.mDividerFlingAnimator != null) {
            return;
        }
        this.mSplitState.set(100);
        if (i == 3) {
            snapToTarget(this.mDividerPosition, this.mDividerSnapAlgorithm.mFirstSplitTarget, 500, Interpolators.EMPHASIZED);
        } else {
            if (i != 4) {
                return;
            }
            snapToTarget(this.mDividerPosition, this.mDividerSnapAlgorithm.mLastSplitTarget, 500, Interpolators.EMPHASIZED);
        }
    }

    public final Rect getBottomRightBounds() {
        return (Rect) this.mStageBounds.getLast();
    }

    public final Rect getDisplayStableInsets(Context context) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(context.getDisplayId());
        return displayLayout != null ? displayLayout.mStableInsets : ((WindowManager) context.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()).toRect();
    }

    public final SurfaceControl getDividerLeash() {
        SplitWindowManager splitWindowManager = this.mSplitWindowManager;
        if (splitWindowManager == null) {
            return null;
        }
        return splitWindowManager.mLeash;
    }

    public final float getDividerPositionAsFraction() {
        float f;
        int iHeight;
        if (this.mIsLeftRightSplit) {
            f = (getTopLeftBounds().right + getBottomRightBounds().left) / 2.0f;
            iHeight = this.mRootBounds.width();
        } else {
            f = (getTopLeftBounds().bottom + getBottomRightBounds().top) / 2.0f;
            iHeight = this.mRootBounds.height();
        }
        return Math.min(1.0f, Math.max(0.0f, f / iHeight));
    }

    public final Rect getTopLeftBounds() {
        return (Rect) this.mStageBounds.getFirst();
    }

    public final Rect getTopLeftContentBounds() {
        return (Rect) this.mContentBounds.getFirst();
    }

    public final void initDividerPosition(Rect rect, boolean z) {
        Integer numValueOf;
        SplitState splitState = this.mSplitState;
        int iWidth = (int) ((this.mIsLeftRightSplit ? this.mRootBounds.width() : this.mRootBounds.height()) * (this.mDividerPosition / (z ? rect.width() : rect.height())));
        int i = splitState.mState;
        ArrayList arrayList = this.mDividerSnapAlgorithm.mTargets;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                numValueOf = null;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            DividerSnapAlgorithm.SnapTarget snapTarget = (DividerSnapAlgorithm.SnapTarget) obj;
            if (snapTarget.snapPosition == i) {
                numValueOf = Integer.valueOf(snapTarget.position);
                break;
            }
        }
        if (numValueOf != null) {
            iWidth = numValueOf.intValue();
        }
        DividerSnapAlgorithm dividerSnapAlgorithm = this.mDividerSnapAlgorithm;
        DividerSnapAlgorithm.SnapTarget snapTargetSnap = dividerSnapAlgorithm.snap(iWidth, false);
        if (snapTargetSnap == dividerSnapAlgorithm.mDismissStartTarget) {
            snapTargetSnap = dividerSnapAlgorithm.mFirstSplitTarget;
        } else if (snapTargetSnap == dividerSnapAlgorithm.mDismissEndTarget) {
            snapTargetSnap = dividerSnapAlgorithm.mLastSplitTarget;
        }
        int i3 = snapTargetSnap.position;
        this.mDividerPosition = i3;
        updateBounds(i3);
        splitState.set(snapTargetSnap.snapPosition);
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public final void insetsChanged(InsetsState insetsState) {
        Insets insetsCalculateVisibleInsets;
        this.mInsetsState.set(insetsState);
        if (this.mInitialized) {
            SplitStatusBarHider splitStatusBarHider = this.mStatusBarHider;
            Rect rect = this.mRootBounds;
            splitStatusBarHider.getClass();
            splitStatusBarHider.statusBarHeight = insetsState.calculateInsets(rect, rect, WindowInsets.Type.statusBars(), true).top;
            if (this.mFreezeDividerWindow) {
                return;
            }
            int iSourceSize = insetsState.sourceSize() - 1;
            while (true) {
                if (iSourceSize < 0) {
                    insetsCalculateVisibleInsets = Insets.NONE;
                    break;
                }
                InsetsSource insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
                if (insetsSourceSourceAt.getType() == WindowInsets.Type.navigationBars() && insetsSourceSourceAt.hasFlags(2)) {
                    Rect rect2 = this.mRootBounds;
                    insetsCalculateVisibleInsets = insetsSourceSourceAt.calculateVisibleInsets(rect2, rect2);
                    break;
                }
                iSourceSize--;
            }
            if (!this.mPinnedTaskbarInsets.equals(insetsCalculateVisibleInsets)) {
                this.mPinnedTaskbarInsets = insetsCalculateVisibleInsets;
                updateLayouts();
                DividerSnapAlgorithm.SnapTarget snapTargetFindSnapTarget = findSnapTarget(0.0f, this.mDividerPosition);
                int i = snapTargetFindSnapTarget.position;
                int i2 = this.mDividerPosition;
                if (i != i2) {
                    snapToTarget(i2, snapTargetFindSnapTarget, 300, InsetsController.RESIZE_INTERPOLATOR);
                }
            }
            DividerView dividerView = this.mSplitWindowManager.mDividerView;
            if (dividerView != null) {
                dividerView.onInsetsChanged(insetsState, true);
            }
        }
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public final void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
        if (this.mInsetsState.equals(insetsState)) {
            return;
        }
        insetsChanged(insetsState);
    }

    public final ValueAnimator moveSurface(SurfaceControl.Transaction transaction, StageTaskListener stageTaskListener, Rect rect, Rect rect2, float f, float f2, boolean z, boolean z2, boolean z3) {
        SplitState splitState = this.mSplitState;
        boolean z4 = stageTaskListener != null;
        SurfaceControl dividerLeash = z4 ? stageTaskListener.mRootLeash : getDividerLeash();
        ActivityManager.RunningTaskInfo runningTaskInfo = z4 ? stageTaskListener.mRootTaskInfo : null;
        SplitDecorManager splitDecorManager = z4 ? stageTaskListener.mSplitDecorManager : null;
        SurfaceControl surfaceControl = z4 ? stageTaskListener.mDimLayer : null;
        boolean z5 = splitState.mSplitSpec.mDisplayBounds.contains(rect) && !splitState.mSplitSpec.mDisplayBounds.contains(rect2);
        boolean z6 = !splitState.mSplitSpec.mDisplayBounds.contains(rect) && splitState.mSplitSpec.mDisplayBounds.contains(rect2);
        Rect rect3 = new Rect(rect);
        Rect rect4 = new Rect(rect2);
        float f3 = rect4.left - rect3.left;
        float f4 = rect4.top - rect3.top;
        float fWidth = rect4.width() - rect3.width();
        float fHeight = rect4.height() - rect3.height();
        float radius = this.mSplitWindowManager.mDividerView.getDisplay().getRoundedCorner(0) == null ? 0.0f : r5.getRadius();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        SplitLayout$$ExternalSyntheticLambda6 splitLayout$$ExternalSyntheticLambda6 = new SplitLayout$$ExternalSyntheticLambda6();
        splitLayout$$ExternalSyntheticLambda6.f$0 = this;
        splitLayout$$ExternalSyntheticLambda6.f$1 = dividerLeash;
        splitLayout$$ExternalSyntheticLambda6.f$2 = z;
        splitLayout$$ExternalSyntheticLambda6.f$3 = transaction;
        splitLayout$$ExternalSyntheticLambda6.f$4 = radius;
        splitLayout$$ExternalSyntheticLambda6.f$5 = rect3;
        splitLayout$$ExternalSyntheticLambda6.f$6 = f3;
        splitLayout$$ExternalSyntheticLambda6.f$7 = f4;
        splitLayout$$ExternalSyntheticLambda6.f$8 = fWidth;
        splitLayout$$ExternalSyntheticLambda6.f$9 = fHeight;
        splitLayout$$ExternalSyntheticLambda6.f$10 = z2;
        splitLayout$$ExternalSyntheticLambda6.f$11 = ((int) TypedValue.applyDimension(1, 14.0f, this.mContext.getResources().getDisplayMetrics())) * 2.0f;
        splitLayout$$ExternalSyntheticLambda6.f$14 = runningTaskInfo;
        splitLayout$$ExternalSyntheticLambda6.f$15 = f;
        splitLayout$$ExternalSyntheticLambda6.f$16 = f2;
        splitLayout$$ExternalSyntheticLambda6.f$17 = z3;
        splitLayout$$ExternalSyntheticLambda6.f$18 = splitDecorManager;
        splitLayout$$ExternalSyntheticLambda6.f$19 = surfaceControl;
        splitLayout$$ExternalSyntheticLambda6.f$20 = z5;
        splitLayout$$ExternalSyntheticLambda6.f$21 = z6;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splitLayout$$ExternalSyntheticLambda6);
        return valueAnimatorOfFloat;
    }

    public final void playSwapAnimation(SurfaceControl.Transaction transaction, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, final StageCoordinator$$ExternalSyntheticLambda11 stageCoordinator$$ExternalSyntheticLambda11) {
        final Rect displayStableInsets = getDisplayStableInsets(this.mContext);
        boolean z = this.mIsLeftRightSplit;
        displayStableInsets.set(z ? displayStableInsets.left : 0, z ? 0 : displayStableInsets.top, z ? displayStableInsets.right : 0, z ? 0 : displayStableInsets.bottom);
        boolean z2 = (displayStableInsets.left == 0 && displayStableInsets.top == 0 && displayStableInsets.right == 0 && displayStableInsets.bottom == 0) ? false : true;
        int i = this.mIsLeftRightSplit ? getTopLeftBounds().left : getTopLeftBounds().top;
        DividerSnapAlgorithm dividerSnapAlgorithm = this.mDividerSnapAlgorithm;
        DividerSnapAlgorithm.SnapTarget snapTargetSnap = dividerSnapAlgorithm.snap(i + (this.mIsLeftRightSplit ? getBottomRightBounds().width() : getBottomRightBounds().height()), false);
        if (snapTargetSnap == dividerSnapAlgorithm.mDismissStartTarget) {
            snapTargetSnap = dividerSnapAlgorithm.mFirstSplitTarget;
        } else if (snapTargetSnap == dividerSnapAlgorithm.mDismissEndTarget) {
            snapTargetSnap = dividerSnapAlgorithm.mLastSplitTarget;
        }
        final int i2 = snapTargetSnap.position;
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        updateBounds(i2, rect2, rect, rect3, false);
        Rect rect4 = this.mRootBounds;
        rect.offset(-rect4.left, -rect4.top);
        Rect rect5 = this.mRootBounds;
        rect2.offset(-rect5.left, -rect5.top);
        Rect rect6 = this.mRootBounds;
        rect3.offset(-rect6.left, -rect6.top);
        Rect topLeftBounds = getTopLeftBounds();
        Rect rect7 = this.mRootBounds;
        topLeftBounds.offset(-rect7.left, -rect7.top);
        ValueAnimator valueAnimatorMoveSurface = moveSurface(transaction, stageTaskListener, topLeftBounds, rect, -displayStableInsets.left, -displayStableInsets.top, true, true, z2);
        Rect bottomRightBounds = getBottomRightBounds();
        Rect rect8 = this.mRootBounds;
        bottomRightBounds.offset(-rect8.left, -rect8.top);
        ValueAnimator valueAnimatorMoveSurface2 = moveSurface(transaction, stageTaskListener2, bottomRightBounds, rect2, displayStableInsets.left, displayStableInsets.top, true, false, z2);
        Rect rect9 = new Rect(this.mDividerBounds);
        Rect rect10 = this.mRootBounds;
        rect9.offset(-rect10.left, -rect10.top);
        ValueAnimator valueAnimatorMoveSurface3 = moveSurface(transaction, null, rect9, rect3, 0.0f, 0.0f, false, false, false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.mSwapAnimator = animatorSet;
        animatorSet.playTogether(valueAnimatorMoveSurface, valueAnimatorMoveSurface2, valueAnimatorMoveSurface3);
        this.mSwapAnimator.setDuration(500L);
        this.mSwapAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                SplitLayout.this.mInteractionJankMonitor.cancel(82);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SplitLayout splitLayout = SplitLayout.this;
                int i3 = i2;
                splitLayout.mDividerPosition = i3;
                splitLayout.updateBounds(i3);
                stageCoordinator$$ExternalSyntheticLambda11.accept(displayStableInsets);
                SplitLayout.this.mInteractionJankMonitor.end(82);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                SplitLayout splitLayout = SplitLayout.this;
                InteractionJankMonitor interactionJankMonitor = splitLayout.mInteractionJankMonitor;
                SurfaceControl dividerLeash = splitLayout.getDividerLeash();
                SplitLayout splitLayout2 = SplitLayout.this;
                interactionJankMonitor.begin(dividerLeash, splitLayout2.mContext, splitLayout2.mHandler, 82);
            }
        });
        this.mSwapAnimator.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void populateTouchZones() {
        /*
            r6 = this;
            com.android.wm.shell.common.split.SplitState r0 = r6.mSplitState
            java.util.List r1 = r6.mOffscreenTouchZones
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Ld
            r6.removeTouchZones()
        Ld:
            int r1 = r0.mState
            int r2 = r6.calculateCurrentSnapPosition()
            if (r1 == r2) goto L36
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SplitState is "
            r2.<init>(r3)
            int r0 = r0.mState
            r2.append(r0)
            java.lang.String r0 = ", expected "
            r2.append(r0)
            int r0 = r6.calculateCurrentSnapPosition()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "SplitLayout"
            android.util.Log.wtf(r2, r0)
        L36:
            r0 = 3
            r2 = 0
            r3 = 1
            if (r1 == r0) goto L5c
            r0 = 4
            if (r1 == r0) goto L45
            r0 = 6
            if (r1 == r0) goto L5c
            r0 = 7
            if (r1 == r0) goto L45
            goto L72
        L45:
            java.util.List r0 = r6.mOffscreenTouchZones
            com.android.wm.shell.common.split.OffscreenTouchZone r4 = new com.android.wm.shell.common.split.OffscreenTouchZone
            com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda1 r5 = new com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda1
            r5.<init>(r2)
            r5.f$0 = r6
            r5.f$1 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.<init>(r5, r3)
            r0.add(r4)
            goto L72
        L5c:
            java.util.List r0 = r6.mOffscreenTouchZones
            com.android.wm.shell.common.split.OffscreenTouchZone r4 = new com.android.wm.shell.common.split.OffscreenTouchZone
            com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda1 r5 = new com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda1
            r5.<init>(r3)
            r5.f$0 = r6
            r5.f$1 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.<init>(r5, r2)
            r0.add(r4)
        L72:
            java.util.List r0 = r6.mOffscreenTouchZones
            com.android.wm.shell.splitscreen.StageCoordinator$1 r6 = r6.mParentContainerCallbacks
            java.util.Objects.requireNonNull(r6)
            com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda3 r1 = new com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda3
            r1.<init>()
            r1.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.forEach(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.SplitLayout.populateTouchZones():void");
    }

    public final void release(SurfaceControl.Transaction transaction) {
        if (this.mInitialized) {
            this.mInitialized = false;
            this.mSplitWindowManager.release(transaction);
            removeTouchZones();
            DisplayImeController displayImeController = this.mDisplayImeController;
            ImePositionProcessor imePositionProcessor = this.mImePositionProcessor;
            synchronized (displayImeController.mPositionProcessors) {
                displayImeController.mPositionProcessors.remove(imePositionProcessor);
            }
            this.mImePositionProcessor.reset();
            ValueAnimator valueAnimator = this.mDividerFlingAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            resetDividerPosition();
        }
    }

    public final void removeTouchZones() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        List list = this.mOffscreenTouchZones;
        SplitLayout$$ExternalSyntheticLambda5 splitLayout$$ExternalSyntheticLambda5 = new SplitLayout$$ExternalSyntheticLambda5();
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(splitLayout$$ExternalSyntheticLambda5);
        transaction.apply();
        this.mOffscreenTouchZones.clear();
    }

    public final void resetDividerPosition() {
        int i = this.mDividerSnapAlgorithm.mMiddleTarget.position;
        this.mDividerPosition = i;
        updateBounds(i);
        this.mWinToken1 = null;
        this.mWinToken2 = null;
        getTopLeftContentBounds().setEmpty();
        ((Rect) this.mContentBounds.getLast()).setEmpty();
    }

    public final void setDivideRatio(int i) {
        DividerSnapAlgorithm.SnapTarget snapTarget;
        ArrayList arrayList = this.mDividerSnapAlgorithm.mTargets;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                snapTarget = null;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            snapTarget = (DividerSnapAlgorithm.SnapTarget) obj;
            if (snapTarget.snapPosition == i) {
                break;
            }
        }
        setDividerPosition(snapTarget != null ? snapTarget.position : this.mDividerSnapAlgorithm.mMiddleTarget.position, false);
    }

    public final void setDividerAtBorder(boolean z) {
        setDividerPosition(z ? this.mDividerSnapAlgorithm.mDismissStartTarget.position : this.mDividerSnapAlgorithm.mDismissEndTarget.position, false);
    }

    public final void setDividerPosition(int i, boolean z) {
        this.mDividerPosition = i;
        updateBounds(i);
        if (z) {
            this.mSplitLayoutHandler.onLayoutSizeChanged(this);
        }
    }

    public final void setTaskBounds(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect) {
        windowContainerTransaction.setBounds(runningTaskInfo.token, rect);
        WindowContainerToken windowContainerToken = runningTaskInfo.token;
        this.mTempRect.set(rect);
        this.mTempRect.inset(getDisplayStableInsets(this.mContext));
        windowContainerTransaction.setSmallestScreenWidthDp(windowContainerToken, (int) (Math.min(this.mTempRect.width(), this.mTempRect.height()) / this.mContext.getResources().getDisplayMetrics().density));
        WindowContainerToken windowContainerToken2 = runningTaskInfo.token;
        Configuration configuration = runningTaskInfo.configuration;
        windowContainerTransaction.setScreenSizeDp(windowContainerToken2, configuration.screenWidthDp, configuration.screenHeightDp);
    }

    public final void snapToTarget(int i, DividerSnapAlgorithm.SnapTarget snapTarget, int i2, Interpolator interpolator) {
        int i3 = snapTarget.snapPosition;
        if (i3 == 11) {
            int i4 = snapTarget.position;
            SplitLayout$$ExternalSyntheticLambda7 splitLayout$$ExternalSyntheticLambda7 = new SplitLayout$$ExternalSyntheticLambda7(0);
            splitLayout$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            flingDividerPosition(i, i4, i2, interpolator, splitLayout$$ExternalSyntheticLambda7);
            return;
        }
        if (i3 == 12) {
            int i5 = snapTarget.position;
            SplitLayout$$ExternalSyntheticLambda7 splitLayout$$ExternalSyntheticLambda72 = new SplitLayout$$ExternalSyntheticLambda7(1);
            splitLayout$$ExternalSyntheticLambda72.f$0 = this;
            VarHandle.storeStoreFence();
            flingDividerPosition(i, i5, i2, interpolator, splitLayout$$ExternalSyntheticLambda72);
            return;
        }
        int i6 = snapTarget.position;
        SplitLayout$$ExternalSyntheticLambda9 splitLayout$$ExternalSyntheticLambda9 = new SplitLayout$$ExternalSyntheticLambda9();
        splitLayout$$ExternalSyntheticLambda9.f$0 = this;
        splitLayout$$ExternalSyntheticLambda9.f$1 = snapTarget;
        VarHandle.storeStoreFence();
        flingDividerPosition(i, i6, i2, interpolator, splitLayout$$ExternalSyntheticLambda9);
    }

    public final void update(SurfaceControl.Transaction transaction, boolean z) {
        ImePositionProcessor imePositionProcessor = this.mImePositionProcessor;
        DesktopState desktopState = this.mDesktopState;
        SplitWindowManager splitWindowManager = this.mSplitWindowManager;
        boolean z2 = this.mInitialized;
        if (z2) {
            splitWindowManager.release(transaction);
            if (z) {
                imePositionProcessor.reset();
            }
            splitWindowManager.init(this, this.mInsetsState, true, desktopState);
            populateTouchZones();
            this.mSplitLayoutHandler.onLayoutPositionChanging(this);
            return;
        }
        if (z2) {
            return;
        }
        this.mInitialized = true;
        splitWindowManager.init(this, this.mInsetsState, false, desktopState);
        populateTouchZones();
        this.mDisplayImeController.addPositionProcessor(imePositionProcessor);
    }

    public final void updateBounds(int i) {
        updateBounds(i, getTopLeftBounds(), getBottomRightBounds(), this.mDividerBounds, true);
    }

    public final boolean updateConfiguration(int i, Configuration configuration) {
        int rotation = configuration.windowConfiguration.getRotation();
        Rect bounds = configuration.windowConfiguration.getBounds();
        int i2 = configuration.orientation;
        int i3 = configuration.densityDpi;
        int i4 = configuration.uiMode;
        boolean z = this.mIsLeftRightSplit;
        if (this.mOrientation == i2 && this.mRotation == rotation && this.mDensity == i3 && this.mUiMode == i4 && this.mRootBounds.equals(bounds)) {
            return false;
        }
        this.mContext = this.mContext.createConfigurationContext(configuration);
        this.mSplitWindowManager.setConfiguration(configuration);
        this.mOrientation = i2;
        this.mTempRect.set(this.mRootBounds);
        this.mRootBounds.set(bounds);
        this.mRotation = rotation;
        this.mDensity = i3;
        this.mUiMode = i4;
        this.mIsLargeScreen = configuration.smallestScreenWidthDp >= 600;
        boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(i, configuration, this.mAllowLeftRightSplitInPortrait);
        this.mIsLeftRightSplit = zIsLeftRightSplit;
        SplitStatusBarHider splitStatusBarHider = this.mStatusBarHider;
        splitStatusBarHider.updateStatusBarBehavior(splitStatusBarHider.currentSplitState, zIsLeftRightSplit, splitStatusBarHider.isSplitVisible);
        updateLayouts();
        updateDividerConfig(this.mContext);
        initDividerPosition(this.mTempRect, z);
        updateInvisibleRect();
        return true;
    }

    public final void updateDividerBounds(int i, boolean z) {
        updateBounds(i);
        StageCoordinator stageCoordinator = this.mSplitLayoutHandler;
        Point point = this.mSurfaceEffectPolicy.mRetreatingSideParallax;
        int i2 = point.x;
        int i3 = point.y;
        TransactionPool transactionPool = stageCoordinator.mTransactionPool;
        SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
        transactionAcquire.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        stageCoordinator.updateSurfaceBounds(this, transactionAcquire, z);
        Rect rect = stageCoordinator.mTempRect1;
        if (stageCoordinator.mSideStagePosition == 0) {
            rect.set(stageCoordinator.mSplitLayout.getBottomRightBounds());
        } else {
            rect.set(stageCoordinator.mSplitLayout.getTopLeftBounds());
        }
        Rect rect2 = stageCoordinator.mTempRect2;
        if (stageCoordinator.mSideStagePosition == 0) {
            rect2.set(stageCoordinator.mSplitLayout.getTopLeftBounds());
        } else {
            rect2.set(stageCoordinator.mSplitLayout.getBottomRightBounds());
        }
        SplitLayout splitLayout = stageCoordinator.mSplitLayout;
        splitLayout.getClass();
        Rect rect3 = new Rect(splitLayout.mRootBounds);
        stageCoordinator.mMainStage.onResizing(stageCoordinator.mTempRect1, stageCoordinator.mTempRect2, rect3, transactionAcquire, i2, i3, stageCoordinator.mShowDecorImmediately);
        stageCoordinator.mSideStage.onResizing(stageCoordinator.mTempRect2, stageCoordinator.mTempRect1, rect3, transactionAcquire, i2, i3, stageCoordinator.mShowDecorImmediately);
        transactionAcquire.apply();
        transactionPool.release(transactionAcquire);
    }

    public final void updateDividerConfig(Context context) {
        Resources resources = context.getResources();
        Display display = context.getDisplay();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.floating_toolbar_menu_image_button_vertical_padding);
        RoundedCorner roundedCorner = display.getRoundedCorner(0);
        int iMax = roundedCorner != null ? Math.max(0, roundedCorner.getRadius()) : 0;
        RoundedCorner roundedCorner2 = display.getRoundedCorner(1);
        if (roundedCorner2 != null) {
            iMax = Math.max(iMax, roundedCorner2.getRadius());
        }
        RoundedCorner roundedCorner3 = display.getRoundedCorner(2);
        if (roundedCorner3 != null) {
            iMax = Math.max(iMax, roundedCorner3.getRadius());
        }
        RoundedCorner roundedCorner4 = display.getRoundedCorner(3);
        if (roundedCorner4 != null) {
            iMax = Math.max(iMax, roundedCorner4.getRadius());
        }
        this.mDividerInsets = Math.max(dimensionPixelSize, iMax);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.split_divider_bar_width);
        this.mDividerSize = dimensionPixelSize2;
        this.mDividerWindowWidth = (this.mDividerInsets * 2) + dimensionPixelSize2;
    }

    public final void updateInvisibleRect() {
        Rect rect = this.mInvisibleBounds;
        Rect rect2 = this.mRootBounds;
        int i = rect2.left;
        int i2 = rect2.top;
        boolean z = this.mIsLeftRightSplit;
        int i3 = rect2.right;
        if (z) {
            i3 /= 2;
        }
        int i4 = rect2.bottom;
        if (!z) {
            i4 /= 2;
        }
        rect.set(i, i2, i3, i4);
        Rect rect3 = this.mInvisibleBounds;
        boolean z2 = this.mIsLeftRightSplit;
        rect3.offset(z2 ? this.mRootBounds.right : 0, z2 ? 0 : this.mRootBounds.bottom);
    }

    public final void updateLayouts() {
        int i;
        SplitState splitState = this.mSplitState;
        Rect rect = this.mRootBounds;
        int i2 = this.mDividerSize;
        boolean z = this.mIsLeftRightSplit;
        Rect rect2 = this.mPinnedTaskbarInsets.toRect();
        splitState.getClass();
        SplitSpec splitSpec = new SplitSpec();
        splitSpec.mLayouts = new HashMap();
        splitSpec.mIsLeftRightSplit = z;
        splitSpec.mDisplayBounds = new Rect(rect);
        RectF rectF = new RectF(rect);
        splitSpec.mUsableArea = rectF;
        float f = rectF.left + rect2.left;
        rectF.left = f;
        float f2 = rectF.top + rect2.top;
        rectF.top = f2;
        float f3 = rectF.right - rect2.right;
        rectF.right = f3;
        float f4 = rectF.bottom - rect2.bottom;
        rectF.bottom = f4;
        splitSpec.mHalfDiv = i2 / 2.0f;
        if (!z) {
            f = f2;
        }
        if (!z) {
            f3 = f4;
        }
        float f5 = f3 - f;
        float f6 = f5 * 0.1f;
        float f7 = f + f6;
        splitSpec.createAppLayout(f7, 4);
        float f8 = f5 * 0.33f;
        float f9 = f + f8;
        splitSpec.createAppLayout(f9, 0);
        splitSpec.createAppLayout((0.5f * f5) + f, 1);
        splitSpec.createAppLayout((0.66999996f * f5) + f, 2);
        float f10 = f5 * 0.9f;
        splitSpec.createAppLayout(f + f10, 3);
        float f11 = f10 / 2.0f;
        splitSpec.createAppLayout(7, f7, f3 - f11);
        splitSpec.createAppLayout(5, f9, f3 - f8);
        splitSpec.createAppLayout(6, f + f11, f3 - f6);
        VarHandle.storeStoreFence();
        splitState.mSplitSpec = splitSpec;
        Rect displayStableInsets = getDisplayStableInsets(this.mContext);
        if (!this.mIsLeftRightSplit) {
            int iMax = Math.max(displayStableInsets.top, displayStableInsets.bottom);
            displayStableInsets.set(displayStableInsets.left, iMax, displayStableInsets.right, iMax);
        }
        Resources resources = this.mContext.getResources();
        int iWidth = this.mRootBounds.width();
        int iHeight = this.mRootBounds.height();
        int i3 = this.mDividerSize;
        boolean z2 = this.mIsLeftRightSplit;
        Rect rect3 = this.mPinnedTaskbarInsets.toRect();
        char c = this.mIsLeftRightSplit ? (char) 1 : (char) 2;
        int displayId = this.mContext.getDisplay().getDisplayId();
        DividerSnapAlgorithm dividerSnapAlgorithm = new DividerSnapAlgorithm();
        ArrayList arrayList = new ArrayList();
        dividerSnapAlgorithm.mTargets = arrayList;
        Rect rect4 = new Rect();
        dividerSnapAlgorithm.mInsets = rect4;
        Rect rect5 = new Rect();
        dividerSnapAlgorithm.mMinFlingVelocityPxPerSecond = resources.getDisplayMetrics().density * 400.0f;
        dividerSnapAlgorithm.mMinDismissVelocityPxPerSecond = resources.getDisplayMetrics().density * 600.0f;
        dividerSnapAlgorithm.mDividerSize = i3;
        dividerSnapAlgorithm.mDisplayWidth = iWidth;
        dividerSnapAlgorithm.mDisplayHeight = iHeight;
        dividerSnapAlgorithm.mIsLeftRightSplit = z2;
        rect4.set(displayStableInsets);
        rect5.set(rect3);
        if (!DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT.isTrue() || displayId == 0) {
            dividerSnapAlgorithm.mSnapMode = 5;
        } else {
            dividerSnapAlgorithm.mSnapMode = resources.getInteger(R.integer.config_dreamsBatteryLevelMinimumWhenPowered);
        }
        dividerSnapAlgorithm.mFreeSnapMode = resources.getBoolean(R.bool.config_dozePulsePickup);
        float fraction = resources.getFraction(R.fraction.docked_stack_divider_fixed_ratio, 1, 1);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.disabled_alpha_device_default);
        boolean z3 = resources.getBoolean(R.bool.config_guestUserAllowEphemeralStateChange);
        boolean z4 = resources.getConfiguration().smallestScreenWidthDp < 600 || resources.getIntArray(R.array.config_healthConnectRestoreKnownSigners).length != 0;
        dividerSnapAlgorithm.mAllowOffscreenRatios = z4;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.timepicker_ampm_horizontal_padding);
        arrayList.clear();
        int i4 = z2 ? iWidth : iHeight;
        arrayList.add(new DividerSnapAlgorithm.SnapTarget(-i3, 11, 0.35f));
        int i5 = dividerSnapAlgorithm.mSnapMode;
        if (i5 == 0) {
            int i6 = z2 ? rect4.left : rect4.top;
            int i7 = z2 ? iWidth - rect4.right : iHeight - rect4.bottom;
            int iFloor = (int) Math.floor(((z2 ? iHeight - rect4.bottom : iWidth - rect4.right) - (z2 ? rect4.top : rect4.left)) * 0.5625f);
            int i8 = i6 + iFloor;
            int i9 = (i7 - iFloor) - i3;
            boolean z5 = iFloor >= dimensionPixelSize;
            List snapTargetLayout = SplitSpec.getSnapTargetLayout(0, z4, z5);
            if (z5) {
                dividerSnapAlgorithm.addNonDismissingTargets(List.of(Integer.valueOf(i8), Integer.valueOf(dividerSnapAlgorithm.getMiddleTargetPos()), Integer.valueOf(i9)), snapTargetLayout);
            } else {
                dividerSnapAlgorithm.addNonDismissingTargets(List.of(Integer.valueOf(dividerSnapAlgorithm.getMiddleTargetPos())), snapTargetLayout);
            }
        } else if (i5 == 1) {
            int i10 = z2 ? rect4.left : rect4.top;
            int i11 = z2 ? iWidth - rect4.right : iHeight - rect4.bottom;
            int iMax2 = ((int) ((i11 - i10) * fraction)) - (i3 / 2);
            if (z3) {
                iMax2 = Math.max(iMax2, dimensionPixelSize);
            }
            int i12 = i10 + iMax2;
            int i13 = (i11 - iMax2) - i3;
            boolean z6 = iMax2 >= dimensionPixelSize;
            List snapTargetLayout2 = SplitSpec.getSnapTargetLayout(1, z4, z6);
            if (z6) {
                dividerSnapAlgorithm.addNonDismissingTargets(List.of(Integer.valueOf(i12), Integer.valueOf(dividerSnapAlgorithm.getMiddleTargetPos()), Integer.valueOf(i13)), snapTargetLayout2);
            } else {
                dividerSnapAlgorithm.addNonDismissingTargets(List.of(Integer.valueOf(dividerSnapAlgorithm.getMiddleTargetPos())), snapTargetLayout2);
            }
        } else if (i5 == 2) {
            arrayList.add(new DividerSnapAlgorithm.SnapTarget(dividerSnapAlgorithm.getMiddleTargetPos(), 1));
        } else if (i5 == 3) {
            int i14 = dimensionPixelSize2 + rect4.top;
            if (z2 && c == 1) {
                i14 += rect4.left;
            }
            arrayList.add(new DividerSnapAlgorithm.SnapTarget(i14, 13));
        } else if (i5 == 5) {
            int i15 = z2 ? rect4.left : rect4.top;
            int i16 = z2 ? iWidth - rect4.right : iHeight - rect4.bottom;
            int i17 = z2 ? rect5.left : rect5.top;
            int i18 = z2 ? rect5.right : rect5.bottom;
            if (z4) {
                int asInt = ((int) (i4 * 0.1f)) + IntStream.of(z2 ? rect4.left : rect4.top, z2 ? rect4.right : rect4.bottom, i17, i18).max().getAsInt();
                int i19 = i3 / 2;
                int i20 = asInt - i19;
                int iMax3 = Math.max(((int) ((i16 - i15) * 0.33f)) - i19, dimensionPixelSize);
                dividerSnapAlgorithm.addNonDismissingTargets(List.of(Integer.valueOf(i20), Integer.valueOf(i15 + iMax3), Integer.valueOf(dividerSnapAlgorithm.getMiddleTargetPos()), Integer.valueOf((i16 - iMax3) - i3), Integer.valueOf((i4 - i20) - i3)), SplitSpec.getSnapTargetLayout(5, z4, true));
            } else {
                int iMax4 = Math.max(((int) ((i16 - i15) * 0.33f)) - (i3 / 2), dimensionPixelSize);
                dividerSnapAlgorithm.addNonDismissingTargets(List.of(Integer.valueOf(i15 + iMax4), Integer.valueOf(dividerSnapAlgorithm.getMiddleTargetPos()), Integer.valueOf((i16 - iMax4) - i3)), SplitSpec.getSnapTargetLayout(5, z4, true));
            }
        }
        arrayList.add(new DividerSnapAlgorithm.SnapTarget(i4, 12, 0.35f));
        DividerSnapAlgorithm.SnapTarget snapTarget = (DividerSnapAlgorithm.SnapTarget) arrayList.get(arrayList.size() / 2);
        dividerSnapAlgorithm.mMiddleTarget = snapTarget;
        snapTarget.getClass();
        dividerSnapAlgorithm.mDismissStartTarget = (DividerSnapAlgorithm.SnapTarget) arrayList.get(0);
        dividerSnapAlgorithm.mFirstSplitTarget = (DividerSnapAlgorithm.SnapTarget) arrayList.get(1);
        int size = arrayList.size();
        int size2 = SplitSpec.ONE_TARGET.size();
        List list = SplitSpec.DISMISS_TARGETS;
        if (size == list.size() + size2) {
            dividerSnapAlgorithm.mSecondLastSplitTarget = null;
            dividerSnapAlgorithm.mSecondSplitTarget = null;
        } else {
            if (arrayList.size() != list.size() + SplitSpec.THREE_TARGETS_ONSCREEN.size()) {
                i = 2;
                dividerSnapAlgorithm.mSecondSplitTarget = (DividerSnapAlgorithm.SnapTarget) arrayList.get(2);
                dividerSnapAlgorithm.mSecondLastSplitTarget = (DividerSnapAlgorithm.SnapTarget) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList, 3);
                dividerSnapAlgorithm.mLastSplitTarget = (DividerSnapAlgorithm.SnapTarget) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList, i);
                dividerSnapAlgorithm.mDismissEndTarget = (DividerSnapAlgorithm.SnapTarget) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList, 1);
                VarHandle.storeStoreFence();
                this.mDividerSnapAlgorithm = dividerSnapAlgorithm;
            }
            dividerSnapAlgorithm.mSecondLastSplitTarget = snapTarget;
            dividerSnapAlgorithm.mSecondSplitTarget = snapTarget;
        }
        i = 2;
        dividerSnapAlgorithm.mLastSplitTarget = (DividerSnapAlgorithm.SnapTarget) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList, i);
        dividerSnapAlgorithm.mDismissEndTarget = (DividerSnapAlgorithm.SnapTarget) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList, 1);
        VarHandle.storeStoreFence();
        this.mDividerSnapAlgorithm = dividerSnapAlgorithm;
    }

    public final void updateBounds(int i, Rect rect, Rect rect2, Rect rect3, boolean z) {
        int i2;
        float interpolation;
        float interpolation2;
        float interpolation3;
        float f;
        rect3.set(this.mRootBounds);
        rect.set(this.mRootBounds);
        rect2.set(this.mRootBounds);
        if (this.mIsLeftRightSplit) {
            Rect rect4 = this.mRootBounds;
            i2 = i + rect4.left;
            int i3 = i2 - this.mDividerInsets;
            rect3.left = i3;
            rect3.right = i3 + this.mDividerWindowWidth;
            rect.right = i2;
            int i4 = this.mDividerSize + i2;
            rect2.left = i4;
            DividerSnapAlgorithm dividerSnapAlgorithm = this.mDividerSnapAlgorithm;
            if (dividerSnapAlgorithm.mAllowOffscreenRatios && dividerSnapAlgorithm.mSnapMode == 5) {
                int i5 = dividerSnapAlgorithm.mFirstSplitTarget.position;
                int i6 = dividerSnapAlgorithm.mLastSplitTarget.position;
                int i7 = i6 - rect4.left;
                if (i2 <= i5) {
                    rect.left = i2 - i7;
                } else if (i2 >= i6) {
                    rect2.right = i4 + i7;
                }
            }
        } else {
            Rect rect5 = this.mRootBounds;
            i2 = i + rect5.top;
            int i8 = i2 - this.mDividerInsets;
            rect3.top = i8;
            rect3.bottom = i8 + this.mDividerWindowWidth;
            rect.bottom = i2;
            int i9 = this.mDividerSize + i2;
            rect2.top = i9;
            DividerSnapAlgorithm dividerSnapAlgorithm2 = this.mDividerSnapAlgorithm;
            if (dividerSnapAlgorithm2.mAllowOffscreenRatios && dividerSnapAlgorithm2.mSnapMode == 5) {
                int i10 = dividerSnapAlgorithm2.mFirstSplitTarget.position;
                int i11 = dividerSnapAlgorithm2.mLastSplitTarget.position;
                int i12 = i11 - rect5.top;
                if (i2 <= i10) {
                    rect.top = i2 - i12;
                } else if (i2 >= i11) {
                    rect2.bottom = i9 + i12;
                }
            }
        }
        DockedDividerUtils.sanitizeStackBounds(rect, true);
        boolean z2 = false;
        DockedDividerUtils.sanitizeStackBounds(rect2, false);
        if (z) {
            ResizingEffectPolicy resizingEffectPolicy = this.mSurfaceEffectPolicy;
            boolean z3 = this.mIsLeftRightSplit;
            DividerSnapAlgorithm dividerSnapAlgorithm3 = this.mDividerSnapAlgorithm;
            SplitState splitState = this.mSplitState;
            FlexHybridParallaxSpec flexHybridParallaxSpec = resizingEffectPolicy.mParallaxSpec;
            resizingEffectPolicy.mDimmingSide = -1;
            resizingEffectPolicy.mRetreatingSideParallax.set(0, 0);
            resizingEffectPolicy.mAdvancingSideParallax.set(0, 0);
            resizingEffectPolicy.mDimValue = 0.0f;
            SplitLayout splitLayout = resizingEffectPolicy.mSplitLayout;
            splitLayout.getClass();
            Rect rect6 = new Rect(splitLayout.mRootBounds);
            if (!z3 ? i2 < splitLayout.getTopLeftContentBounds().bottom : i2 < splitLayout.getTopLeftContentBounds().right) {
                z2 = true;
            }
            if (z2) {
                resizingEffectPolicy.mShrinkSide = z3 ? 1 : 2;
                resizingEffectPolicy.mRetreatingContent.set(splitLayout.getTopLeftContentBounds());
                resizingEffectPolicy.mRetreatingSurface.set(splitLayout.getTopLeftBounds());
                resizingEffectPolicy.mAdvancingContent.set((Rect) splitLayout.mContentBounds.getLast());
                resizingEffectPolicy.mAdvancingSurface.set(splitLayout.getBottomRightBounds());
            } else {
                resizingEffectPolicy.mShrinkSide = z3 ? 3 : 4;
                resizingEffectPolicy.mRetreatingContent.set((Rect) splitLayout.mContentBounds.getLast());
                resizingEffectPolicy.mRetreatingSurface.set(splitLayout.getBottomRightBounds());
                resizingEffectPolicy.mAdvancingContent.set(splitLayout.getTopLeftContentBounds());
                resizingEffectPolicy.mAdvancingSurface.set(splitLayout.getTopLeftBounds());
            }
            flexHybridParallaxSpec.getClass();
            boolean z4 = dividerSnapAlgorithm3.mAllowOffscreenRatios;
            int i13 = i2 < (z4 ? dividerSnapAlgorithm3.mSecondSplitTarget.position : dividerSnapAlgorithm3.mFirstSplitTarget.position) ? z3 ? 1 : 2 : i2 > (z4 ? dividerSnapAlgorithm3.mSecondLastSplitTarget.position : dividerSnapAlgorithm3.mLastSplitTarget.position) ? z3 ? 3 : 4 : -1;
            resizingEffectPolicy.mDimmingSide = i13;
            if (i13 != -1) {
                if (dividerSnapAlgorithm3.mAllowOffscreenRatios) {
                    int i14 = dividerSnapAlgorithm3.mDismissStartTarget.position;
                    int i15 = dividerSnapAlgorithm3.mFirstSplitTarget.position;
                    int i16 = dividerSnapAlgorithm3.mSecondSplitTarget.position;
                    int i17 = dividerSnapAlgorithm3.mSecondLastSplitTarget.position;
                    int i18 = dividerSnapAlgorithm3.mLastSplitTarget.position;
                    int i19 = dividerSnapAlgorithm3.mDismissEndTarget.position;
                    boolean z5 = false;
                    boolean z6 = i14 <= i2 && i2 < i15;
                    boolean z7 = i15 <= i2 && i2 < i16;
                    boolean z8 = i17 <= i2 && i2 < i18;
                    if (i18 <= i2 && i2 <= i19) {
                        z5 = true;
                    }
                    if (z6) {
                        interpolation2 = Interpolators.FAST_DIM_INTERPOLATOR.getInterpolation((i15 - i2) / (i15 - i14));
                    } else {
                        if (z7) {
                            interpolation3 = Interpolators.DIM_INTERPOLATOR.getInterpolation((i16 - i2) / (i16 - i15));
                        } else if (z8) {
                            interpolation3 = Interpolators.DIM_INTERPOLATOR.getInterpolation((i2 - i17) / (i18 - i17));
                        } else if (z5) {
                            interpolation2 = Interpolators.FAST_DIM_INTERPOLATOR.getInterpolation((i2 - i18) / (i19 - i18));
                        } else {
                            interpolation = 0.0f;
                        }
                        interpolation = interpolation3 * 0.32f;
                    }
                    interpolation = (interpolation2 * 0.68f) + 0.32f;
                } else {
                    if (i2 < dividerSnapAlgorithm3.mFirstSplitTarget.position) {
                        boolean z9 = dividerSnapAlgorithm3.mIsLeftRightSplit;
                        f = 1.0f - ((i2 - (z9 ? dividerSnapAlgorithm3.mInsets.left : dividerSnapAlgorithm3.mInsets.top)) / (r3 - (z9 ? dividerSnapAlgorithm3.mInsets.left : dividerSnapAlgorithm3.mInsets.top)));
                    } else {
                        f = i2 > dividerSnapAlgorithm3.mLastSplitTarget.position ? (i2 - r3) / ((dividerSnapAlgorithm3.mDismissEndTarget.position - r3) - dividerSnapAlgorithm3.mDividerSize) : 0.0f;
                    }
                    interpolation = Interpolators.DIM_INTERPOLATOR.getInterpolation(Math.max(0.0f, Math.min(f, 1.0f)));
                }
                resizingEffectPolicy.mDimValue = interpolation;
            }
            FlexHybridParallaxSpec flexHybridParallaxSpec2 = resizingEffectPolicy.mParallaxSpec;
            Point point = resizingEffectPolicy.mRetreatingSideParallax;
            Point point2 = resizingEffectPolicy.mAdvancingSideParallax;
            Rect rect7 = resizingEffectPolicy.mRetreatingSurface;
            Rect rect8 = resizingEffectPolicy.mRetreatingContent;
            Rect rect9 = resizingEffectPolicy.mAdvancingSurface;
            Rect rect10 = resizingEffectPolicy.mAdvancingContent;
            int i20 = resizingEffectPolicy.mDimmingSide;
            flexHybridParallaxSpec2.getClass();
            if (splitState.mState == 100) {
                if (z2) {
                    if (z3) {
                        point.x = (rect7.right - rect8.right) + (rect6.left - rect7.left);
                        return;
                    } else {
                        point.y = (rect7.bottom - rect8.bottom) + (rect6.top - rect7.top);
                        return;
                    }
                }
                if (z3) {
                    point2.x = rect10.left + (rect6.left - rect9.left) + (rect9.right - rect10.right);
                    return;
                } else {
                    point2.y = rect10.top + (rect6.top - rect9.top) + (rect9.bottom - rect10.bottom);
                    return;
                }
            }
            if (z2) {
                if (z3) {
                    point.x = ((rect7.right - rect8.right) / 2) + (rect6.left - rect7.left);
                    return;
                } else {
                    point.y = ((rect7.bottom - rect8.bottom) / 2) + (rect6.top - rect7.top);
                    return;
                }
            }
            if (z3) {
                point.x = -((rect7.left - rect8.left) / 2);
            } else {
                point.y = -((rect7.top - rect8.top) / 2);
            }
        }
    }
}
