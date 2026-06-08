package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SequencesKt__SequencesKt$sequenceOf$1$1 implements Iterator, KMappedMarker {
    public /* synthetic */ Object $element;
    public boolean _hasNext;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this._hasNext;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this._hasNext) {
            throw new NoSuchElementException();
        }
        this._hasNext = false;
        return this.$element;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
