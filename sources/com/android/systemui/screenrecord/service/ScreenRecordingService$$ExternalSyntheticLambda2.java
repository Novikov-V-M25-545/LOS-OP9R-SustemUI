package com.android.systemui.screenrecord.service;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordingService$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ ScreenRecordingService f$0;
    public /* synthetic */ Intent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScreenRecordingService screenRecordingService = this.f$0;
        Intent intent = this.f$1;
        int i = ScreenRecordingService.$r8$clinit;
        ((IScreenRecordingServiceCallback) obj).onRecordingInterrupted(screenRecordingService.getUserId(), intent.getIntExtra("com.android.systemui.screenrecord.ScreenRecordingService.EXTRA_STOP_REASON", 0));
        return Unit.INSTANCE;
    }
}
