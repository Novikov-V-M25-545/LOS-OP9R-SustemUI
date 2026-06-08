package com.android.systemui.volume;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CsdWarningDialog$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CsdWarningDialog f$0;

    @Override // java.lang.Runnable
    public final void run() {
        CsdWarningDialog csdWarningDialog = this.f$0;
        if (csdWarningDialog.mCsdWarning == 1) {
            csdWarningDialog.mCachedMediaStreamVolume = csdWarningDialog.mAudioManager.getStreamVolume(3);
            csdWarningDialog.mAudioManager.lowerVolumeToRs1();
            csdWarningDialog.sendNotification(false);
        }
    }
}
