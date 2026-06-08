package com.android.settingslib.volume.shared;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AudioManagerEventsReceiverImpl$events$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AudioManagerEventsReceiverImpl f$0;
    public /* synthetic */ AudioManagerEventsReceiverImpl$events$1$receiver$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AudioManagerEventsReceiverImpl audioManagerEventsReceiverImpl = this.f$0;
        audioManagerEventsReceiverImpl.context.unregisterReceiver(this.f$1);
        return Unit.INSTANCE;
    }
}
