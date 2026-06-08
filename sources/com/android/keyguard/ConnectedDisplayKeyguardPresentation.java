package com.android.keyguard;

import android.app.Presentation;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.window.DesktopExperienceFlags;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shared.clocks.ClockRegistry;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ThreadAssert;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectedDisplayKeyguardPresentation extends Presentation {
    public RepeatWhenAttachedKt$repeatWhenAttached$1 bindHandle;
    public View clock;
    public ConnectedDisplayKeyguardPresentation$clockChangedListener$1 clockChangedListener;
    public ClockEventController clockEventController;
    public ClockRegistry clockRegistry;
    public ClockFaceController faceController;
    public ConnectedDisplayKeyguardPresentation$layoutChangeListener$1 layoutChangeListener;
    public FrameLayout rootView;

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        ClockRegistry clockRegistry = this.clockRegistry;
        ConnectedDisplayKeyguardPresentation$clockChangedListener$1 connectedDisplayKeyguardPresentation$clockChangedListener$1 = this.clockChangedListener;
        ThreadAssert threadAssert = clockRegistry.f57assert;
        Assert.isMainThread();
        clockRegistry.clockChangeListeners.add(connectedDisplayKeyguardPresentation$clockChangedListener$1);
        this.clockEventController.registerListeners();
        ClockEventController clockEventController = this.clockEventController;
        View view = this.clock;
        view.getClass();
        this.bindHandle = clockEventController.bind(view);
        ClockFaceController clockFaceController = this.faceController;
        if (clockFaceController == null) {
            clockFaceController = null;
        }
        clockFaceController.getAnimations().enter();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(getContext(), null);
        this.rootView = frameLayout;
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = this.rootView;
        setContentView(frameLayout2 != null ? frameLayout2 : null);
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("no window available.");
        }
        window.getDecorView().setSystemUiVisibility(1792);
        window.getAttributes().setFitInsetsTypes(0);
        window.setNavigationBarContrastEnforced(false);
        window.setNavigationBarColor(0);
        setClock(this.clockRegistry.createCurrentClock(getContext()));
        Window window2 = getWindow();
        if (window2 == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window2.getAttributes();
        attributes.flags |= 1048576;
        window2.setAttributes(attributes);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.clockEventController.unregisterListeners();
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.bindHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
        ClockRegistry clockRegistry = this.clockRegistry;
        ConnectedDisplayKeyguardPresentation$clockChangedListener$1 connectedDisplayKeyguardPresentation$clockChangedListener$1 = this.clockChangedListener;
        ThreadAssert threadAssert = clockRegistry.f57assert;
        Assert.isMainThread();
        clockRegistry.clockChangeListeners.remove(connectedDisplayKeyguardPresentation$clockChangedListener$1);
        super.onDetachedFromWindow();
    }

    @Override // android.app.Presentation
    public final void onDisplayChanged() {
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("no window available.");
        }
        window.getDecorView().requestLayout();
    }

    public final void setClock(ClockController clockController) {
        View view;
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ShadeWindowGoesAround.FLAG;
        if (!desktopExperienceFlag.isTrue() && (view = this.clock) != null) {
            view.removeOnLayoutChangeListener(this.layoutChangeListener);
        }
        FrameLayout frameLayout = this.rootView;
        if (frameLayout == null) {
            frameLayout = null;
        }
        frameLayout.removeAllViews();
        ClockFaceController largeClock = clockController.getLargeClock();
        this.faceController = largeClock;
        if (largeClock == null) {
            largeClock = null;
        }
        View view2 = largeClock.getView();
        if (!desktopExperienceFlag.isTrue()) {
            view2.addOnLayoutChangeListener(this.layoutChangeListener);
        }
        this.clock = view2;
        FrameLayout frameLayout2 = this.rootView;
        if (frameLayout2 == null) {
            frameLayout2 = null;
        }
        frameLayout2.addView(view2, new FrameLayout.LayoutParams(getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_presentation_width), -2, 17));
        this.clockEventController.setClock(clockController);
        ClockEventController clockEventController = this.clockEventController;
        clockEventController.largeClockOnSecondaryDisplay = true;
        clockEventController.updateFontSizes();
        ClockFaceController clockFaceController = this.faceController;
        (clockFaceController != null ? clockFaceController : null).getEvents().onSecondaryDisplayChanged(true);
    }
}
