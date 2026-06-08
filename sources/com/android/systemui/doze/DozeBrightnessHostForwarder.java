package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.phone.DozeServiceHost;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeBrightnessHostForwarder extends DozeMachine.Service.Delegate {
    public DozeServiceHost mHost;

    @Override // com.android.systemui.doze.DozeMachine.Service.Delegate, com.android.systemui.doze.DozeMachine.Service
    public final void setDozeScreenBrightness(float f) {
        this.mDelegate.setDozeScreenBrightness(f);
        ((NotificationShadeWindowControllerImpl) this.mHost.mNotificationShadeWindowController).mScreenBrightnessDoze = f;
    }
}
