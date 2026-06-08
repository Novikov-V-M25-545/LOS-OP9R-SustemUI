package kotlin.collections;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RingBuffer extends AbstractList implements RandomAccess {
    public final Object[] buffer;
    public final int capacity;
    public int size;
    public int startIndex;

    /* JADX INFO: renamed from: kotlin.collections.RingBuffer$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AbstractIterator {
        public int count;
        public int index;
        public /* synthetic */ RingBuffer this$0;

        @Override // kotlin.collections.AbstractIterator
        public final void computeNext() {
            int i = this.count;
            if (i == 0) {
                this.state = 2;
                return;
            }
            RingBuffer ringBuffer = this.this$0;
            Object[] objArr = ringBuffer.buffer;
            int i2 = this.index;
            this.nextValue = objArr[i2];
            this.state = 1;
            this.index = (i2 + 1) % ringBuffer.capacity;
            this.count = i - 1;
        }
    }

    public RingBuffer(int i, Object[] objArr) {
        this.buffer = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i <= objArr.length) {
            this.capacity = objArr.length;
            this.size = i;
        } else {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbM.append(objArr.length);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int size = getSize();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, size, ", size: "));
        }
        return this.buffer[(this.startIndex + i) % this.capacity];
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.count = getSize();
        anonymousClass1.index = this.startIndex;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final void removeFirst(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "n shouldn't be negative but it is ").toString());
        }
        if (i > this.size) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbM.append(this.size);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        if (i > 0) {
            int i2 = this.startIndex;
            int i3 = this.capacity;
            int i4 = (i2 + i) % i3;
            if (i2 > i4) {
                Arrays.fill(this.buffer, i2, i3, (Object) null);
                Arrays.fill(this.buffer, 0, i4, (Object) null);
            } else {
                Arrays.fill(this.buffer, i2, i4, (Object) null);
            }
            this.startIndex = i4;
            this.size -= i;
        }
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[getSize()]);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < getSize()) {
            objArr = Arrays.copyOf(objArr, getSize());
        }
        int size = getSize();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.startIndex; i2 < size && i3 < this.capacity; i3++) {
            objArr[i2] = this.buffer[i3];
            i2++;
        }
        while (i2 < size) {
            objArr[i2] = this.buffer[i];
            i2++;
            i++;
        }
        if (size < objArr.length) {
            objArr[size] = null;
        }
        return objArr;
    }
}
