package com.android.systemui.screenrecord.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ ScreenRecordingService f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((IScreenRecordingServiceCallback) obj).onRecordingInterrupted(this.f$0.getUserId(), 10);
        return Unit.INSTANCE;
    }
}
