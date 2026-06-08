package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlexClockController$initialize$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((ClockEventListener) obj).mo861onBoundsChanged6Tt3RLE(this.f$0, false);
                break;
            case 1:
                ((ClockEventListener) obj).mo862onMaxSizeChangedwKagnMU(this.f$0, false);
                break;
            case 2:
                ((ClockEventListener) obj).mo861onBoundsChanged6Tt3RLE(this.f$0, true);
                break;
            default:
                ((ClockEventListener) obj).mo862onMaxSizeChangedwKagnMU(this.f$0, true);
                break;
        }
        return Unit.INSTANCE;
    }
}
