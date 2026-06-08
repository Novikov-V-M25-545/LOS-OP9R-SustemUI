package androidx.compose.runtime.snapshots;

import java.lang.invoke.VarHandle;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateMapMutableEntriesIterator extends StateMapMutableIterator implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator$next$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Map.Entry, KMutableMap.Entry {
        public Object key;
        public /* synthetic */ StateMapMutableEntriesIterator this$0;
        public Object value;

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            StateMapMutableEntriesIterator stateMapMutableEntriesIterator = this.this$0;
            if (stateMapMutableEntriesIterator.map.getReadable$runtime().modification != stateMapMutableEntriesIterator.modification) {
                throw new ConcurrentModificationException();
            }
            Object obj2 = this.value;
            stateMapMutableEntriesIterator.map.put(this.key, obj);
            this.value = obj;
            return obj2;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        advance();
        Map.Entry entry = this.current;
        if (entry == null) {
            throw new IllegalStateException();
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.key = entry.getKey();
        Map.Entry entry2 = this.current;
        entry2.getClass();
        anonymousClass1.value = entry2.getValue();
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
