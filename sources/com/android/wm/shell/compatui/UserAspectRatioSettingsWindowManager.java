package com.android.wm.shell.compatui;

import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.Intent;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.CompatUIController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserAspectRatioSettingsWindowManager extends CompatUIWindowManagerAbstract {
    CompatUIController.CompatUIHintsState mCompatUIHintsState;
    public CompatUIController$$ExternalSyntheticLambda5 mDisappearTimeSupplier;
    boolean mHasUserAspectRatioSettingsButton;
    public UserAspectRatioSettingsLayout mLayout;
    public Rect mLayoutBounds;
    public FrameLayout mLayoutParent;
    public long mNextButtonHideTimeMs;
    public CompatUIController.AnonymousClass2 mOnButtonClicked;
    public ShellExecutor mShellExecutor;
    public CompatUIController$$ExternalSyntheticLambda0 mUserAspectRatioButtonShownChecker;
    public CompatUIController$$ExternalSyntheticLambda1 mUserAspectRatioButtonStateConsumer;

    public static void $r8$lambda$mgsdsccZUsXLSfO5dZyQ22DCT6g(UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager) {
        if (userAspectRatioSettingsWindowManager.mLayout != null) {
            if (SystemClock.uptimeMillis() >= userAspectRatioSettingsWindowManager.mNextButtonHideTimeMs) {
                UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = userAspectRatioSettingsWindowManager.mLayout;
                userAspectRatioSettingsLayout.setViewVisibility(R.id.user_aspect_ratio_settings_button, false);
                userAspectRatioSettingsLayout.setViewVisibility(R.id.user_aspect_ratio_settings_hint, false);
            }
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$qcC5U0asMBEasgAnScT0e3j-tE0, reason: not valid java name */
    public static void m2612$r8$lambda$qcC5U0asMBEasgAnScT0e3jtE0(UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager) {
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = userAspectRatioSettingsWindowManager.mLayout;
        if (userAspectRatioSettingsLayout == null) {
            return;
        }
        userAspectRatioSettingsLayout.setViewVisibility(R.id.user_aspect_ratio_settings_button, true);
        userAspectRatioSettingsWindowManager.mUserAspectRatioButtonStateConsumer.accept(Boolean.TRUE);
        if (userAspectRatioSettingsWindowManager.mCompatUIHintsState.mHasShownUserAspectRatioSettingsButtonHint) {
            return;
        }
        userAspectRatioSettingsWindowManager.mLayout.setViewVisibility(R.id.user_aspect_ratio_settings_hint, true);
        userAspectRatioSettingsWindowManager.mCompatUIHintsState.mHasShownUserAspectRatioSettingsButtonHint = true;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final View createLayout() {
        FrameLayout frameLayoutInflateLayout = inflateLayout();
        this.mLayoutParent = frameLayoutInflateLayout;
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = (UserAspectRatioSettingsLayout) frameLayoutInflateLayout.findViewById(R.id.user_aspect_ratio_layout);
        this.mLayout = userAspectRatioSettingsLayout;
        userAspectRatioSettingsLayout.mWindowManager = this;
        updateVisibilityOfViews();
        this.mLayoutParent.removeView(this.mLayout);
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final boolean eligibleToShowLayout() {
        return this.mHasUserAspectRatioSettingsButton;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final View getLayout() {
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final int getZOrder() {
        return 10001;
    }

    public FrameLayout inflateLayout() {
        return (FrameLayout) LayoutInflater.from(this.mContext).inflate(R.layout.user_aspect_ratio_settings_layout, (ViewGroup) null);
    }

    public boolean isShowingButton() {
        if (((Boolean) this.mUserAspectRatioButtonShownChecker.get()).booleanValue()) {
            return SystemClock.uptimeMillis() < this.mNextButtonHideTimeMs;
        }
        return false;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final void removeLayout() {
        this.mLayoutBounds.setEmpty();
        this.mLayout = null;
        this.mLayoutParent = null;
    }

    public final boolean shouldShowUserAspectRatioSettingsButton(AppCompatTaskInfo appCompatTaskInfo, Intent intent) {
        Rect taskStableBounds = getTaskStableBounds();
        int i = appCompatTaskInfo.topActivityLetterboxHeight;
        int i2 = appCompatTaskInfo.topActivityLetterboxWidth;
        if ((taskStableBounds.height() <= i && taskStableBounds.width() <= i2 && !appCompatTaskInfo.isUserFullscreenOverrideEnabled()) || !appCompatTaskInfo.eligibleForUserAspectRatioButton()) {
            return false;
        }
        if ((appCompatTaskInfo.isTopActivityLetterboxed() || appCompatTaskInfo.isUserFullscreenOverrideEnabled()) && !appCompatTaskInfo.isSystemFullscreenOverrideEnabled() && "android.intent.action.MAIN".equals(intent.getAction()) && intent.hasCategory("android.intent.category.LAUNCHER")) {
            return !((Boolean) this.mUserAspectRatioButtonShownChecker.get()).booleanValue() || isShowingButton();
        }
        return false;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public final boolean updateCompatInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        boolean z2 = this.mHasUserAspectRatioSettingsButton;
        this.mHasUserAspectRatioSettingsButton = shouldShowUserAspectRatioSettingsButton(taskInfo.appCompatTaskInfo, taskInfo.baseIntent);
        if (!super.updateCompatInfo(taskInfo, taskListener, z)) {
            return false;
        }
        if (z2 == this.mHasUserAspectRatioSettingsButton) {
            return true;
        }
        updateVisibilityOfViews();
        return true;
    }

    public final void updateLayoutBounds$1() {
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
        updateLayoutBounds$1();
        if (this.mLayoutBounds.isEmpty()) {
            return;
        }
        Rect rect = this.mLayoutBounds;
        updateSurfacePosition(rect.left, rect.top);
    }

    public void updateVisibilityOfViews() {
        int i = 1;
        int i2 = 0;
        if (!this.mHasUserAspectRatioSettingsButton) {
            ShellExecutor shellExecutor = this.mShellExecutor;
            UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i2);
            userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).removeCallbacks(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0);
            ShellExecutor shellExecutor2 = this.mShellExecutor;
            UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda02 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i);
            userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor2).execute(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda02);
            return;
        }
        ShellExecutor shellExecutor3 = this.mShellExecutor;
        UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda03 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i2);
        userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor3).executeDelayed(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda03, 500L);
        long jIntValue = ((Integer) this.mDisappearTimeSupplier.apply(4)).intValue();
        this.mNextButtonHideTimeMs = SystemClock.uptimeMillis() + jIntValue;
        ShellExecutor shellExecutor4 = this.mShellExecutor;
        UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda04 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i);
        userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor4).executeDelayed(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda04, jIntValue);
    }

    public void updateSurfacePosition(SurfaceControl.Transaction transaction) {
        updateLayoutBounds$1();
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
