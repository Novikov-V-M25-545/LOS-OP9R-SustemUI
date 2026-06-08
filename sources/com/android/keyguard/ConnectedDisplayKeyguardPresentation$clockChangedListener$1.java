package com.android.keyguard;

import android.content.Context;
import com.android.systemui.shared.clocks.ClockRegistry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectedDisplayKeyguardPresentation$clockChangedListener$1 implements ClockRegistry.ClockChangeListener {
    public /* synthetic */ Context $context;
    public /* synthetic */ ConnectedDisplayKeyguardPresentation this$0;

    @Override // com.android.systemui.shared.clocks.ClockRegistry.ClockChangeListener
    public final void onCurrentClockChanged() {
        ConnectedDisplayKeyguardPresentation connectedDisplayKeyguardPresentation = this.this$0;
        connectedDisplayKeyguardPresentation.setClock(connectedDisplayKeyguardPresentation.clockRegistry.createCurrentClock(this.$context));
    }
}
