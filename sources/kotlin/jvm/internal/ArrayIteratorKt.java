package kotlin.jvm.internal;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ArrayIteratorKt {
    public static final ArrayIterator iterator(Object[] objArr) {
        ArrayIterator arrayIterator = new ArrayIterator();
        arrayIterator.array = objArr;
        VarHandle.storeStoreFence();
        return arrayIterator;
    }
}
