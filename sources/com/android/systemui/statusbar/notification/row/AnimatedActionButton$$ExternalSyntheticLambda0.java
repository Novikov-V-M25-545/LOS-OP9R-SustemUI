package com.android.systemui.statusbar.notification.row;

import com.android.internal.jank.InteractionJankMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AnimatedActionButton$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ InteractionJankMonitor f$0;
    public /* synthetic */ AnimatedActionButton f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InteractionJankMonitor interactionJankMonitor = this.f$0;
        AnimatedActionButton animatedActionButton = this.f$1;
        int i = AnimatedActionButton.$r8$clinit;
        interactionJankMonitor.begin(animatedActionButton, 131);
        return Unit.INSTANCE;
    }
}
