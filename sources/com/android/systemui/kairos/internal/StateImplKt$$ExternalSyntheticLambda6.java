package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StateImplKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return MuxDeferredKt.asIterableWithIndex((Iterable) ((Init) obj2).connect((NetworkScope) obj));
            case 1:
                TransformingSequence transformingSequence = new TransformingSequence(CollectionsKt.asSequence((Iterable) ((Init) obj2).connect((EvalScope) obj)), new StateImplKt$$ExternalSyntheticLambda12(1));
                SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 = new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1();
                sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = transformingSequence;
                VarHandle.storeStoreFence();
                return sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;
            default:
                return (StateImpl) obj2;
        }
    }
}
