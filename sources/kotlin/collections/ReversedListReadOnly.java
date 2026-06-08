package kotlin.collections;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReversedListReadOnly extends AbstractList {
    public List delegate;

    /* JADX INFO: renamed from: kotlin.collections.ReversedListReadOnly$listIterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ListIterator, KMappedMarker {
        public ListIterator delegateIterator;
        public /* synthetic */ ReversedListReadOnly this$0;

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.delegateIterator.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.delegateIterator.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.delegateIterator.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            ReversedListReadOnly reversedListReadOnly = this.this$0;
            return CollectionsKt__CollectionsKt.getLastIndex(reversedListReadOnly) - this.delegateIterator.previousIndex();
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            return this.delegateIterator.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            ReversedListReadOnly reversedListReadOnly = this.this$0;
            return CollectionsKt__CollectionsKt.getLastIndex(reversedListReadOnly) - this.delegateIterator.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        List list = this.delegate;
        if (i >= 0 && i <= CollectionsKt__CollectionsKt.getLastIndex(this)) {
            return list.get(CollectionsKt__CollectionsKt.getLastIndex(this) - i);
        }
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "Element index ", " must be in range [");
        sbM.append(new IntRange(0, CollectionsKt__CollectionsKt.getLastIndex(this), 1));
        sbM.append("].");
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.delegate.size();
    }

    @Override // kotlin.collections.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        List list = this.delegate;
        if (i >= 0 && i <= size()) {
            anonymousClass1.delegateIterator = list.listIterator(size() - i);
            VarHandle.storeStoreFence();
            return anonymousClass1;
        }
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "Position index ", " must be in range [");
        sbM.append(new IntRange(0, size(), 1));
        sbM.append("].");
        throw new IndexOutOfBoundsException(sbM.toString());
    }
}
