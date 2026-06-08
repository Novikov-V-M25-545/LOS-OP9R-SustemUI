package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TrieNodeMutableEntriesIterator extends TrieNodeBaseIterator {
    public PersistentHashMapBuilderEntriesIterator parentIterator;

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.index;
        this.index = i + 2;
        PersistentHashMapBuilderEntriesIterator persistentHashMapBuilderEntriesIterator = this.parentIterator;
        Object[] objArr = this.buffer;
        Object obj = objArr[i];
        Object obj2 = objArr[i + 1];
        MutableMapEntry mutableMapEntry = new MutableMapEntry(obj, obj2);
        mutableMapEntry.parentIterator = persistentHashMapBuilderEntriesIterator;
        mutableMapEntry.value = obj2;
        VarHandle.storeStoreFence();
        return mutableMapEntry;
    }
}
