package com.android.systemui.kairos.internal.store;

import com.android.systemui.kairos.internal.store.MutableMapK;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractMutableMap;
import kotlin.collections.AbstractMutableSet;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MutableArrayMapK extends AbstractMutableMap implements MutableMapK {
    public final MutableArrayMapK$entries$1 entries = new AbstractMutableSet() { // from class: com.android.systemui.kairos.internal.store.MutableArrayMapK$entries$1
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (Intrinsics.areEqual(this.this$0.storage[((Number) entry.getKey()).intValue()], entry)) {
                return false;
            }
            this.this$0.storage[((Number) entry.getKey()).intValue()] = entry;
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
            MutableArrayMapK mutableArrayMapK = this.this$0;
            int length = mutableArrayMapK.storage.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (mutableArrayMapK.storage[i2] != null) {
                    i++;
                }
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            MutableArrayMapK mutableArrayMapK = this.this$0;
            MutableArrayMapK$entries$1$iterator$1 mutableArrayMapK$entries$1$iterator$1 = new MutableArrayMapK$entries$1$iterator$1();
            mutableArrayMapK$entries$1$iterator$1.this$0 = mutableArrayMapK;
            mutableArrayMapK$entries$1$iterator$1.cursor = -1;
            mutableArrayMapK$entries$1$iterator$1.nextIndex = -1;
            VarHandle.storeStoreFence();
            return mutableArrayMapK$entries$1$iterator$1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (TypeIntrinsics.isMutableMapEntry(obj)) {
                return super.remove((Map.Entry) obj);
            }
            return false;
        }
    };
    public final Map.Entry[] storage;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements MutableMapK.Factory {
        @Override // com.android.systemui.kairos.internal.store.MutableMapK.Factory
        public final MutableMapK create(Integer num) {
            if (num != null) {
                return new MutableArrayMapK(num.intValue());
            }
            throw new IllegalStateException("Cannot use ArrayMapK with null capacity.");
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.kairos.internal.store.MutableArrayMapK$entries$1] */
    public MutableArrayMapK(int i) {
        this.storage = new Map.Entry[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Integer) {
            return super.containsKey(Integer.valueOf(((Number) obj).intValue()));
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof Integer) {
            return super.get(Integer.valueOf(((Number) obj).intValue()));
        }
        return null;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set getEntries() {
        return this.entries;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Integer) ? obj2 : super.getOrDefault(Integer.valueOf(((Number) obj).intValue()), obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Map.Entry entry = this.storage[iIntValue];
        Object value = entry != null ? entry.getValue() : null;
        this.storage[iIntValue] = new StoreEntry(Integer.valueOf(iIntValue), obj2);
        return value;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final MapK readOnlyCopy() {
        int length = this.storage.length;
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        for (int i = 0; i < length; i++) {
            Map.Entry entry = this.storage[i];
            if (entry != null) {
                listBuilderCreateListBuilder.add(new StoreEntry(entry.getKey(), entry.getValue()));
            }
        }
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        ArrayMapK arrayMapK = new ArrayMapK();
        arrayMapK.unwrapped = listBuilderBuild;
        ArrayMapK$entries$1 arrayMapK$entries$1 = new ArrayMapK$entries$1();
        arrayMapK$entries$1.this$0 = arrayMapK;
        VarHandle.storeStoreFence();
        arrayMapK.entries = arrayMapK$entries$1;
        VarHandle.storeStoreFence();
        return arrayMapK;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof Integer) {
            return super.remove(Integer.valueOf(((Number) obj).intValue()));
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (obj instanceof Integer) {
            return super.remove(Integer.valueOf(((Number) obj).intValue()), obj2);
        }
        return false;
    }
}
