package com.android.wm.shell.dagger;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideSplitTaskUnfoldAnimatorBaseFactory implements Provider {
    public static SplitTaskUnfoldAnimator provideSplitTaskUnfoldAnimatorBase(Context context, UnfoldBackgroundController unfoldBackgroundController, ShellController shellController, ShellExecutor shellExecutor, Lazy lazy, DisplayInsetsController displayInsetsController) {
        SplitTaskUnfoldAnimator splitTaskUnfoldAnimator = new SplitTaskUnfoldAnimator();
        splitTaskUnfoldAnimator.mAnimationContextByTaskId = new SparseArray();
        splitTaskUnfoldAnimator.mMainStageBounds = new Rect();
        splitTaskUnfoldAnimator.mSideStageBounds = new Rect();
        splitTaskUnfoldAnimator.mRootStageBounds = new Rect();
        splitTaskUnfoldAnimator.mMainStagePosition = -1;
        splitTaskUnfoldAnimator.mSideStagePosition = -1;
        splitTaskUnfoldAnimator.mDisplayInsetsController = displayInsetsController;
        splitTaskUnfoldAnimator.mExecutor = shellExecutor;
        splitTaskUnfoldAnimator.mContext = context;
        splitTaskUnfoldAnimator.mShellController = shellController;
        splitTaskUnfoldAnimator.mUnfoldBackgroundController = unfoldBackgroundController;
        splitTaskUnfoldAnimator.mSplitScreenController = lazy;
        splitTaskUnfoldAnimator.mWindowCornerRadiusPx = ScreenDecorationsUtils.getWindowCornerRadius(context);
        VarHandle.storeStoreFence();
        return splitTaskUnfoldAnimator;
    }
}
