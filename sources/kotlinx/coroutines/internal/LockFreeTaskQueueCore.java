package kotlinx.coroutines.internal;

import java.lang.invoke.VarHandle;
import kotlinx.atomicfu.AtomicArray;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicFU_commonKt;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockFreeTaskQueueCore {
    public static final Symbol REMOVE_FROZEN = new Symbol("REMOVE_FROZEN");
    public final AtomicRef _next = AtomicFU.atomic((Object) null);
    public final AtomicLong _state = AtomicFU.atomic(0L);
    public final AtomicArray array;
    public final int capacity;
    public final int mask;
    public final boolean singleConsumer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Placeholder {
        public int index;
    }

    public LockFreeTaskQueueCore(int i, boolean z) {
        this.capacity = i;
        this.singleConsumer = z;
        int i2 = i - 1;
        this.mask = i2;
        this.array = AtomicFU_commonKt.atomicArrayOfNulls(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int addLast(Object obj) {
        LockFreeTaskQueueCore next = this;
        AtomicLong atomicLong = next._state;
        while (true) {
            long j = atomicLong.value;
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = next.mask;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            if (!next.singleConsumer) {
                if (next.array.array[i2 & i3].value != null) {
                    int i4 = next.capacity;
                    if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                        return 1;
                    }
                }
            }
            AtomicLong atomicLong2 = next._state;
            long j2 = ((long) ((i2 + 1) & 1073741823)) << 30;
            atomicLong2.getClass();
            if (AtomicLong.FU.compareAndSet(atomicLong2, j, j2 | ((-1152921503533105153L) & j))) {
                next.array.array[i2 & i3].value = obj;
                while ((next._state.value & 1152921504606846976L) != 0) {
                    next = next.next();
                    Object obj2 = next.array.array[next.mask & i2].value;
                    if ((obj2 instanceof Placeholder) && ((Placeholder) obj2).index == i2) {
                        next.array.array[next.mask & i2].value = obj;
                    } else {
                        next = null;
                    }
                    if (next == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    public final boolean close() {
        long j;
        AtomicLong atomicLong = this._state;
        do {
            j = atomicLong.value;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!AtomicLong.FU.compareAndSet(atomicLong, j, 2305843009213693952L | j));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object, kotlinx.coroutines.internal.LockFreeTaskQueueCore$Placeholder] */
    public final LockFreeTaskQueueCore next() {
        long j;
        AtomicLong atomicLong = this._state;
        while (true) {
            j = atomicLong.value;
            if ((j & 1152921504606846976L) != 0) {
                break;
            }
            long j2 = 1152921504606846976L | j;
            if (AtomicLong.FU.compareAndSet(atomicLong, j, j2)) {
                j = j2;
                break;
            }
        }
        AtomicRef atomicRef = this._next;
        while (true) {
            LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) atomicRef.value;
            if (lockFreeTaskQueueCore != null) {
                return lockFreeTaskQueueCore;
            }
            AtomicRef atomicRef2 = this._next;
            LockFreeTaskQueueCore lockFreeTaskQueueCore2 = new LockFreeTaskQueueCore(this.capacity * 2, this.singleConsumer);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.mask;
                int i4 = i & i3;
                if (i4 != (i3 & i2)) {
                    Object placeholder = this.array.array[i4].value;
                    if (placeholder == 0) {
                        placeholder = new Placeholder();
                        placeholder.index = i;
                        VarHandle.storeStoreFence();
                    }
                    AtomicArray atomicArray = lockFreeTaskQueueCore2.array;
                    atomicArray.array[lockFreeTaskQueueCore2.mask & i].value = placeholder;
                    i++;
                }
            }
            lockFreeTaskQueueCore2._state.value = (-1152921504606846977L) & j;
            atomicRef2.compareAndSet(null, lockFreeTaskQueueCore2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeFirstOrNull() {
        /*
            r30 = this;
            r0 = r30
            kotlinx.atomicfu.AtomicLong r1 = r0._state
        L4:
            long r4 = r1.value
            r8 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r2 = r4 & r8
            r10 = 0
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 == 0) goto L13
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.REMOVE_FROZEN
            return r0
        L13:
            r12 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r2 = r4 & r12
            int r14 = (int) r2
            r2 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r2 = r2 & r4
            r6 = 30
            long r2 = r2 >> r6
            int r2 = (int) r2
            int r3 = r0.mask
            r2 = r2 & r3
            r3 = r3 & r14
            r15 = 0
            if (r2 != r3) goto L2b
            goto L3e
        L2b:
            kotlinx.atomicfu.AtomicArray r2 = r0.array
            kotlinx.atomicfu.AtomicRef[] r2 = r2.array
            r2 = r2[r3]
            java.lang.Object r2 = r2.value
            if (r2 != 0) goto L3a
            boolean r2 = r0.singleConsumer
            if (r2 == 0) goto L4
            goto L3e
        L3a:
            boolean r3 = r2 instanceof kotlinx.coroutines.internal.LockFreeTaskQueueCore.Placeholder
            if (r3 == 0) goto L3f
        L3e:
            return r15
        L3f:
            int r3 = r14 + 1
            r6 = 1073741823(0x3fffffff, float:1.9999999)
            r3 = r3 & r6
            kotlinx.atomicfu.AtomicLong r6 = r0._state
            r16 = -1073741824(0xffffffffc0000000, double:NaN)
            long r18 = r4 & r16
            r20 = r8
            long r8 = (long) r3
            long r18 = r18 | r8
            r6.getClass()
            r3 = r2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.atomicfu.AtomicLong.FU
            r28 = r18
            r18 = r3
            r3 = r6
            r6 = r28
            boolean r2 = r2.compareAndSet(r3, r4, r6)
            if (r2 == 0) goto L70
            kotlinx.atomicfu.AtomicArray r1 = r0.array
            int r0 = r0.mask
            r0 = r0 & r14
            kotlinx.atomicfu.AtomicRef[] r1 = r1.array
            r0 = r1[r0]
            r0.value = r15
            return r18
        L70:
            boolean r2 = r0.singleConsumer
            if (r2 == 0) goto L4
            r2 = r0
        L75:
            kotlinx.atomicfu.AtomicLong r3 = r2._state
        L77:
            long r0 = r3.value
            long r4 = r0 & r12
            int r4 = (int) r4
            long r5 = r0 & r20
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 == 0) goto L88
            kotlinx.coroutines.internal.LockFreeTaskQueueCore r0 = r2.next()
            r2 = r0
            goto La9
        L88:
            kotlinx.atomicfu.AtomicLong r5 = r2._state
            long r6 = r0 & r16
            long r26 = r6 | r8
            r5.getClass()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r22 = kotlinx.atomicfu.AtomicLong.FU
            r24 = r0
            r23 = r5
            boolean r0 = r22.compareAndSet(r23, r24, r26)
            if (r0 == 0) goto L77
            kotlinx.atomicfu.AtomicArray r0 = r2.array
            int r1 = r2.mask
            r1 = r1 & r4
            kotlinx.atomicfu.AtomicRef[] r0 = r0.array
            r0 = r0[r1]
            r0.value = r15
            r2 = r15
        La9:
            if (r2 != 0) goto L75
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeTaskQueueCore.removeFirstOrNull():java.lang.Object");
    }
}
