package kotlin.sequences;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SequencesKt___SequencesKt$sortedWith$1 implements Sequence {
    public /* synthetic */ Comparator $comparator;
    public /* synthetic */ Sequence $this_sortedWith;

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        Sequence sequence = this.$this_sortedWith;
        ArrayList arrayList = new ArrayList();
        Iterator it = sequence.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, this.$comparator);
        return arrayList.iterator();
    }
}
