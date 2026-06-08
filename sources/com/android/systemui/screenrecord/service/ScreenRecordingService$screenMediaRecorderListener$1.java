package com.android.systemui.screenrecord.service;

import com.android.systemui.screenrecord.ScreenMediaRecorder;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingService$screenMediaRecorderListener$1 implements ScreenMediaRecorder.ScreenMediaRecorderListener {
    public /* synthetic */ ScreenRecordingService this$0;

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onInfo(int i) {
        ScreenRecordingService screenRecordingService = this.this$0;
        ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2 screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2 = new ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2();
        screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2.f$0 = screenRecordingService;
        VarHandle.storeStoreFence();
        int i2 = ScreenRecordingService.$r8$clinit;
        screenRecordingService.launchCallbackAction(screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStarted() {
        ScreenRecordingService screenRecordingService = this.this$0;
        ScreenRecordingService$$ExternalSyntheticLambda0 screenRecordingService$$ExternalSyntheticLambda0 = new ScreenRecordingService$$ExternalSyntheticLambda0(1);
        int i = ScreenRecordingService.$r8$clinit;
        screenRecordingService.launchCallbackAction(screenRecordingService$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStopped(int i) {
        ScreenRecordingService screenRecordingService = this.this$0;
        ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda0 screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda0 = new ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda0();
        screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        int i2 = ScreenRecordingService.$r8$clinit;
        screenRecordingService.launchCallbackAction(screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda0);
    }
}
