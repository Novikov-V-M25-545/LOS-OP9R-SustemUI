package com.android.keyguard;

import android.app.Presentation;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.shared.clocks.ClockRegistry;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ThreadAssert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectedDisplayConstraintLayoutKeyguardPresentation extends Presentation {
    public RepeatWhenAttachedKt$repeatWhenAttached$1 bindHandle;
    public ConnectedDisplayConstraintLayoutKeyguardPresentation$clockChangedListener$1 clockChangedListener;
    public ClockEventController clockEventController;
    public ClockRegistry clockRegistry;
    public ConstraintLayout constraintLayoutRootView;
    public ClockFaceController faceController;
    public SysUIKeyEventHandler sysuiKeyEventHandler;

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.sysuiKeyEventHandler.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ClockRegistry clockRegistry = this.clockRegistry;
        ConnectedDisplayConstraintLayoutKeyguardPresentation$clockChangedListener$1 connectedDisplayConstraintLayoutKeyguardPresentation$clockChangedListener$1 = this.clockChangedListener;
        ThreadAssert threadAssert = clockRegistry.f57assert;
        Assert.isMainThread();
        clockRegistry.clockChangeListeners.add(connectedDisplayConstraintLayoutKeyguardPresentation$clockChangedListener$1);
        this.clockEventController.registerListeners();
        ClockEventController clockEventController = this.clockEventController;
        ConstraintLayout constraintLayout = this.constraintLayoutRootView;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        this.bindHandle = clockEventController.bind(constraintLayout);
        ClockFaceController clockFaceController = this.faceController;
        (clockFaceController != null ? clockFaceController : null).getAnimations().enter();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        constraintLayout.setClipChildren(false);
        this.constraintLayoutRootView = constraintLayout;
        setContentView(constraintLayout);
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("No window available");
        }
        window.getDecorView().setSystemUiVisibility(1792);
        window.getAttributes().setFitInsetsTypes(0);
        window.setNavigationBarContrastEnforced(false);
        window.setNavigationBarColor(0);
        ConstraintLayout constraintLayout2 = this.constraintLayoutRootView;
        if (constraintLayout2 == null) {
            constraintLayout2 = null;
        }
        setClock(this.clockRegistry.createCurrentClock(getContext()), constraintLayout2);
        Window window2 = getWindow();
        if (window2 == null) {
            throw new IllegalStateException("No window available");
        }
        WindowManager.LayoutParams attributes = window2.getAttributes();
        attributes.flags |= 1048576;
        window2.setAttributes(attributes);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.clockEventController.unregisterListeners();
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.bindHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
        ClockRegistry clockRegistry = this.clockRegistry;
        ConnectedDisplayConstraintLayoutKeyguardPresentation$clockChangedListener$1 connectedDisplayConstraintLayoutKeyguardPresentation$clockChangedListener$1 = this.clockChangedListener;
        ThreadAssert threadAssert = clockRegistry.f57assert;
        Assert.isMainThread();
        clockRegistry.clockChangeListeners.remove(connectedDisplayConstraintLayoutKeyguardPresentation$clockChangedListener$1);
    }

    @Override // android.app.Presentation
    public final void onDisplayChanged() {
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("no window available.");
        }
        window.getDecorView().requestLayout();
    }

    public final void setClock(ClockController clockController, ConstraintLayout constraintLayout) {
        this.clockEventController.setClock(clockController);
        ClockEventController clockEventController = this.clockEventController;
        clockEventController.largeClockOnSecondaryDisplay = true;
        clockEventController.updateFontSizes();
        ClockFaceController largeClock = clockController.getLargeClock();
        this.faceController = largeClock;
        if (largeClock == null) {
            largeClock = null;
        }
        largeClock.getEvents().onSecondaryDisplayChanged(true);
        constraintLayout.removeAllViews();
        ClockFaceLayout layout = clockController.getLargeClock().getLayout();
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        for (View view : layout.getViews()) {
            constraintLayout.addView(view);
            constraintSet.setVisibility(view.getId(), 0);
        }
        layout.applyExternalDisplayPresentationConstraints(constraintSet);
        constraintSet.applyTo(constraintLayout);
    }
}
