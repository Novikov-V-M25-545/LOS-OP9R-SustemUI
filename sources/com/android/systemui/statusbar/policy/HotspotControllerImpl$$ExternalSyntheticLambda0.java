package com.android.systemui.statusbar.policy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HotspotControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HotspotControllerImpl f$0;
    public /* synthetic */ HotspotController$Callback f$1;

    @Override // java.lang.Runnable
    public final void run() {
        HotspotControllerImpl hotspotControllerImpl = this.f$0;
        this.f$1.onHotspotChanged(hotspotControllerImpl.mNumConnectedDevices, hotspotControllerImpl.isHotspotEnabled());
    }
}
