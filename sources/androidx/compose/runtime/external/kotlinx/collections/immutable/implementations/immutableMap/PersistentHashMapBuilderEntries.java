package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractMutableSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PersistentHashMapBuilderEntries extends AbstractMutableSet {
    public final PersistentHashMapBuilder builder;

    public PersistentHashMapBuilderEntries(PersistentHashMapBuilder persistentHashMapBuilder) {
        this.builder = persistentHashMapBuilder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.builder.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.builder.get(entry.getKey());
        return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && this.builder.containsKey(entry.getKey());
    }

    @Override // kotlin.collections.AbstractMutableSet
    public final int getSize() {
        return this.builder.getSize();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        PersistentHashMapBuilder persistentHashMapBuilder = this.builder;
        PersistentHashMapBuilderEntriesIterator persistentHashMapBuilderEntriesIterator = new PersistentHashMapBuilderEntriesIterator();
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr = new TrieNodeBaseIterator[8];
        for (int i = 0; i < 8; i++) {
            TrieNodeMutableEntriesIterator trieNodeMutableEntriesIterator = new TrieNodeMutableEntriesIterator();
            trieNodeMutableEntriesIterator.parentIterator = persistentHashMapBuilderEntriesIterator;
            VarHandle.storeStoreFence();
            trieNodeBaseIteratorArr[i] = trieNodeMutableEntriesIterator;
        }
        persistentHashMapBuilderEntriesIterator.base = new PersistentHashMapBuilderBaseIterator(persistentHashMapBuilder, trieNodeBaseIteratorArr);
        VarHandle.storeStoreFence();
        return persistentHashMapBuilderEntriesIterator;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.builder.remove(entry.getKey(), entry.getValue());
    }
}
