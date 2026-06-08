package com.android.systemui.shade;

import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NPVCDownEventState$Buffer$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NPVCDownEventState nPVCDownEventState = new NPVCDownEventState();
        nPVCDownEventState.timeStamp = 0L;
        nPVCDownEventState.x = 0.0f;
        nPVCDownEventState.y = 0.0f;
        nPVCDownEventState.qsTouchAboveFalsingThreshold = false;
        nPVCDownEventState.dozing = false;
        nPVCDownEventState.collapsed = false;
        nPVCDownEventState.canCollapseOnQQS = false;
        nPVCDownEventState.listenForHeadsUp = false;
        nPVCDownEventState.allowExpandForSmallExpansion = false;
        nPVCDownEventState.touchSlopExceededBeforeDown = false;
        nPVCDownEventState.lastEventSynthesized = false;
        NPVCDownEventState$$ExternalSyntheticLambda0 nPVCDownEventState$$ExternalSyntheticLambda0 = new NPVCDownEventState$$ExternalSyntheticLambda0();
        nPVCDownEventState$$ExternalSyntheticLambda0.f$0 = nPVCDownEventState;
        VarHandle.storeStoreFence();
        nPVCDownEventState.asStringList$delegate = LazyKt__LazyJVMKt.lazy(nPVCDownEventState$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        return nPVCDownEventState;
    }
}
