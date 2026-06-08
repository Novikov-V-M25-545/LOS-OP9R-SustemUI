package com.android.systemui.statusbar.notification.row;

import com.android.internal.jank.InteractionJankMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AnimatedActionButton$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InteractionJankMonitor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        InteractionJankMonitor interactionJankMonitor = this.f$0;
        switch (i) {
            case 0:
                int i2 = AnimatedActionButton.$r8$clinit;
                interactionJankMonitor.end(131);
                break;
            default:
                int i3 = AnimatedActionButton.$r8$clinit;
                interactionJankMonitor.cancel(131);
                break;
        }
        return unit;
    }
}
