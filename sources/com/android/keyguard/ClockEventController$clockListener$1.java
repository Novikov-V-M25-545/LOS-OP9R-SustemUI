package com.android.keyguard;

import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$clockListener$1 implements ClockEventListener {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
    /* JADX INFO: renamed from: onBoundsChanged-6Tt3RLE, reason: not valid java name */
    public final void mo861onBoundsChanged6Tt3RLE(long j, boolean z) {
        ClockEventController clockEventController = this.this$0;
        (z ? clockEventController.largeClockBounds : clockEventController.smallClockBounds).setValue(VRectF.m2480boximpl(j));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
    /* JADX INFO: renamed from: onMaxSizeChanged-wKagnMU, reason: not valid java name */
    public final void mo862onMaxSizeChangedwKagnMU(long j, boolean z) {
        ClockEventController clockEventController = this.this$0;
        (z ? clockEventController.largeClockMaxSize : clockEventController.smallClockMaxSize).setValue(VPointF.m2396boximpl(j));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
    public final void onChangeComplete() {
    }
}
