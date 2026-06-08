package com.android.systemui.appops;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AppOpsControllerImpl appOpsControllerImpl = this.f$0;
        appOpsControllerImpl.mAudioRecordingCallback.onRecordingConfigChanged(appOpsControllerImpl.mAudioManager.getActiveRecordingConfigurations());
    }
}
