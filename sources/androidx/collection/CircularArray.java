package androidx.collection;

import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CircularArray {
    public int capacityBitmask;
    public Object[] elements;
    public int head;
    public int tail;

    public final void addLast(Object obj) {
        Object[] objArr = this.elements;
        int i = this.tail;
        objArr[i] = obj;
        int i2 = this.capacityBitmask & (i + 1);
        this.tail = i2;
        if (i2 == this.head) {
            Object[] objArr2 = this.elements;
            int length = objArr2.length;
            int i3 = this.head;
            int i4 = length - i3;
            int i5 = length << 1;
            if (i5 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            Object[] objArr3 = new Object[i5];
            ArraysKt.copyInto(0, i3, length, objArr2, objArr3);
            ArraysKt.copyInto(i4, 0, this.head, this.elements, objArr3);
            this.elements = objArr3;
            this.head = 0;
            this.tail = length;
            this.capacityBitmask = i5 - 1;
        }
    }

    public final int size() {
        return this.capacityBitmask & (this.tail - this.head);
    }
}
