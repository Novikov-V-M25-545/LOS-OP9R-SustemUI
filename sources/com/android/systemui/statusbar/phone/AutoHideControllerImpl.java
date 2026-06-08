package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.os.Handler;
import android.view.IWindowManager;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.statusbar.AutoHideUiElement;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AutoHideControllerImpl implements AutoHideController {
    public final AccessibilityManager mAccessibilityManager;
    public final AutoHideControllerImpl$$ExternalSyntheticLambda0 mAutoHide;
    public boolean mAutoHideSuspended;
    public final int mDisplayId;
    public final Handler mHandler;
    public AutoHideUiElement mNavigationBar;
    public AutoHideUiElement mStatusBar;
    public final IWindowManager mWindowManagerService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public Handler mHandler;
        public IWindowManager mIWindowManager;
    }

    public AutoHideControllerImpl(Context context, Handler handler, IWindowManager iWindowManager) {
        AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = new AutoHideControllerImpl$$ExternalSyntheticLambda0(0);
        autoHideControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHide = autoHideControllerImpl$$ExternalSyntheticLambda0;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        this.mHandler = handler;
        this.mWindowManagerService = iWindowManager;
        this.mDisplayId = context.getDisplayId();
    }

    public final void checkUserAutoHide(MotionEvent motionEvent) {
        boolean zShouldHideOnTouch = isAnyTransientBarShown() && motionEvent.getAction() == 4 && motionEvent.getX() == 0.0f && motionEvent.getY() == 0.0f;
        AutoHideUiElement autoHideUiElement = this.mStatusBar;
        if (autoHideUiElement != null) {
            zShouldHideOnTouch &= autoHideUiElement.shouldHideOnTouch();
        }
        AutoHideUiElement autoHideUiElement2 = this.mNavigationBar;
        if (autoHideUiElement2 != null) {
            zShouldHideOnTouch &= autoHideUiElement2.shouldHideOnTouch();
        }
        if (zShouldHideOnTouch) {
            this.mAutoHideSuspended = false;
            Handler handler = this.mHandler;
            AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = this.mAutoHide;
            handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
            handler.postDelayed(autoHideControllerImpl$$ExternalSyntheticLambda0, this.mAccessibilityManager.getRecommendedTimeoutMillis(350, 4));
        }
    }

    public final Runnable getCheckBarModesRunnable() {
        if (this.mStatusBar != null) {
            AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = new AutoHideControllerImpl$$ExternalSyntheticLambda0(1);
            autoHideControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            return autoHideControllerImpl$$ExternalSyntheticLambda0;
        }
        if (this.mNavigationBar == null) {
            return null;
        }
        AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda02 = new AutoHideControllerImpl$$ExternalSyntheticLambda0(2);
        autoHideControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return autoHideControllerImpl$$ExternalSyntheticLambda02;
    }

    public final boolean isAnyTransientBarShown() {
        AutoHideUiElement autoHideUiElement = this.mStatusBar;
        if (autoHideUiElement != null && autoHideUiElement.isVisible()) {
            return true;
        }
        AutoHideUiElement autoHideUiElement2 = this.mNavigationBar;
        return autoHideUiElement2 != null && autoHideUiElement2.isVisible();
    }

    public final void touchAutoHide() {
        boolean zIsAnyTransientBarShown = isAnyTransientBarShown();
        AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = this.mAutoHide;
        Handler handler = this.mHandler;
        if (!zIsAnyTransientBarShown) {
            this.mAutoHideSuspended = false;
            handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
        } else {
            this.mAutoHideSuspended = false;
            handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
            handler.postDelayed(autoHideControllerImpl$$ExternalSyntheticLambda0, this.mAccessibilityManager.getRecommendedTimeoutMillis(2250, 4));
        }
    }
}
