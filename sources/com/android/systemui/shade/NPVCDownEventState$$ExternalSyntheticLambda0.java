package com.android.systemui.shade;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NPVCDownEventState$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NPVCDownEventState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NPVCDownEventState nPVCDownEventState = this.f$0;
        return Arrays.asList(NPVCDownEventStateKt.DATE_FORMAT.format(Long.valueOf(nPVCDownEventState.timeStamp)), String.valueOf(nPVCDownEventState.x), String.valueOf(nPVCDownEventState.y), String.valueOf(nPVCDownEventState.qsTouchAboveFalsingThreshold), String.valueOf(nPVCDownEventState.dozing), String.valueOf(nPVCDownEventState.collapsed), String.valueOf(nPVCDownEventState.canCollapseOnQQS), String.valueOf(nPVCDownEventState.listenForHeadsUp), String.valueOf(nPVCDownEventState.allowExpandForSmallExpansion), String.valueOf(nPVCDownEventState.touchSlopExceededBeforeDown), String.valueOf(nPVCDownEventState.lastEventSynthesized));
    }
}
