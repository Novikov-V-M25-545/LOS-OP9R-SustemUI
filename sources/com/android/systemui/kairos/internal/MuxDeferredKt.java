package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;
import kotlin.sequences.TransformingIndexedSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MuxDeferredKt {
    public static final SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 asIterableWithIndex(Iterable iterable) {
        CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(iterable);
        MuxDeferredKt$$ExternalSyntheticLambda0 muxDeferredKt$$ExternalSyntheticLambda0 = new MuxDeferredKt$$ExternalSyntheticLambda0();
        TransformingIndexedSequence transformingIndexedSequence = new TransformingIndexedSequence();
        transformingIndexedSequence.sequence = collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence;
        transformingIndexedSequence.transformer = muxDeferredKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 = new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1();
        sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = transformingIndexedSequence;
        VarHandle.storeStoreFence();
        return sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;
    }

    public static final MuxLifecycle switchDeferredImpl(NameData nameData, Function1 function1, Function1 function12, MutableMapK.Factory factory) {
        MuxDeferredActivator muxDeferredActivator = new MuxDeferredActivator();
        muxDeferredActivator.nameData = nameData;
        muxDeferredActivator.getStorage = function1;
        muxDeferredActivator.storeFactory = factory;
        muxDeferredActivator.getPatches = function12;
        TaggingKt.forceInit(nameData);
        VarHandle.storeStoreFence();
        return new MuxLifecycle(new MuxLifecycleState.Inactive(muxDeferredActivator));
    }
}
