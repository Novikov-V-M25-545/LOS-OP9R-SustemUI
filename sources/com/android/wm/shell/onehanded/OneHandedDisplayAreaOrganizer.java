package com.android.wm.shell.onehanded;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.onehanded.OneHandedAnimationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneHandedDisplayAreaOrganizer extends DisplayAreaOrganizer {
    public OneHandedAnimationController mAnimationController;
    public Context mContext;
    public Rect mDefaultDisplayBounds;
    public ArrayMap mDisplayAreaTokenMap;
    public DisplayLayout mDisplayLayout;
    public int mEnterExitAnimationDurationMs;
    public Handler mHandler;
    public boolean mIsReady;
    public InteractionJankMonitor mJankMonitor;
    public Rect mLastVisualDisplayBounds;
    public float mLastVisualOffset;
    OneHandedAnimationCallback mOneHandedAnimationCallback;
    public MarqueeSpacing$Companion$$ExternalSyntheticLambda0 mSurfaceControlTransactionFactory;
    public List mTransitionCallbacks;
    public OneHandedTutorialHandler mTutorialHandler;

    /* JADX INFO: renamed from: com.android.wm.shell.onehanded.OneHandedDisplayAreaOrganizer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements OneHandedAnimationCallback {
        public /* synthetic */ OneHandedDisplayAreaOrganizer this$0;

        @Override // com.android.wm.shell.onehanded.OneHandedAnimationCallback
        public final void onOneHandedAnimationCancel(OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator) {
            OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.this$0;
            OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator2 = (OneHandedAnimationController.OneHandedTransitionAnimator) oneHandedDisplayAreaOrganizer.mAnimationController.mAnimatorMap.remove(oneHandedTransitionAnimator.mToken);
            if (oneHandedTransitionAnimator2 != null && oneHandedTransitionAnimator2.isRunning()) {
                oneHandedTransitionAnimator2.cancel();
            }
            boolean z = oneHandedTransitionAnimator.mTransitionDirection == 1;
            if (oneHandedDisplayAreaOrganizer.mAnimationController.mAnimatorMap.isEmpty()) {
                oneHandedDisplayAreaOrganizer.mJankMonitor.cancel(z ? 42 : 43);
                oneHandedDisplayAreaOrganizer.finishOffset((int) (oneHandedTransitionAnimator.mEndValue - oneHandedTransitionAnimator.mStartValue), oneHandedTransitionAnimator.mTransitionDirection);
            }
        }

        @Override // com.android.wm.shell.onehanded.OneHandedAnimationCallback
        public final void onOneHandedAnimationEnd(OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator) {
            OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.this$0;
            OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator2 = (OneHandedAnimationController.OneHandedTransitionAnimator) oneHandedDisplayAreaOrganizer.mAnimationController.mAnimatorMap.remove(oneHandedTransitionAnimator.mToken);
            if (oneHandedTransitionAnimator2 != null && oneHandedTransitionAnimator2.isRunning()) {
                oneHandedTransitionAnimator2.cancel();
            }
            boolean z = oneHandedTransitionAnimator.mTransitionDirection == 1;
            if (oneHandedDisplayAreaOrganizer.mAnimationController.mAnimatorMap.isEmpty()) {
                oneHandedDisplayAreaOrganizer.mJankMonitor.end(z ? 42 : 43);
                oneHandedDisplayAreaOrganizer.finishOffset((int) (oneHandedTransitionAnimator.mEndValue - oneHandedTransitionAnimator.mStartValue), oneHandedTransitionAnimator.mTransitionDirection);
            }
        }

        @Override // com.android.wm.shell.onehanded.OneHandedAnimationCallback
        public final void onOneHandedAnimationStart(OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator) {
            OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.this$0;
            if (oneHandedDisplayAreaOrganizer.mTransitionCallbacks.isEmpty()) {
                return;
            }
            for (int size = ((ArrayList) oneHandedDisplayAreaOrganizer.mTransitionCallbacks).size() - 1; size >= 0; size--) {
                ((OneHandedTransitionCallback) ((ArrayList) oneHandedDisplayAreaOrganizer.mTransitionCallbacks).get(size)).onStartTransition();
            }
        }
    }

    public final void beginCUJTracing(int i, String str) {
        if (getDisplayAreaTokenMap().isEmpty()) {
            return;
        }
        InteractionJankMonitor.Configuration.Builder builderWithSurface = InteractionJankMonitor.Configuration.Builder.withSurface(i, this.mContext, (SurfaceControl) ((Map.Entry) getDisplayAreaTokenMap().entrySet().iterator().next()).getValue(), this.mHandler);
        if (!TextUtils.isEmpty(str)) {
            builderWithSurface.setTag(str);
        }
        this.mJankMonitor.begin(builderWithSurface);
    }

    public void finishOffset(int i, int i2) {
        if (i2 == 2) {
            resetWindowsOffset();
        }
        float f = i2 == 1 ? i : 0.0f;
        this.mLastVisualOffset = f;
        this.mLastVisualDisplayBounds.offsetTo(0, Math.round(f));
        for (int size = ((ArrayList) this.mTransitionCallbacks).size() - 1; size >= 0; size--) {
            OneHandedTransitionCallback oneHandedTransitionCallback = (OneHandedTransitionCallback) ((ArrayList) this.mTransitionCallbacks).get(size);
            if (i2 == 1) {
                oneHandedTransitionCallback.onStartFinished(this.mLastVisualDisplayBounds);
            } else {
                oneHandedTransitionCallback.onStopFinished(this.mLastVisualDisplayBounds);
            }
        }
    }

    public ArrayMap getDisplayAreaTokenMap() {
        return this.mDisplayAreaTokenMap;
    }

    public Rect getLastDisplayBounds() {
        return this.mLastVisualDisplayBounds;
    }

    public final void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        surfaceControl.setUnreleasedWarningCallSite("OneHandedSiaplyAreaOrganizer.onDisplayAreaAppeared");
        this.mDisplayAreaTokenMap.put(displayAreaInfo.token, surfaceControl);
    }

    public final void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        SurfaceControl surfaceControl = (SurfaceControl) this.mDisplayAreaTokenMap.get(displayAreaInfo.token);
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        this.mDisplayAreaTokenMap.remove(displayAreaInfo.token);
    }

    public final List registerOrganizer(int i) {
        List listRegisterOrganizer = super.registerOrganizer(i);
        for (int i2 = 0; i2 < listRegisterOrganizer.size(); i2++) {
            DisplayAreaAppearedInfo displayAreaAppearedInfo = (DisplayAreaAppearedInfo) listRegisterOrganizer.get(i2);
            onDisplayAreaAppeared(displayAreaAppearedInfo.getDisplayAreaInfo(), displayAreaAppearedInfo.getLeash());
        }
        this.mIsReady = true;
        updateDisplayBounds();
        return listRegisterOrganizer;
    }

    public void resetWindowsOffset() {
        getClass();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        ArrayMap arrayMap = this.mDisplayAreaTokenMap;
        OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 = new OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1();
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1.f$0 = this;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1.f$1 = transaction;
        VarHandle.storeStoreFence();
        arrayMap.forEach(oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1);
        transaction.apply();
        this.mLastVisualOffset = 0.0f;
        this.mLastVisualDisplayBounds.offsetTo(0, 0);
    }

    public final void scheduleOffset(int i) {
        float f = this.mLastVisualOffset;
        int i2 = i > 0 ? 1 : 2;
        if (i2 == 1) {
            beginCUJTracing(42, "enterOneHanded");
        } else {
            beginCUJTracing(43, "stopOneHanded");
        }
        ArrayMap arrayMap = this.mDisplayAreaTokenMap;
        OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0 oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0 = new OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0();
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$1 = f;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$2 = i;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$3 = i2;
        VarHandle.storeStoreFence();
        arrayMap.forEach(oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0);
        this.mLastVisualOffset = i;
    }

    public void setDisplayLayout(DisplayLayout displayLayout) {
        this.mDisplayLayout.set(displayLayout);
        updateDisplayBounds();
    }

    public final void unregisterOrganizer() {
        super.unregisterOrganizer();
        this.mIsReady = false;
        resetWindowsOffset();
    }

    public void updateDisplayBounds() {
        Rect rect = this.mDefaultDisplayBounds;
        DisplayLayout displayLayout = this.mDisplayLayout;
        rect.set(0, 0, displayLayout.mWidth, displayLayout.mHeight);
        this.mLastVisualDisplayBounds.set(this.mDefaultDisplayBounds);
    }
}
