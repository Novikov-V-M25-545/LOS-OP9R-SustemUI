package com.android.systemui.kairos.internal;

import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxDeferredKt$mergeNodes$switchNode$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $storage;

    public /* synthetic */ MuxDeferredKt$mergeNodes$switchNode$1(int i, Object obj) {
        this.$r8$classId = i;
        this.$storage = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1) this.$storage;
            default:
                return (EventsImpl) this.$storage;
        }
    }
}
