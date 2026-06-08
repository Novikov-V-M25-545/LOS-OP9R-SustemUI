package kotlin.sequences;

import java.lang.invoke.VarHandle;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SequencesKt__SequenceBuilderKt {
    public static SequenceBuilderIterator iterator(Function2 function2) {
        SequenceBuilderIterator sequenceBuilderIterator = new SequenceBuilderIterator();
        sequenceBuilderIterator.nextStep = IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(sequenceBuilderIterator, sequenceBuilderIterator, function2);
        return sequenceBuilderIterator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequence(Function2 function2) {
        SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 = new SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1();
        sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1.$block$inlined = (RestrictedSuspendLambda) function2;
        VarHandle.storeStoreFence();
        return sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
    }
}
