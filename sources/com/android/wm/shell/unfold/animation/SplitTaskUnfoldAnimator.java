package com.android.wm.shell.unfold.animation;

import android.animation.RectEvaluator;
import android.animation.TypeEvaluator;
import android.app.TaskInfo;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Trace;
import android.util.SparseArray;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0;
import com.android.wm.shell.splitscreen.SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitTaskUnfoldAnimator implements UnfoldTaskAnimator, DisplayInsetsController.OnInsetsChangedListener, SplitScreen.SplitScreenListener, ConfigurationChangeListener {
    public static final TypeEvaluator RECT_EVALUATOR = new RectEvaluator(new Rect());
    public SparseArray mAnimationContextByTaskId;
    public Context mContext;
    public DisplayInsetsController mDisplayInsetsController;
    public ShellExecutor mExecutor;
    public InsetsSource mExpandedTaskbarInsetsSource;
    public Rect mMainStageBounds;
    public int mMainStagePosition;
    public Rect mRootStageBounds;
    public ShellController mShellController;
    public Rect mSideStageBounds;
    public int mSideStagePosition;
    public Lazy mSplitScreenController;
    public UnfoldBackgroundController mUnfoldBackgroundController;
    public float mWindowCornerRadiusPx;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationContext {
        public Rect mCurrentCropRect;
        public Rect mEndCropRect;
        public SurfaceControl mLeash;
        public int mStageType;
        public Rect mStartCropRect;
        public /* synthetic */ SplitTaskUnfoldAnimator this$0;

        public final void update() {
            int i;
            Insets insetsOf;
            int i2;
            SplitTaskUnfoldAnimator splitTaskUnfoldAnimator = this.this$0;
            this.mStartCropRect.set(this.mStageType == 0 ? splitTaskUnfoldAnimator.mMainStageBounds : splitTaskUnfoldAnimator.mSideStageBounds);
            InsetsSource insetsSource = splitTaskUnfoldAnimator.mExpandedTaskbarInsetsSource;
            int i3 = 0;
            boolean z = insetsSource != null;
            if (z) {
                Rect rect = this.mStartCropRect;
                rect.inset(insetsSource.calculateVisibleInsets(rect, rect));
            }
            this.mStartCropRect.offsetTo(0, 0);
            this.mEndCropRect.set(this.mStartCropRect);
            int iMax = (int) (Math.max(this.mEndCropRect.width(), this.mEndCropRect.height()) * 0.05f);
            if (((SplitScreenController) ((Optional) splitTaskUnfoldAnimator.mSplitScreenController.get()).get()).isLeftRightSplit()) {
                int i4 = z ? 0 : iMax;
                if ((this.mStageType == 0 ? splitTaskUnfoldAnimator.mMainStagePosition : splitTaskUnfoldAnimator.mSideStagePosition) == 0) {
                    i2 = 0;
                    i3 = iMax;
                } else {
                    i2 = iMax;
                }
                insetsOf = Insets.of(i3, iMax, i2, i4);
            } else {
                if ((this.mStageType == 0 ? splitTaskUnfoldAnimator.mMainStagePosition : splitTaskUnfoldAnimator.mSideStagePosition) == 0) {
                    i = 0;
                    i3 = iMax;
                } else {
                    i = z ? 0 : iMax;
                }
                insetsOf = Insets.of(iMax, i3, iMax, i);
            }
            this.mStartCropRect.inset(insetsOf);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void applyAnimationProgress(float f, SurfaceControl.Transaction transaction) {
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            AnimationContext animationContext = (AnimationContext) this.mAnimationContextByTaskId.valueAt(size);
            if (animationContext.mStageType != -1) {
                animationContext.mCurrentCropRect.set((Rect) RECT_EVALUATOR.evaluate(f, animationContext.mStartCropRect, animationContext.mEndCropRect));
                transaction.setWindowCrop(animationContext.mLeash, animationContext.mCurrentCropRect).setCornerRadius(animationContext.mLeash, this.mWindowCornerRadiusPx);
            }
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void clearTasks() {
        this.mAnimationContextByTaskId.clear();
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final boolean hasActiveTasks() {
        return this.mAnimationContextByTaskId.size() > 0;
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void init() {
        this.mDisplayInsetsController.addInsetsChangedListener(0, this);
        this.mShellController.addConfigurationChangeListener(this);
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public final void insetsChanged(InsetsState insetsState) {
        InsetsSource insetsSourceSourceAt;
        int iSourceSize = insetsState.sourceSize() - 1;
        while (true) {
            if (iSourceSize < 0) {
                insetsSourceSourceAt = null;
                break;
            }
            insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
            if (insetsSourceSourceAt.getType() == WindowInsets.Type.navigationBars() && insetsSourceSourceAt.hasFlags(2)) {
                break;
            } else {
                iSourceSize--;
            }
        }
        this.mExpandedTaskbarInsetsSource = insetsSourceSourceAt;
        updateContexts();
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final boolean isApplicableTask(TaskInfo taskInfo) {
        return taskInfo.hasParentTask() && taskInfo.isRunning && taskInfo.realActivity != null && taskInfo.getWindowingMode() == 6;
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onConfigurationChanged(Configuration configuration) {
        Trace.beginSection("SplitTaskUnfoldAnimator#onConfigurationChanged");
        this.mWindowCornerRadiusPx = ScreenDecorationsUtils.getWindowCornerRadius(this.mContext);
        Trace.endSection();
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public final void onSplitBoundsChanged(Rect rect, Rect rect2, Rect rect3) {
        this.mRootStageBounds.set(rect);
        this.mMainStageBounds.set(rect2);
        this.mSideStageBounds.set(rect3);
        updateContexts();
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public final void onSplitVisibilityChanged(boolean z) {
        this.mUnfoldBackgroundController.mSplitScreenVisible = z;
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public final void onStagePositionChanged(int i, int i2) {
        if (i == 0) {
            this.mMainStagePosition = i2;
        } else {
            this.mSideStagePosition = i2;
        }
        updateContexts();
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void onTaskAppeared(TaskInfo taskInfo, SurfaceControl surfaceControl) {
        AnimationContext animationContext = new AnimationContext();
        animationContext.this$0 = this;
        animationContext.mStartCropRect = new Rect();
        animationContext.mEndCropRect = new Rect();
        animationContext.mCurrentCropRect = new Rect();
        animationContext.mStageType = -1;
        animationContext.mLeash = surfaceControl;
        animationContext.update();
        VarHandle.storeStoreFence();
        this.mAnimationContextByTaskId.put(taskInfo.taskId, animationContext);
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public final void onTaskStageChanged(int i, int i2, boolean z) {
        AnimationContext animationContext = (AnimationContext) this.mAnimationContextByTaskId.get(i);
        if (animationContext != null) {
            animationContext.mStageType = i2;
            animationContext.update();
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void onTaskVanished(TaskInfo taskInfo) {
        this.mAnimationContextByTaskId.remove(taskInfo.taskId);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void prepareFinishTransaction(SurfaceControl.Transaction transaction) {
        UnfoldBackgroundController unfoldBackgroundController = this.mUnfoldBackgroundController;
        SurfaceControl surfaceControl = unfoldBackgroundController.mBackgroundLayer;
        if (surfaceControl == null) {
            return;
        }
        if (surfaceControl.isValid()) {
            transaction.remove(unfoldBackgroundController.mBackgroundLayer);
        }
        unfoldBackgroundController.mBackgroundLayer = null;
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void prepareStartTransaction(SurfaceControl.Transaction transaction) {
        this.mUnfoldBackgroundController.ensureBackground(transaction);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void resetAllSurfaces(SurfaceControl.Transaction transaction) {
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            AnimationContext animationContext = (AnimationContext) this.mAnimationContextByTaskId.valueAt(size);
            transaction.setWindowCrop(animationContext.mLeash, null).setCornerRadius(animationContext.mLeash, 0.0f);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void resetSurface(TaskInfo taskInfo, SurfaceControl.Transaction transaction) {
        AnimationContext animationContext = (AnimationContext) this.mAnimationContextByTaskId.get(taskInfo.taskId);
        if (animationContext != null) {
            transaction.setWindowCrop(animationContext.mLeash, null).setCornerRadius(animationContext.mLeash, 0.0f);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void start() {
        SplitScreenController.SplitScreenImpl splitScreenImpl = ((SplitScreenController) ((Optional) this.mSplitScreenController.get()).get()).mImpl;
        ShellExecutor shellExecutor = this.mExecutor;
        if (splitScreenImpl.mExecutors.containsKey(this)) {
            return;
        }
        ShellExecutor shellExecutor2 = splitScreenImpl.this$0.mMainExecutor;
        int i = 1;
        SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3(i);
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3.f$0 = splitScreenImpl;
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3.f$1 = this;
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3.f$2 = shellExecutor;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor2).execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3);
        SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0(i);
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$0 = splitScreenImpl;
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public final void stop() {
        SplitScreenController.SplitScreenImpl splitScreenImpl = ((SplitScreenController) ((Optional) this.mSplitScreenController.get()).get()).mImpl;
        ShellExecutor shellExecutor = splitScreenImpl.this$0.mMainExecutor;
        SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0(0);
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$0 = splitScreenImpl;
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0);
    }

    public final void updateContexts() {
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            ((AnimationContext) this.mAnimationContextByTaskId.valueAt(size)).update();
        }
    }
}
