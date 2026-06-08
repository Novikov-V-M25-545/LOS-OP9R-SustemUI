package com.android.systemui.kairos.internal.store;

import com.android.systemui.kairos.internal.store.MutableMapK;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HashMapK implements MutableMapK, Map, KMutableMap {
    public HashMap storage;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements MutableMapK.Factory {
        @Override // com.android.systemui.kairos.internal.store.MutableMapK.Factory
        public final MutableMapK create(Integer num) {
            HashMap map = num != null ? new HashMap(num.intValue()) : new HashMap();
            HashMapK hashMapK = new HashMapK();
            hashMapK.storage = map;
            VarHandle.storeStoreFence();
            return hashMapK;
        }
    }

    @Override // java.util.Map
    public final void clear() {
        this.storage.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.storage.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.storage.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.storage.entrySet();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.storage.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.storage.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.storage.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.storage.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.storage.putAll(map);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final MapK readOnlyCopy() {
        Map map = MapsKt.toMap(this.storage);
        MapHolder mapHolder = new MapHolder();
        mapHolder.unwrapped = map;
        VarHandle.storeStoreFence();
        return mapHolder;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.storage.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.storage.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.storage.values();
    }
}
