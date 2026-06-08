package com.android.systemui.kairos.internal.store;

import com.android.systemui.kairos.internal.store.MutableMapK;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.AbstractMutableMap;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SingletonMapK extends AbstractMutableMap implements MutableMapK {
    public Object value = NoValue.INSTANCE;
    public final SingletonMapK$entries$1 entries = new AbstractMutableSet() { // from class: com.android.systemui.kairos.internal.store.SingletonMapK$entries$1
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (Intrinsics.areEqual(this.this$0.value, entry)) {
                return false;
            }
            this.this$0.value = entry;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (TypeIntrinsics.isMutableMapEntry(obj)) {
                return super.contains((Map.Entry) obj);
            }
            return false;
        }

        @Override // kotlin.collections.AbstractMutableSet
        public final int getSize() {
            return this.this$0.value == NoValue.INSTANCE ? 0 : 1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            SingletonMapK singletonMapK = this.this$0;
            SingletonMapK$entries$1$iterator$1 singletonMapK$entries$1$iterator$1 = new SingletonMapK$entries$1$iterator$1();
            singletonMapK$entries$1$iterator$1.this$0 = singletonMapK;
            VarHandle.storeStoreFence();
            return singletonMapK$entries$1$iterator$1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (TypeIntrinsics.isMutableMapEntry(obj)) {
                return super.remove((Map.Entry) obj);
            }
            return false;
        }
    };

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements MutableMapK.Factory {
        @Override // com.android.systemui.kairos.internal.store.MutableMapK.Factory
        public final MutableMapK create(Integer num) {
            if (num == null || num.intValue() == 0 || num.intValue() == 1) {
                return new SingletonMapK();
            }
            throw new IllegalStateException(("Can't use singleton store with capacity > 1. Got: " + num).toString());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Unit) {
            return super.containsKey((Unit) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof Unit) {
            return super.get((Unit) obj);
        }
        return null;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set getEntries() {
        return this.entries;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Unit) ? obj2 : super.getOrDefault((Unit) obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.value == NoValue.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        Object obj3 = this.value;
        Map.Entry entry = TypeIntrinsics.isMutableMapEntry(obj3) ? (Map.Entry) obj3 : null;
        Object value = entry != null ? entry.getValue() : null;
        this.value = new StoreEntry(Unit.INSTANCE, obj2);
        return value;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final MapK readOnlyCopy() {
        Object value = this.value;
        if (value != NoValue.INSTANCE) {
            value = TypeIntrinsics.asMutableMapEntry(value).getValue();
        }
        return new Single(value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Object obj2;
        NoValue noValue;
        if (!(obj instanceof Unit) || (obj2 = this.value) == (noValue = NoValue.INSTANCE)) {
            return null;
        }
        Map.Entry entryAsMutableMapEntry = TypeIntrinsics.asMutableMapEntry(obj2);
        this.value = noValue;
        return entryAsMutableMapEntry.getValue();
    }

    @Override // java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (obj instanceof Unit) {
            return super.remove((Unit) obj, obj2);
        }
        return false;
    }
}
