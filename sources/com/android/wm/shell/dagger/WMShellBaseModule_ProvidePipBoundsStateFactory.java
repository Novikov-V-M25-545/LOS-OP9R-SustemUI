package com.android.wm.shell.dagger;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.ArraySet;
import android.util.SparseArray;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PhoneSizeSpecSource;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipBoundsState$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidePipBoundsStateFactory implements Provider {
    public static PipBoundsState providePipBoundsState(Context context, PhoneSizeSpecSource phoneSizeSpecSource, PipDisplayLayoutState pipDisplayLayoutState) {
        PipBoundsState pipBoundsState = new PipBoundsState();
        pipBoundsState.mBounds = new Rect();
        pipBoundsState.mMovementBounds = new Rect();
        pipBoundsState.mNormalBounds = new Rect();
        pipBoundsState.mExpandedBounds = new Rect();
        pipBoundsState.mNormalMovementBounds = new Rect();
        pipBoundsState.mExpandedMovementBounds = new Rect();
        pipBoundsState.mRestoreBounds = new Rect();
        pipBoundsState.mMaxSize = new Point();
        pipBoundsState.mMinSize = new Point();
        pipBoundsState.mStashedState = 0;
        pipBoundsState.mLauncherState = new PipBoundsState.LauncherState();
        PipBoundsState.MotionBoundsState motionBoundsState = new PipBoundsState.MotionBoundsState();
        motionBoundsState.mBoundsInMotion = new Rect();
        motionBoundsState.mAnimatingToBounds = new Rect();
        VarHandle.storeStoreFence();
        pipBoundsState.mMotionBoundsState = motionBoundsState;
        pipBoundsState.mRestrictedKeepClearAreas = new ArraySet();
        pipBoundsState.mUnrestrictedKeepClearAreas = new ArraySet();
        pipBoundsState.mNamedUnrestrictedKeepClearAreas = new SparseArray();
        ArrayList arrayList = new ArrayList();
        pipBoundsState.mOnPipExclusionBoundsChangeCallbacks = arrayList;
        pipBoundsState.mOnAspectRatioChangedCallbacks = new ArrayList();
        pipBoundsState.mCachedLauncherShelfHeightKeepClearArea = new Rect();
        pipBoundsState.mOnPipComponentChangedListeners = new ArrayList();
        pipBoundsState.mContext = context;
        pipBoundsState.mStashOffset = context.getResources().getDimensionPixelSize(R.dimen.pip_stash_offset);
        pipBoundsState.mSizeSpecSource = phoneSizeSpecSource;
        pipBoundsState.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(pipBoundsState);
        PipBoundsState$$ExternalSyntheticLambda0 pipBoundsState$$ExternalSyntheticLambda0 = new PipBoundsState$$ExternalSyntheticLambda0();
        pipBoundsState$$ExternalSyntheticLambda0.f$0 = pipBoundsState;
        VarHandle.storeStoreFence();
        arrayList.add(pipBoundsState$$ExternalSyntheticLambda0);
        pipBoundsState$$ExternalSyntheticLambda0.accept(pipBoundsState.getBounds());
        VarHandle.storeStoreFence();
        return pipBoundsState;
    }
}
