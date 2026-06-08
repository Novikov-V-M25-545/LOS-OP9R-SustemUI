package com.android.wm.shell.hidedisplaycutout;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.util.ArrayMap;
import android.util.Log;
import android.util.RotationUtils;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideDisplayCutoutOrganizer extends DisplayAreaOrganizer {
    public Context mContext;
    public Insets mCurrentCutoutInsets;
    Rect mCurrentDisplayBounds;
    public Insets mDefaultCutoutInsets;
    public Rect mDefaultDisplayBounds;
    ArrayMap mDisplayAreaMap;
    public DisplayController mDisplayController;
    public AnonymousClass1 mListener;
    int mOffsetX;
    int mOffsetY;
    int mRotation;
    public int mStatusBarHeight;

    /* JADX INFO: renamed from: com.android.wm.shell.hidedisplaycutout.HideDisplayCutoutOrganizer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayController.OnDisplaysChangedListener {
        public /* synthetic */ HideDisplayCutoutOrganizer this$0;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayAdded(int i) {
            HideDisplayCutoutOrganizer.m2637$$Nest$monDisplayChanged(this.this$0, i);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            HideDisplayCutoutOrganizer.m2637$$Nest$monDisplayChanged(this.this$0, i);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$monDisplayChanged, reason: not valid java name */
    public static void m2637$$Nest$monDisplayChanged(HideDisplayCutoutOrganizer hideDisplayCutoutOrganizer, int i) {
        if (i != 0) {
            return;
        }
        DisplayLayout displayLayout = hideDisplayCutoutOrganizer.mDisplayController.getDisplayLayout(0);
        if (displayLayout == null) {
            return;
        }
        int i2 = hideDisplayCutoutOrganizer.mRotation;
        int i3 = displayLayout.mRotation;
        boolean z = i2 != i3;
        hideDisplayCutoutOrganizer.mRotation = i3;
        if (z || hideDisplayCutoutOrganizer.isDisplayBoundsChanged()) {
            hideDisplayCutoutOrganizer.updateBoundsAndOffsets(true);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            hideDisplayCutoutOrganizer.applyAllBoundsAndOffsets(windowContainerTransaction, transaction);
            hideDisplayCutoutOrganizer.applyTransaction(windowContainerTransaction, transaction);
        }
    }

    public boolean addDisplayAreaInfoAndLeashToMap(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        synchronized (this) {
            try {
                if (displayAreaInfo.displayId != 0) {
                    return false;
                }
                if (!this.mDisplayAreaMap.containsKey(displayAreaInfo.token)) {
                    this.mDisplayAreaMap.put(displayAreaInfo.token, surfaceControl);
                    return true;
                }
                Log.w("HideDisplayCutoutOrganizer", "Already appeared token: " + displayAreaInfo.token);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void applyAllBoundsAndOffsets(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        synchronized (this) {
            ArrayMap arrayMap = this.mDisplayAreaMap;
            HideDisplayCutoutOrganizer$$ExternalSyntheticLambda0 hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0 = new HideDisplayCutoutOrganizer$$ExternalSyntheticLambda0();
            hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0.f$0 = this;
            hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0.f$1 = windowContainerTransaction;
            hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0.f$2 = transaction;
            VarHandle.storeStoreFence();
            arrayMap.forEach(hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0);
        }
    }

    public void applyBoundsAndOffsets(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        windowContainerTransaction.setBounds(windowContainerToken, this.mCurrentDisplayBounds);
        transaction.setPosition(surfaceControl, this.mOffsetX, this.mOffsetY);
        transaction.setWindowCrop(surfaceControl, this.mCurrentDisplayBounds.width(), this.mCurrentDisplayBounds.height());
    }

    public void applyTransaction(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        applyTransaction(windowContainerTransaction);
        transaction.apply();
    }

    public Rect getDisplayBoundsOfNaturalOrientation() {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(0);
        if (displayLayout == null) {
            return new Rect();
        }
        int i = this.mRotation;
        boolean z = true;
        if (i != 1 && i != 3) {
            z = false;
        }
        return new Rect(0, 0, z ? displayLayout.mHeight : displayLayout.mWidth, z ? displayLayout.mWidth : displayLayout.mHeight);
    }

    public Insets getDisplayCutoutInsetsOfNaturalOrientation() {
        Display display = this.mDisplayController.mDisplayManager.getDisplay(0);
        if (display == null) {
            return Insets.NONE;
        }
        DisplayCutout cutout = display.getCutout();
        Insets insetsOf = cutout != null ? Insets.of(cutout.getSafeInsets()) : Insets.NONE;
        int i = this.mRotation;
        return i != 0 ? RotationUtils.rotateInsets(insetsOf, 4 - i) : insetsOf;
    }

    public int getStatusBarHeight() {
        return SystemBarUtils.getStatusBarHeight(this.mContext);
    }

    public final boolean isDisplayBoundsChanged() {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(0);
        if (displayLayout != null) {
            int i = this.mRotation;
            boolean z = i == 1 || i == 3;
            int i2 = z ? displayLayout.mHeight : displayLayout.mWidth;
            int i3 = z ? displayLayout.mWidth : displayLayout.mHeight;
            if (this.mDefaultDisplayBounds.isEmpty() || this.mDefaultDisplayBounds.width() != i2 || this.mDefaultDisplayBounds.height() != i3) {
                return true;
            }
        }
        return false;
    }

    public final void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        surfaceControl.setUnreleasedWarningCallSite("HideDisplayCutoutOrganizer.onDisplayAreaAppeared");
        if (addDisplayAreaInfoAndLeashToMap(displayAreaInfo, surfaceControl)) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            applyBoundsAndOffsets(displayAreaInfo.token, surfaceControl, windowContainerTransaction, transaction);
            applyTransaction(windowContainerTransaction, transaction);
        }
    }

    public final void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        synchronized (this) {
            try {
                if (!this.mDisplayAreaMap.containsKey(displayAreaInfo.token)) {
                    Log.w("HideDisplayCutoutOrganizer", "Unrecognized token: " + displayAreaInfo.token);
                    return;
                }
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                SurfaceControl surfaceControl = (SurfaceControl) this.mDisplayAreaMap.get(displayAreaInfo.token);
                applyBoundsAndOffsets(displayAreaInfo.token, surfaceControl, windowContainerTransaction, transaction);
                applyTransaction(windowContainerTransaction, transaction);
                surfaceControl.release();
                this.mDisplayAreaMap.remove(displayAreaInfo.token);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void updateBoundsAndOffsets(boolean z) {
        if (!z) {
            this.mCurrentDisplayBounds.setEmpty();
            this.mOffsetX = 0;
            this.mOffsetY = 0;
            return;
        }
        if (isDisplayBoundsChanged()) {
            this.mDefaultDisplayBounds.set(getDisplayBoundsOfNaturalOrientation());
            this.mDefaultCutoutInsets = getDisplayCutoutInsetsOfNaturalOrientation();
            this.mDefaultDisplayBounds.width();
            this.mDefaultDisplayBounds.height();
        }
        this.mCurrentDisplayBounds.set(this.mDefaultDisplayBounds);
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mCurrentCutoutInsets = RotationUtils.rotateInsets(this.mDefaultCutoutInsets, this.mRotation);
        int i = this.mRotation;
        if (i == 1 || i == 3) {
            Rect rect = this.mCurrentDisplayBounds;
            rect.set(rect.top, rect.left, rect.bottom, rect.right);
        }
        this.mCurrentDisplayBounds.inset(this.mCurrentCutoutInsets);
        int statusBarHeight = getStatusBarHeight();
        this.mStatusBarHeight = statusBarHeight;
        int i2 = this.mCurrentCutoutInsets.top;
        if (i2 != 0) {
            this.mCurrentDisplayBounds.top = Math.max(statusBarHeight, i2);
        }
        Rect rect2 = this.mCurrentDisplayBounds;
        this.mOffsetX = rect2.left;
        this.mOffsetY = rect2.top;
    }
}
