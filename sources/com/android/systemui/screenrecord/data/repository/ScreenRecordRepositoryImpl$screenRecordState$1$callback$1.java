package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordRepositoryImpl$screenRecordState$1$callback$1 implements ScreenRecordUxController.StateChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ ScreenRecordRepositoryImpl this$0;

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onCountdown(long j) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new ScreenRecordModel.Starting(j));
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onCountdownEnd() {
        ScreenRecordRepositoryImpl screenRecordRepositoryImpl = this.this$0;
        if (screenRecordRepositoryImpl.screenRecordUxController.isRecording() || screenRecordRepositoryImpl.screenRecordUxController.isStarting()) {
            return;
        }
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(ScreenRecordModel.DoingNothing.INSTANCE);
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onRecordingEnd() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(ScreenRecordModel.DoingNothing.INSTANCE);
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onRecordingStart() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(ScreenRecordModel.Recording.INSTANCE);
    }
}
