package com.google.common.collect;

import com.google.common.base.Supplier;
import com.google.common.collect.StandardTable;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class HashBasedTable extends StandardTable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class Factory implements Supplier, Serializable {
        private static final long serialVersionUID = 0;
        int expectedSize;

        @Override // com.google.common.base.Supplier
        public final Object get() {
            return new LinkedHashMap(Maps.capacity(this.expectedSize));
        }
    }

    public static HashBasedTable create() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Factory factory = new Factory();
        factory.expectedSize = 0;
        VarHandle.storeStoreFence();
        HashBasedTable hashBasedTable = new HashBasedTable();
        hashBasedTable.backingMap = linkedHashMap;
        hashBasedTable.factory = factory;
        return hashBasedTable;
    }

    public final boolean containsRow(Object obj) {
        boolean zContainsKey;
        if (obj != null) {
            Map map = this.backingMap;
            map.getClass();
            try {
                zContainsKey = map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                zContainsKey = false;
            }
            if (zContainsKey) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.StandardTable
    public final Object put(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        Map map = (Map) this.backingMap.get(obj);
        if (map == null) {
            map = (Map) this.factory.get();
            this.backingMap.put(obj, map);
        }
        return map.put(obj2, obj3);
    }

    @Override // com.google.common.collect.AbstractTable
    public final StandardTable.RowMap rowMap() {
        StandardTable.RowMap rowMap = this.rowMap;
        if (rowMap != null) {
            return rowMap;
        }
        StandardTable.RowMap rowMap2 = new StandardTable.RowMap(this);
        this.rowMap = rowMap2;
        return rowMap2;
    }
}
