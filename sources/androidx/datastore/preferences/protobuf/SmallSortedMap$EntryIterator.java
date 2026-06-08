package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SmallSortedMap$EntryIterator implements Iterator {
    public Iterator lazyOverflowIterator;
    public boolean nextCalledBeforeRemove;
    public int pos;
    public /* synthetic */ SmallSortedMap$1 this$0;

    public final Iterator getOverflowIterator() {
        if (this.lazyOverflowIterator == null) {
            this.lazyOverflowIterator = this.this$0.overflowEntries.entrySet().iterator();
        }
        return this.lazyOverflowIterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.pos + 1 < this.this$0.entryList.size() || (!this.this$0.overflowEntries.isEmpty() && getOverflowIterator().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.nextCalledBeforeRemove = true;
        int i = this.pos + 1;
        this.pos = i;
        return i < this.this$0.entryList.size() ? (Map.Entry) this.this$0.entryList.get(this.pos) : (Map.Entry) getOverflowIterator().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.nextCalledBeforeRemove) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.nextCalledBeforeRemove = false;
        SmallSortedMap$1 smallSortedMap$1 = this.this$0;
        int i = SmallSortedMap$1.$r8$clinit;
        smallSortedMap$1.checkMutable();
        if (this.pos >= this.this$0.entryList.size()) {
            getOverflowIterator().remove();
            return;
        }
        SmallSortedMap$1 smallSortedMap$12 = this.this$0;
        int i2 = this.pos;
        this.pos = i2 - 1;
        smallSortedMap$12.removeArrayEntryAt(i2);
    }
}
