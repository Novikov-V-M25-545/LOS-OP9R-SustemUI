package androidx.collection;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MapWrapper implements Map, KMappedMarker {
    public Entries _entries;
    public Keys _keys;
    public Values _values;
    public MutableScatterMap parent;

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.parent.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.parent.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        Entries entries = this._entries;
        if (entries != null) {
            return entries;
        }
        MutableScatterMap mutableScatterMap = this.parent;
        Entries entries2 = new Entries();
        entries2.parent = mutableScatterMap;
        VarHandle.storeStoreFence();
        this._entries = entries2;
        return entries2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MapWrapper.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.parent, ((MapWrapper) obj).parent);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.parent.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.parent.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.parent.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        Keys keys = this._keys;
        if (keys != null) {
            return keys;
        }
        MutableScatterMap mutableScatterMap = this.parent;
        Keys keys2 = new Keys();
        keys2.parent = mutableScatterMap;
        VarHandle.storeStoreFence();
        this._keys = keys2;
        return keys2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.parent._size;
    }

    public final String toString() {
        return this.parent.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        Values values = this._values;
        if (values != null) {
            return values;
        }
        MutableScatterMap mutableScatterMap = this.parent;
        Values values2 = new Values();
        values2.parent = mutableScatterMap;
        VarHandle.storeStoreFence();
        this._values = values2;
        return values2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
