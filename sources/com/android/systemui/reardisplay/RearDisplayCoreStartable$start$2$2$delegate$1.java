package com.android.systemui.reardisplay;

import android.hardware.devicestate.DeviceStateManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RearDisplayCoreStartable$start$2$2$delegate$1 implements Runnable {
    public /* synthetic */ DeviceStateManager $tmp0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$tmp0.cancelStateRequest();
    }
}
