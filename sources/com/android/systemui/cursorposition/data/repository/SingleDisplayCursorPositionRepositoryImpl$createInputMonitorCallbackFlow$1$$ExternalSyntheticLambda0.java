package com.android.systemui.cursorposition.data.repository;

import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ InputMonitorCompat f$0;
    public /* synthetic */ InputChannelCompat$InputEventReceiver f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InputMonitorCompat inputMonitorCompat = this.f$0;
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = this.f$1;
        inputMonitorCompat.dispose();
        inputChannelCompat$InputEventReceiver.dispose();
        return Unit.INSTANCE;
    }
}
