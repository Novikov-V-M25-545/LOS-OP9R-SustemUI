package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractMap implements Map, KMappedMarker {
    public volatile AbstractMap$keys$1 _keys;
    public volatile AnonymousClass1 _values;

    /* JADX INFO: renamed from: kotlin.collections.AbstractMap$values$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AbstractCollection {
        public /* synthetic */ AbstractMap this$0;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return this.this$0.containsValue(obj);
        }

        @Override // kotlin.collections.AbstractCollection
        public final int getSize() {
            return this.this$0.getSize();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            Iterator it = this.this$0.getEntries().iterator();
            AbstractMap$keys$1$iterator$1 abstractMap$keys$1$iterator$1 = new AbstractMap$keys$1$iterator$1(1);
            abstractMap$keys$1$iterator$1.$entryIterator = it;
            VarHandle.storeStoreFence();
            return abstractMap$keys$1$iterator$1;
        }
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return implFindEntry(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set entries = getEntries();
        if ((entries instanceof Collection) && entries.isEmpty()) {
            return false;
        }
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (getSize() != map.size()) {
            return false;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : setEntrySet) {
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = get(key);
                if (Intrinsics.areEqual(value, obj2) && (obj2 != null || containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        Map.Entry entryImplFindEntry = implFindEntry(obj);
        if (entryImplFindEntry != null) {
            return entryImplFindEntry.getValue();
        }
        return null;
    }

    public abstract Set getEntries();

    public Set getKeys() {
        if (this._keys == null) {
            AbstractMap$keys$1 abstractMap$keys$1 = new AbstractMap$keys$1();
            abstractMap$keys$1.this$0 = this;
            VarHandle.storeStoreFence();
            this._keys = abstractMap$keys$1;
        }
        AbstractMap$keys$1 abstractMap$keys$12 = this._keys;
        abstractMap$keys$12.getClass();
        return abstractMap$keys$12;
    }

    public int getSize() {
        return getEntries().size();
    }

    public Collection getValues() {
        if (this._values == null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this._values = anonymousClass1;
        }
        AnonymousClass1 anonymousClass12 = this._values;
        anonymousClass12.getClass();
        return anonymousClass12;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return getEntries().hashCode();
    }

    public final Map.Entry implFindEntry(Object obj) {
        Object next;
        Iterator it = getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Map.Entry) next).getKey(), obj)) {
                break;
            }
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return getSize() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return getKeys();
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
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    public final String toString() {
        Set entries = getEntries();
        AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0();
        abstractMap$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return CollectionsKt.joinToString$default(entries, ", ", "{", "}", abstractMap$$ExternalSyntheticLambda0, 24);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return getValues();
    }
}
