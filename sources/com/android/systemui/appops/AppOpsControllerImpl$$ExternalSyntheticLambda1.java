package com.android.systemui.appops;

import android.app.AppOpsManager;
import android.content.IntentFilter;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AppOpsManager.OnOpNotedListener onOpNotedListener = this.f$0;
        if (!this.f$1) {
            onOpNotedListener.mAppOps.stopWatchingActive(onOpNotedListener);
            onOpNotedListener.mAppOps.stopWatchingNoted(onOpNotedListener);
            onOpNotedListener.mAudioManager.unregisterAudioRecordingCallback(onOpNotedListener.mAudioRecordingCallback);
            ((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).removeCallback(onOpNotedListener);
            onOpNotedListener.mBGHandler.removeCallbacksAndMessages(null);
            onOpNotedListener.mDispatcher.unregisterReceiver(onOpNotedListener);
            synchronized (onOpNotedListener.mActiveItems) {
                onOpNotedListener.mActiveItems.clear();
                onOpNotedListener.mRecordingsByUid.clear();
            }
            synchronized (onOpNotedListener.mNotedItems) {
                onOpNotedListener.mNotedItems.clear();
            }
            return;
        }
        List<AppOpsManager.PackageOps> packagesForOps = onOpNotedListener.mAppOps.getPackagesForOps(AppOpsControllerImpl.OPS);
        if (packagesForOps != null) {
            for (AppOpsManager.PackageOps packageOps : packagesForOps) {
                for (AppOpsManager.OpEntry opEntry : packageOps.getOps()) {
                    for (Map.Entry entry : opEntry.getAttributedOpEntries().entrySet()) {
                        if (((AppOpsManager.AttributedOpEntry) entry.getValue()).isRunning()) {
                            onOpNotedListener.onOpActiveChanged(opEntry.getOpStr(), packageOps.getUid(), packageOps.getPackageName(), (String) entry.getKey(), 0, true, 0, -1);
                        }
                    }
                }
            }
        }
        AppOpsManager appOpsManager = onOpNotedListener.mAppOps;
        int[] iArr = AppOpsControllerImpl.OPS;
        appOpsManager.startWatchingActive(iArr, onOpNotedListener);
        onOpNotedListener.mAppOps.startWatchingNoted(iArr, onOpNotedListener);
        onOpNotedListener.mAudioManager.registerAudioRecordingCallback(onOpNotedListener.mAudioRecordingCallback, onOpNotedListener.mBGHandler);
        ((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).addCallback(onOpNotedListener);
        boolean z = true;
        if (!onOpNotedListener.mAudioManager.isMicrophoneMute() && !((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).isSensorBlocked(1)) {
            z = false;
        }
        onOpNotedListener.mMicMuted = z;
        onOpNotedListener.mCameraDisabled = ((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).isSensorBlocked(2);
        AppOpsControllerImpl.H h = onOpNotedListener.mBGHandler;
        AppOpsControllerImpl$$ExternalSyntheticLambda2 appOpsControllerImpl$$ExternalSyntheticLambda2 = new AppOpsControllerImpl$$ExternalSyntheticLambda2();
        appOpsControllerImpl$$ExternalSyntheticLambda2.f$0 = onOpNotedListener;
        VarHandle.storeStoreFence();
        h.post(appOpsControllerImpl$$ExternalSyntheticLambda2);
        onOpNotedListener.mDispatcher.registerReceiverWithHandler(onOpNotedListener, new IntentFilter("android.media.action.MICROPHONE_MUTE_CHANGED"), onOpNotedListener.mBGHandler);
    }
}
