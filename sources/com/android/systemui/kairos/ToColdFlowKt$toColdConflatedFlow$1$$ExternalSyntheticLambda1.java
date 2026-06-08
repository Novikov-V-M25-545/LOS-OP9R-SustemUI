package com.android.systemui.kairos;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ProducerScope producerScope = this.f$0;
        switch (i) {
            case 0:
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(obj2);
                break;
            default:
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
