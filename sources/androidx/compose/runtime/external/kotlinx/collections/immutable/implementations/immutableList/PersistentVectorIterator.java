package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PersistentVectorIterator extends AbstractListIterator {
    public Object[] tail;
    public TrieIterator trieIterator;

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.trieIterator.hasNext()) {
            this.index++;
            return this.trieIterator.next();
        }
        Object[] objArr = this.tail;
        int i = this.index;
        this.index = i + 1;
        return objArr[i - this.trieIterator.size];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.index;
        TrieIterator trieIterator = this.trieIterator;
        int i2 = trieIterator.size;
        if (i <= i2) {
            this.index = i - 1;
            return trieIterator.previous();
        }
        Object[] objArr = this.tail;
        int i3 = i - 1;
        this.index = i3;
        return objArr[i3 - i2];
    }
}
