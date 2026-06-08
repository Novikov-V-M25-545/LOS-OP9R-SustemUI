package com.android.systemui.media.dialog;

import android.media.AudioManager;
import android.util.Log;
import android.view.View;
import com.android.systemui.media.dialog.MediaOutputAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public /* synthetic */ MediaOutputAdapter.MediaDeviceViewHolder f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaOutputAdapter.MediaDeviceViewHolder mediaDeviceViewHolder = this.f$0;
        MediaSwitchingController mediaSwitchingController = ((MediaOutputAdapterBase$MediaDeviceViewHolderBase) mediaDeviceViewHolder).this$0.mController;
        if (mediaSwitchingController.mAudioManager.getMutingExpectedDevice() != null) {
            try {
                synchronized (mediaSwitchingController.mMediaDevicesLock) {
                    mediaSwitchingController.mOutputMediaItemListProxy.removeMutingExpectedDevices();
                }
                AudioManager audioManager = mediaSwitchingController.mAudioManager;
                audioManager.cancelMuteAwaitConnection(audioManager.getMutingExpectedDevice());
            } catch (Exception unused) {
                Log.d("MediaSwitchingController", "Unable to cancel mute await connection");
            }
        }
        ((MediaOutputAdapterBase$MediaDeviceViewHolderBase) mediaDeviceViewHolder).this$0.notifyDataSetChanged();
    }
}
