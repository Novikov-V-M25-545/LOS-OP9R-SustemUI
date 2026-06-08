package kotlinx.atomicfu;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AtomicFU_commonKt {
    public static final AtomicArray atomicArrayOfNulls(int i) {
        AtomicArray atomicArray = new AtomicArray();
        AtomicRef[] atomicRefArr = new AtomicRef[i];
        for (int i2 = 0; i2 < i; i2++) {
            atomicRefArr[i2] = AtomicFU.atomic((Object) null);
        }
        atomicArray.array = atomicRefArr;
        VarHandle.storeStoreFence();
        return atomicArray;
    }
}
