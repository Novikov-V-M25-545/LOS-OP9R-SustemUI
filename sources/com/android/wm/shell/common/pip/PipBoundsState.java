package com.android.wm.shell.common.pip;

import android.app.ActivityTaskManager;
import android.app.PictureInPictureUiState;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import android.util.ArraySet;
import android.util.Size;
import android.util.SparseArray;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.MagnificationImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip.phone.PipController$$ExternalSyntheticLambda3;
import com.android.wm.shell.pip.phone.PipController$$ExternalSyntheticLambda4;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipBoundsState implements PipDisplayLayoutState.DisplayIdListener {
    public float mAspectRatio;
    public Rect mBounds;
    public float mBoundsScale;
    public Rect mCachedLauncherShelfHeightKeepClearArea;
    public Context mContext;
    public Rect mExpandedBounds;
    public Rect mExpandedMovementBounds;
    public boolean mHasUserMovedPip;
    public boolean mHasUserResizedPip;
    public int mImeHeight;
    public boolean mIsImeShowing;
    public ComponentName mLastPipComponentName;
    public LauncherState mLauncherState;
    public Point mMaxSize;
    public Point mMinSize;
    public MotionBoundsState mMotionBoundsState;
    public Rect mMovementBounds;
    public SparseArray mNamedUnrestrictedKeepClearAreas;
    public Rect mNormalBounds;
    public Rect mNormalMovementBounds;
    public List mOnAspectRatioChangedCallbacks;
    public PipController$$ExternalSyntheticLambda3 mOnMinimalSizeChangeCallback;
    public List mOnPipComponentChangedListeners;
    public List mOnPipExclusionBoundsChangeCallbacks;
    public PipController$$ExternalSyntheticLambda4 mOnShelfVisibilityChangeCallback;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipReentryState mPipReentryState;
    public Rect mRestoreBounds;
    public Set mRestrictedKeepClearAreas;
    public PhoneSizeSpecSource mSizeSpecSource;
    public int mStashOffset;
    public int mStashedState;
    public Set mUnrestrictedKeepClearAreas;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LauncherState {
        public int mAppIconSizePx;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MotionBoundsState {
        public Rect mAnimatingToBounds;
        public Rect mBoundsInMotion;

        public final boolean isInMotion() {
            return !this.mBoundsInMotion.isEmpty();
        }

        public final void setBoundsInMotion(Rect rect) {
            this.mBoundsInMotion.set(rect);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnPipComponentChangedListener {
        void onPipComponentChanged();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class PipReentryState {
        public float mBoundsScale;
        public float mSnapFraction;
    }

    public void clearReentryState() {
        this.mPipReentryState = null;
    }

    public final void dump$1(String str, PrintWriter printWriter) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "  PipBoundsState", "    mBounds=");
        sbM.append(this.mBounds);
        printWriter.println(sbM.toString());
        printWriter.println("    mNormalBounds=" + this.mNormalBounds);
        printWriter.println("    mExpandedBounds=" + this.mExpandedBounds);
        printWriter.println("    mMovementBounds=" + this.mMovementBounds);
        printWriter.println("    mNormalMovementBounds=" + this.mNormalMovementBounds);
        printWriter.println("    mExpandedMovementBounds=" + this.mExpandedMovementBounds);
        printWriter.println("    mLastPipComponentName=" + this.mLastPipComponentName);
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(new StringBuilder("    mAspectRatio="), this.mAspectRatio, printWriter, "    mStashedState="), this.mStashedState, printWriter, "    mStashOffset="), this.mStashOffset, printWriter, "    mIsImeShowing="), this.mIsImeShowing, printWriter, "    mImeHeight=");
        sbM2.append(this.mImeHeight);
        printWriter.println(sbM2.toString());
        printWriter.println("    ".concat("mIsShelfShowing=false"));
        printWriter.println("    ".concat("mShelfHeight=0"));
        StringBuilder sbM3 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    mHasUserMovedPip="), this.mHasUserMovedPip, printWriter, "    mHasUserResizedPip="), this.mHasUserResizedPip, printWriter, "    mMinSize=");
        sbM3.append(this.mMinSize);
        printWriter.println(sbM3.toString());
        printWriter.println("    mMaxSize=" + this.mMaxSize);
        printWriter.println("    mBoundsScale" + this.mBoundsScale);
        PipReentryState pipReentryState = this.mPipReentryState;
        if (pipReentryState == null) {
            printWriter.println("    ".concat("mPipReentryState=null"));
        } else {
            String strConcat = "    ".concat("  ");
            printWriter.println("    ".concat("PipBoundsState$PipReentryState"));
            printWriter.println(strConcat + "mBoundsScale=" + pipReentryState.mBoundsScale);
            printWriter.println(strConcat + "mSnapFraction=" + pipReentryState.mSnapFraction);
        }
        LauncherState launcherState = this.mLauncherState;
        launcherState.getClass();
        String strConcat2 = "    ".concat("    ");
        printWriter.println("    ".concat(LauncherState.class.getSimpleName()));
        printWriter.println(strConcat2 + "getAppIconSizePx=" + launcherState.mAppIconSizePx);
        MotionBoundsState motionBoundsState = this.mMotionBoundsState;
        motionBoundsState.getClass();
        String strConcat3 = "    ".concat("  ");
        printWriter.println("    ".concat(MotionBoundsState.class.getSimpleName()));
        printWriter.println(strConcat3 + "mBoundsInMotion=" + motionBoundsState.mBoundsInMotion);
        printWriter.println(strConcat3 + "mAnimatingToBounds=" + motionBoundsState.mAnimatingToBounds);
        PhoneSizeSpecSource phoneSizeSpecSource = this.mSizeSpecSource;
        phoneSizeSpecSource.getClass();
        String strConcat4 = "    ".concat("  ");
        printWriter.println(strConcat4 + "mOverrideMinSize=" + phoneSizeSpecSource.mOverrideMinSize);
        printWriter.println(strConcat4 + "mOverridableMinSize=" + phoneSizeSpecSource.mOverridableMinSize);
        printWriter.println(strConcat4 + "mDefaultMinSize=" + phoneSizeSpecSource.mDefaultMinSize);
        printWriter.println(strConcat4 + "mDefaultSizePercent=" + (phoneSizeSpecSource.getMIsSquareDisplay() ? phoneSizeSpecSource.mSystemPreferredDefaultSizePercentForSquareDisplay : phoneSizeSpecSource.mSystemPreferredDefaultSizePercent));
        printWriter.println(strConcat4 + "mMinimumSizePercent=" + (phoneSizeSpecSource.getMIsSquareDisplay() ? phoneSizeSpecSource.mSystemPreferredMinimumSizePercentForSquareDisplay : phoneSizeSpecSource.mSystemPreferredMinimumSizePercent));
        printWriter.println(strConcat4 + "mOptimizedAspectRatio=" + phoneSizeSpecSource.mOptimizedAspectRatio);
    }

    public final Rect getBounds() {
        return new Rect(this.mBounds);
    }

    public final Set getUnrestrictedKeepClearAreas() {
        if (this.mNamedUnrestrictedKeepClearAreas.size() == 0) {
            return this.mUnrestrictedKeepClearAreas;
        }
        ArraySet arraySet = new ArraySet(this.mUnrestrictedKeepClearAreas);
        for (int i = 0; i < this.mNamedUnrestrictedKeepClearAreas.size(); i++) {
            arraySet.add((Rect) this.mNamedUnrestrictedKeepClearAreas.get(this.mNamedUnrestrictedKeepClearAreas.keyAt(i)));
        }
        return arraySet;
    }

    public final boolean isStashed() {
        return this.mStashedState != 0;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.mContext = context;
        this.mStashOffset = context.getResources().getDimensionPixelSize(R.dimen.pip_stash_offset);
    }

    public final void saveReentryState(float f) {
        float f2 = this.mBoundsScale;
        PipReentryState pipReentryState = new PipReentryState();
        pipReentryState.mBoundsScale = f2;
        pipReentryState.mSnapFraction = f;
        VarHandle.storeStoreFence();
        this.mPipReentryState = pipReentryState;
    }

    public final void setAspectRatio(float f) {
        if (Float.compare(this.mAspectRatio, f) != 0) {
            this.mAspectRatio = f;
            Iterator it = this.mOnAspectRatioChangedCallbacks.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Float.valueOf(this.mAspectRatio));
            }
        }
    }

    public final void setBounds(Rect rect) {
        this.mBounds.set(rect);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8250554845173108652L, 0, String.valueOf(rect));
        }
        Iterator it = this.mOnPipExclusionBoundsChangeCallbacks.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(rect);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setBoundsStateForEntry(android.content.ComponentName r1, android.content.pm.ActivityInfo r2, android.app.PictureInPictureParams r3, com.android.wm.shell.common.pip.PipBoundsAlgorithm r4) {
        /*
            r0 = this;
            r0.setLastPipComponentName(r1)
            if (r3 == 0) goto L13
            r4.getClass()
            boolean r1 = r3.hasSetAspectRatio()
            if (r1 == 0) goto L13
            float r1 = r3.getAspectRatioFloat()
            goto L15
        L13:
            float r1 = r4.mDefaultAspectRatio
        L15:
            r0.setAspectRatio(r1)
            android.util.Size r1 = r4.getMinimalSize(r2)
            r0.setOverrideMinSize(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.pip.PipBoundsState.setBoundsStateForEntry(android.content.ComponentName, android.content.pm.ActivityInfo, android.app.PictureInPictureParams, com.android.wm.shell.common.pip.PipBoundsAlgorithm):void");
    }

    public final void setHasUserResizedPip() {
        this.mHasUserResizedPip = true;
        if (this.mIsImeShowing) {
            this.mRestoreBounds.setEmpty();
        }
    }

    public final void setLastPipComponentName(ComponentName componentName) {
        if (Objects.equals(this.mLastPipComponentName, componentName)) {
            return;
        }
        clearReentryState();
        this.mHasUserResizedPip = false;
        this.mHasUserMovedPip = false;
        this.mLastPipComponentName = componentName;
        Iterator it = this.mOnPipComponentChangedListeners.iterator();
        while (it.hasNext()) {
            ((OnPipComponentChangedListener) it.next()).onPipComponentChanged();
        }
    }

    public final void setNamedUnrestrictedKeepClearArea(int i, Rect rect) {
        if (rect == null) {
            this.mNamedUnrestrictedKeepClearAreas.remove(i);
            return;
        }
        this.mNamedUnrestrictedKeepClearAreas.put(i, rect);
        if (i == 0) {
            this.mCachedLauncherShelfHeightKeepClearArea.set(rect);
        }
    }

    public final void setOverrideMinSize(Size size) {
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3;
        PhoneSizeSpecSource phoneSizeSpecSource = this.mSizeSpecSource;
        if (size != null) {
            Size defaultSize = phoneSizeSpecSource.getDefaultSize(this.mAspectRatio);
            if (size.getWidth() > defaultSize.getWidth() || size.getHeight() > defaultSize.getHeight()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2952349473808633476L, 0, String.valueOf(size), String.valueOf(defaultSize));
                    return;
                }
                return;
            }
        }
        boolean zEquals = Objects.equals(size, phoneSizeSpecSource.getOverrideMinSize());
        phoneSizeSpecSource.mOverrideMinSize = size;
        if (zEquals || (pipController$$ExternalSyntheticLambda3 = this.mOnMinimalSizeChangeCallback) == null) {
            return;
        }
        pipController$$ExternalSyntheticLambda3.run();
    }

    public final void setStashed(int i) {
        if (this.mStashedState == i) {
            return;
        }
        this.mStashedState = i;
        try {
            ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState(i != 0));
        } catch (RemoteException | IllegalStateException unused) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6744113849991380724L, 0, "PipBoundsState");
            }
        }
    }

    public final void updateMinMaxSize(float f) {
        PhoneSizeSpecSource phoneSizeSpecSource = this.mSizeSpecSource;
        Size minSize = phoneSizeSpecSource.getMinSize(f);
        this.mMinSize.set(minSize.getWidth(), minSize.getHeight());
        Size maxSize = phoneSizeSpecSource.getMaxSize(f);
        this.mMaxSize.set(maxSize.getWidth(), maxSize.getHeight());
    }
}
