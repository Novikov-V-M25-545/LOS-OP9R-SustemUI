package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractMap;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class PersistentHashMap extends AbstractMap implements Map, KMappedMarker {
    public static final PersistentHashMap EMPTY = new PersistentHashMap(TrieNode.EMPTY, 0);
    public final TrieNode node;
    public final int size;

    public PersistentHashMap(TrieNode trieNode, int i) {
        this.node = trieNode;
        this.size = i;
    }

    public PersistentHashMapBuilder builder() {
        return new PersistentHashMapBuilder(this);
    }

    public /* bridge */ PersistentHashMapBuilder builder$1() {
        return builder();
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.node.containsKey(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.node.get(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.AbstractMap
    public final Set getEntries() {
        PersistentHashMapEntries persistentHashMapEntries = new PersistentHashMapEntries();
        persistentHashMapEntries.map = this;
        VarHandle.storeStoreFence();
        return persistentHashMapEntries;
    }

    @Override // kotlin.collections.AbstractMap
    public final Set getKeys() {
        PersistentHashMapKeys persistentHashMapKeys = new PersistentHashMapKeys();
        persistentHashMapKeys.map = this;
        VarHandle.storeStoreFence();
        return persistentHashMapKeys;
    }

    @Override // kotlin.collections.AbstractMap
    public final int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractMap
    public final Collection getValues() {
        PersistentHashMapValues persistentHashMapValues = new PersistentHashMapValues();
        persistentHashMapValues.map = this;
        VarHandle.storeStoreFence();
        return persistentHashMapValues;
    }

    public final PersistentHashMap put(Object obj, Links links) {
        TrieNode.ModificationResult modificationResultPut = this.node.put(obj != null ? obj.hashCode() : 0, 0, obj, links);
        return modificationResultPut == null ? this : new PersistentHashMap(modificationResultPut.node, this.size + modificationResultPut.sizeDelta);
    }
}
