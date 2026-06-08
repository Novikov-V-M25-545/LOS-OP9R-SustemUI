package com.android.wm.shell.compatui;

import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.window.DesktopModeFlags;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.ShellTaskOrganizer$$ExternalSyntheticLambda0;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.impl.CompatUIEvents;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CompatUIWindowManager extends CompatUIWindowManagerAbstract {
    public ShellTaskOrganizer$$ExternalSyntheticLambda0 mCallback;
    public CompatUIConfiguration mCompatUIConfiguration;
    CompatUIController.CompatUIHintsState mCompatUIHintsState;
    public DesktopState mDesktopState;
    boolean mHasSizeCompat;
    public float mHideScmTolerance;
    CompatUILayout mLayout;
    public Rect mLayoutBounds;
    public CompatUIController$$ExternalSyntheticLambda1 mOnRestartButtonClicked;

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final View createLayout() {
        CompatUILayout compatUILayoutInflateLayout = inflateLayout();
        this.mLayout = compatUILayoutInflateLayout;
        compatUILayoutInflateLayout.mWindowManager = this;
        updateVisibilityOfViews$1();
        if (this.mHasSizeCompat) {
            ShellTaskOrganizer$$ExternalSyntheticLambda0 shellTaskOrganizer$$ExternalSyntheticLambda0 = this.mCallback;
            int i = this.mTaskId;
            CompatUIEvents.SizeCompatRestartButtonAppeared sizeCompatRestartButtonAppeared = new CompatUIEvents.SizeCompatRestartButtonAppeared(0);
            sizeCompatRestartButtonAppeared.taskId = i;
            VarHandle.storeStoreFence();
            shellTaskOrganizer$$ExternalSyntheticLambda0.accept(sizeCompatRestartButtonAppeared);
        }
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final boolean eligibleToShowLayout() {
        return this.mHasSizeCompat && shouldShowSizeCompatRestartButton(this.mTaskInfo);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final View getLayout() {
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final int getZOrder() {
        return 10001;
    }

    public CompatUILayout inflateLayout() {
        return (CompatUILayout) LayoutInflater.from(this.mContext).inflate(R.layout.compat_ui_layout, (ViewGroup) null);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final void removeLayout() {
        this.mLayoutBounds.setEmpty();
        this.mLayout = null;
    }

    public boolean shouldShowSizeCompatRestartButton(TaskInfo taskInfo) {
        if (!this.mCompatUIConfiguration.mIsRestartButtonConfigEnabled) {
            return false;
        }
        if (taskInfo.configuration.smallestScreenWidthDp < 600) {
            return true;
        }
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        int i = appCompatTaskInfo.topActivityLetterboxWidth;
        int i2 = appCompatTaskInfo.topActivityLetterboxHeight;
        Rect taskStableBounds = getTaskStableBounds();
        int iWidth = taskStableBounds.width();
        int iHeight = taskStableBounds.height();
        if (iWidth > i && iHeight > i2) {
            return true;
        }
        float f = this.mHideScmTolerance;
        this.mCompatUIConfiguration.getClass();
        if (f != 100 && iWidth == i) {
            return false;
        }
        int i3 = i * i2;
        int i4 = iWidth * iHeight;
        return (i3 == 0 || i4 == 0 || (((float) i3) / ((float) i4)) * 100.0f >= this.mHideScmTolerance) ? false : true;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final boolean updateCompatInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        boolean z2 = this.mHasSizeCompat;
        this.mHasSizeCompat = taskInfo.appCompatTaskInfo.isTopActivityInSizeCompat();
        if (this.mDesktopState.canEnterDesktopMode() && DesktopModeFlags.ENABLE_WINDOWING_DYNAMIC_INITIAL_BOUNDS.isTrue()) {
            this.mHasSizeCompat &= !taskInfo.isFreeform();
        }
        if (!super.updateCompatInfo(taskInfo, taskListener, z)) {
            return false;
        }
        if (z2 != this.mHasSizeCompat) {
            updateVisibilityOfViews$1();
        }
        return true;
    }

    public final void updateLayoutBounds() {
        if (this.mLayout == null) {
            this.mLayoutBounds.setEmpty();
            return;
        }
        Rect taskBounds = getTaskBounds();
        Rect taskStableBounds = getTaskStableBounds();
        int measuredWidth = this.mLayout.getMeasuredWidth();
        int measuredHeight = this.mLayout.getMeasuredHeight();
        int i = MenuPopupWindow$$ExternalSyntheticOutline0.m(this.mContext) == 1 ? taskStableBounds.left - taskBounds.left : (taskStableBounds.right - taskBounds.left) - measuredWidth;
        int i2 = (taskStableBounds.bottom - taskBounds.top) - measuredHeight;
        this.mLayoutBounds.set(i, i2, measuredWidth + i, measuredHeight + i2);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void updateSurfacePosition() {
        updateLayoutBounds();
        if (this.mLayoutBounds.isEmpty()) {
            return;
        }
        Rect rect = this.mLayoutBounds;
        updateSurfacePosition(rect.left, rect.top);
    }

    public final void updateVisibilityOfViews$1() {
        CompatUILayout compatUILayout = this.mLayout;
        if (compatUILayout == null) {
            return;
        }
        boolean z = this.mHasSizeCompat;
        compatUILayout.setViewVisibility(R.id.size_compat_restart_button, z);
        if (!z) {
            compatUILayout.setViewVisibility(R.id.size_compat_hint, false);
        }
        if (!this.mHasSizeCompat || this.mCompatUIHintsState.mHasShownSizeCompatHint) {
            return;
        }
        this.mLayout.setViewVisibility(R.id.size_compat_hint, true);
        this.mCompatUIHintsState.mHasShownSizeCompatHint = true;
    }

    public void updateSurfacePosition(SurfaceControl.Transaction transaction) {
        updateLayoutBounds();
        if (this.mLayoutBounds.isEmpty()) {
            return;
        }
        Rect rect = this.mLayoutBounds;
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null) {
            return;
        }
        transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(this.mLeash, rect.width(), rect.height());
    }
}
