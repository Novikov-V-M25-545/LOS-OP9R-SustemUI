package kotlinx.coroutines.internal;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.DebugStringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LockFreeLinkedListNode {
    public final AtomicRef _next = AtomicFU.atomic(this);
    public final AtomicRef _prev = AtomicFU.atomic(this);
    public final AtomicRef _removedRef = AtomicFU.atomic((Object) null);

    /* JADX INFO: renamed from: kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends PropertyReference0Impl {
        @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
        public final Object get() {
            return this.receiver.getClass().getSimpleName();
        }
    }

    public final boolean addLast(LockFreeLinkedListNode lockFreeLinkedListNode, int i) {
        AtomicRef atomicRef;
        do {
            LockFreeLinkedListNode lockFreeLinkedListNodeCorrectPrev = correctPrev();
            if (lockFreeLinkedListNodeCorrectPrev == null) {
                Object obj = this._prev.value;
                while (true) {
                    lockFreeLinkedListNodeCorrectPrev = (LockFreeLinkedListNode) obj;
                    if (!lockFreeLinkedListNodeCorrectPrev.isRemoved()) {
                        break;
                    }
                    obj = lockFreeLinkedListNodeCorrectPrev._prev.value;
                }
            }
            if (lockFreeLinkedListNodeCorrectPrev instanceof ListClosed) {
                return (((ListClosed) lockFreeLinkedListNodeCorrectPrev).forbiddenElementsBitmask & i) == 0 && lockFreeLinkedListNodeCorrectPrev.addLast(lockFreeLinkedListNode, i);
            }
            lockFreeLinkedListNode._prev.lazySet(lockFreeLinkedListNodeCorrectPrev);
            lockFreeLinkedListNode._next.lazySet(this);
            atomicRef = lockFreeLinkedListNodeCorrectPrev._next;
            atomicRef.getClass();
        } while (!AtomicRef.FU.compareAndSet(atomicRef, this, lockFreeLinkedListNode));
        lockFreeLinkedListNode.finishAdd(this);
        return true;
    }

    public final void close(int i) {
        ListClosed listClosed = new ListClosed();
        listClosed.forbiddenElementsBitmask = i;
        VarHandle.storeStoreFence();
        addLast(listClosed, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        r5 = r3._next;
        r4 = ((kotlinx.coroutines.internal.Removed) r4).ref;
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (kotlinx.atomicfu.AtomicRef.FU.compareAndSet(r5, r2, r4) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.internal.LockFreeLinkedListNode correctPrev() {
        /*
            r8 = this;
        L0:
            kotlinx.atomicfu.AtomicRef r0 = r8._prev
            java.lang.Object r0 = r0.value
            kotlinx.coroutines.internal.LockFreeLinkedListNode r0 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r0
            r1 = 0
            r2 = r0
        L8:
            r3 = r1
        L9:
            kotlinx.atomicfu.AtomicRef r4 = r2._next
            java.lang.Object r4 = r4.value
            if (r4 != r8) goto L21
            if (r0 != r2) goto L12
            goto L20
        L12:
            kotlinx.atomicfu.AtomicRef r1 = r8._prev
            r1.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.atomicfu.AtomicRef.FU
            boolean r0 = r3.compareAndSet(r1, r0, r2)
            if (r0 != 0) goto L20
            goto L0
        L20:
            return r2
        L21:
            boolean r5 = r8.isRemoved()
            if (r5 == 0) goto L28
            return r1
        L28:
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.Removed
            if (r5 == 0) goto L49
            if (r3 == 0) goto L42
            kotlinx.atomicfu.AtomicRef r5 = r3._next
            kotlinx.coroutines.internal.Removed r4 = (kotlinx.coroutines.internal.Removed) r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = r4.ref
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = kotlinx.atomicfu.AtomicRef.FU
            boolean r2 = r6.compareAndSet(r5, r2, r4)
            if (r2 != 0) goto L40
            goto L0
        L40:
            r2 = r3
            goto L8
        L42:
            kotlinx.atomicfu.AtomicRef r2 = r2._prev
            java.lang.Object r2 = r2.value
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            goto L9
        L49:
            r3 = r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            r7 = r3
            r3 = r2
            r2 = r7
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeLinkedListNode.correctPrev():kotlinx.coroutines.internal.LockFreeLinkedListNode");
    }

    public final void finishAdd(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        AtomicRef atomicRef;
        AtomicRef atomicRef2 = lockFreeLinkedListNode._prev;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) atomicRef2.value;
            if (this._next.value != lockFreeLinkedListNode) {
                return;
            }
            atomicRef = lockFreeLinkedListNode._prev;
            atomicRef.getClass();
        } while (!AtomicRef.FU.compareAndSet(atomicRef, lockFreeLinkedListNode2, this));
        if (isRemoved()) {
            lockFreeLinkedListNode.correctPrev();
        }
    }

    public final LockFreeLinkedListNode getNextNode() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object obj = this._next.value;
        Removed removed = obj instanceof Removed ? (Removed) obj : null;
        return (removed == null || (lockFreeLinkedListNode = removed.ref) == null) ? (LockFreeLinkedListNode) obj : lockFreeLinkedListNode;
    }

    public boolean isRemoved() {
        return this._next.value instanceof Removed;
    }

    public String toString() {
        return new AnonymousClass1(this, DebugStringsKt.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + "@" + DebugStringsKt.getHexAddress(this);
    }
}
