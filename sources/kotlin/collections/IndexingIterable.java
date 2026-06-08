package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IndexingIterable implements Iterable, KMappedMarker {
    public Function0 iteratorFactory;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = (Iterator) this.iteratorFactory.invoke();
        IndexingIterator indexingIterator = new IndexingIterator();
        indexingIterator.iterator = it;
        VarHandle.storeStoreFence();
        return indexingIterator;
    }
}
