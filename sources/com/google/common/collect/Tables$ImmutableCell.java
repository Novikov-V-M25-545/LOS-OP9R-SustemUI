package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class Tables$ImmutableCell extends Tables$AbstractCell implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object columnKey;
    private final Object rowKey;
    private final Object value;

    public Tables$ImmutableCell(Object obj, Object obj2, Object obj3) {
        this.rowKey = obj;
        this.columnKey = obj2;
        this.value = obj3;
    }

    @Override // com.google.common.collect.Tables$AbstractCell
    public final Object getColumnKey() {
        return this.columnKey;
    }

    @Override // com.google.common.collect.Tables$AbstractCell
    public final Object getRowKey() {
        return this.rowKey;
    }

    @Override // com.google.common.collect.Tables$AbstractCell
    public final Object getValue() {
        return this.value;
    }
}
