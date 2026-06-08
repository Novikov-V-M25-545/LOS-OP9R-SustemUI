package com.android.systemui.util;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReferenceExtKt$nullableAtomicReference$1 implements ReadWriteProperty {
    public AtomicReference t;

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty kProperty, Object obj2) {
        this.t.set(obj2);
    }
}
