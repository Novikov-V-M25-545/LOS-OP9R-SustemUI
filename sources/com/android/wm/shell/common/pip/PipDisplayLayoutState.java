package com.android.wm.shell.common.pip;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.RotationUtils;
import android.util.Size;
import android.util.TypedValue;
import android.view.InsetsState;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipDisplayLayoutState {
    public final DisplayController mDisplayController;
    public int mDisplayId;
    public Context mUiContext;
    public Point mScreenEdgeInsets = null;
    public Insets mNavigationBarsInsets = Insets.NONE;
    public final List mDisplayIdListeners = new ArrayList();
    public final DisplayLayout mDisplayLayout = new DisplayLayout();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DisplayIdListener {
        void onDisplayIdChanged(Context context);
    }

    public PipDisplayLayoutState(Context context, DisplayController displayController, ShellInit shellInit) {
        this.mUiContext = context;
        this.mDisplayController = displayController;
        PipDisplayLayoutState$$ExternalSyntheticLambda0 pipDisplayLayoutState$$ExternalSyntheticLambda0 = new PipDisplayLayoutState$$ExternalSyntheticLambda0();
        pipDisplayLayoutState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipDisplayLayoutState$$ExternalSyntheticLambda0, this);
    }

    public final void addDisplayIdListener(DisplayIdListener displayIdListener) {
        if (this.mDisplayIdListeners.contains(displayIdListener)) {
            return;
        }
        this.mDisplayIdListeners.add(displayIdListener);
    }

    public final void dump(PrintWriter printWriter) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "  PipDisplayLayoutState", "    mDisplayId="), this.mDisplayId, printWriter, "    getDisplayBounds=");
        sbM.append(getDisplayBounds());
        printWriter.println(sbM.toString());
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    getDisplayLayout#densityDpi="), getDisplayLayout().mDensityDpi, printWriter, "    mScreenEdgeInsets=");
        sbM2.append(this.mScreenEdgeInsets);
        printWriter.println(sbM2.toString());
        printWriter.println("    mNavigationBarsInsets=" + this.mNavigationBarsInsets);
    }

    public final Rect getDisplayBounds() {
        DisplayLayout displayLayout = this.mDisplayLayout;
        return new Rect(0, 0, displayLayout.mWidth, displayLayout.mHeight);
    }

    public final DisplayLayout getDisplayLayout() {
        DisplayLayout displayLayout = new DisplayLayout();
        displayLayout.mNonDecorInsets = new Rect();
        displayLayout.mStableInsets = new Rect();
        displayLayout.mHasNavigationBar = false;
        displayLayout.mHasStatusBar = false;
        displayLayout.mNavBarFrameHeight = 0;
        displayLayout.mTaskbarFrameHeight = 0;
        displayLayout.mAllowSeamlessRotationDespiteNavBarMoving = false;
        displayLayout.mNavigationBarCanMove = false;
        displayLayout.mReverseDefaultRotation = false;
        displayLayout.mInsetsState = new InsetsState();
        displayLayout.set(this.mDisplayLayout);
        VarHandle.storeStoreFence();
        return displayLayout;
    }

    public final Rect getInsetBounds(DisplayLayout displayLayout) {
        Rect rect = new Rect();
        Rect rect2 = displayLayout.mStableInsets;
        Point point = this.mScreenEdgeInsets;
        rect.set(Math.max(rect2.left, this.mNavigationBarsInsets.left) + point.x, Math.max(rect2.top, this.mNavigationBarsInsets.top) + point.y, (displayLayout.mWidth - Math.max(rect2.right, this.mNavigationBarsInsets.right)) - point.x, (displayLayout.mHeight - Math.max(rect2.bottom, this.mNavigationBarsInsets.bottom)) - point.y);
        return rect;
    }

    public final void reloadResources() {
        Resources resources = this.mUiContext.getResources();
        String string = resources.getString(R.string.config_defaultPictureInPictureScreenEdgeInsets);
        this.mScreenEdgeInsets = (!string.isEmpty() ? Size.parseSize(string) : null) == null ? new Point() : new Point((int) TypedValue.applyDimension(1, r1.getWidth(), resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, r1.getHeight(), resources.getDisplayMetrics()));
    }

    public final void rotateTo(int i) {
        DisplayLayout displayLayout = this.mDisplayLayout;
        int i2 = displayLayout.mRotation;
        displayLayout.rotateTo(i, this.mUiContext.getResources());
        int iDeltaRotation = RotationUtils.deltaRotation(i2, i);
        if (iDeltaRotation != 0) {
            this.mNavigationBarsInsets = RotationUtils.rotateInsets(this.mNavigationBarsInsets, iDeltaRotation);
        }
    }

    public final void setDisplayId(int i) {
        if (this.mDisplayId == i) {
            return;
        }
        this.mDisplayId = i;
        Context displayContext = this.mDisplayController.getDisplayContext(i);
        if (displayContext == null) {
            return;
        }
        this.mUiContext = displayContext;
        reloadResources();
        Iterator it = this.mDisplayIdListeners.iterator();
        while (it.hasNext()) {
            ((DisplayIdListener) it.next()).onDisplayIdChanged(this.mUiContext);
        }
    }
}
