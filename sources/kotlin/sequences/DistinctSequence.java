package kotlin.sequences;

import androidx.compose.runtime.saveable.SaverKt$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DistinctSequence implements Sequence {
    public SaverKt$$ExternalSyntheticLambda1 keySelector;
    public Sequence source;

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        Iterator it = this.source.iterator();
        SaverKt$$ExternalSyntheticLambda1 saverKt$$ExternalSyntheticLambda1 = this.keySelector;
        DistinctIterator distinctIterator = new DistinctIterator();
        distinctIterator.source = it;
        distinctIterator.keySelector = saverKt$$ExternalSyntheticLambda1;
        distinctIterator.observed = new HashSet();
        VarHandle.storeStoreFence();
        return distinctIterator;
    }
}
