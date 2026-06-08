package com.android.systemui.statusbar.phone;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeCommandReceiver;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.util.ViewController;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarDemoMode extends ViewController implements DemoMode {
    public Clock mClockView;
    public DemoModeController mDemoModeController;
    public int mDisplayId;
    public NavigationBarControllerImpl mNavigationBarController;
    public View mOperatorNameView;
    public PhoneStatusBarTransitions mPhoneStatusBarTransitions;

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("bars");
        arrayList.add("clock");
        arrayList.add("operator");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        Clock clock;
        if (str.equals("clock") && (clock = this.mClockView) != null) {
            clock.dispatchDemoCommand(bundle, str);
        }
        if (str.equals("operator")) {
            KeyEvent.Callback callback = this.mOperatorNameView;
            if (callback instanceof DemoModeCommandReceiver) {
                ((DemoModeCommandReceiver) callback).dispatchDemoCommand(bundle, str);
            }
        }
        if (str.equals("bars")) {
            String string = bundle.getString("mode");
            int i = "opaque".equals(string) ? 4 : "translucent".equals(string) ? 2 : "semi-transparent".equals(string) ? 1 : "transparent".equals(string) ? 0 : "warning".equals(string) ? 5 : -1;
            if (i != -1) {
                this.mPhoneStatusBarTransitions.transitionTo(i, true);
                this.mNavigationBarController.transitionTo(this.mDisplayId, i);
            }
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        Clock clock = this.mClockView;
        if (clock != null) {
            clock.onDemoModeFinished();
        }
        KeyEvent.Callback callback = this.mOperatorNameView;
        if (callback instanceof DemoModeCommandReceiver) {
            ((DemoModeCommandReceiver) callback).onDemoModeFinished();
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        Clock clock = this.mClockView;
        if (clock != null) {
            clock.onDemoModeStarted();
        }
        KeyEvent.Callback callback = this.mOperatorNameView;
        if (callback instanceof DemoModeCommandReceiver) {
            ((DemoModeCommandReceiver) callback).onDemoModeStarted();
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mDemoModeController.addCallback((DemoMode) this);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mDemoModeController.removeCallback((DemoMode) this);
    }
}
