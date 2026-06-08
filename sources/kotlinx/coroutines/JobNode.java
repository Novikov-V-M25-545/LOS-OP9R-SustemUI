package kotlinx.coroutines;

import java.lang.invoke.VarHandle;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.Removed;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class JobNode extends LockFreeLinkedListNode implements DisposableHandle, Incomplete {
    public JobSupport job;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        Object obj;
        Object obj2;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Removed removed;
        AtomicRef atomicRef;
        AtomicRef atomicRef2;
        Empty empty;
        JobSupport jobSupport = this.job;
        if (jobSupport == null) {
            jobSupport = null;
        }
        do {
            obj = jobSupport._state.value;
            if (!(obj instanceof JobNode)) {
                if (!(obj instanceof Incomplete) || ((Incomplete) obj).getList() == null) {
                    return;
                }
                do {
                    obj2 = this._next.value;
                    if (obj2 instanceof Removed) {
                        return;
                    }
                    if (obj2 == this) {
                        return;
                    }
                    lockFreeLinkedListNode = (LockFreeLinkedListNode) obj2;
                    removed = (Removed) lockFreeLinkedListNode._removedRef.value;
                    if (removed == null) {
                        removed = new Removed();
                        removed.ref = lockFreeLinkedListNode;
                        VarHandle.storeStoreFence();
                        lockFreeLinkedListNode._removedRef.lazySet(removed);
                    }
                    atomicRef = this._next;
                    atomicRef.getClass();
                } while (!AtomicRef.FU.compareAndSet(atomicRef, obj2, removed));
                lockFreeLinkedListNode.correctPrev();
                return;
            }
            if (obj != this) {
                return;
            }
            atomicRef2 = jobSupport._state;
            empty = JobSupportKt.EMPTY_ACTIVE;
            atomicRef2.getClass();
        } while (!AtomicRef.FU.compareAndSet(atomicRef2, obj, empty));
    }

    @Override // kotlinx.coroutines.Incomplete
    public final NodeList getList() {
        return null;
    }

    public abstract boolean getOnCancelling();

    public abstract void invoke(Throwable th);

    @Override // kotlinx.coroutines.Incomplete
    public final boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public final String toString() {
        String simpleName = getClass().getSimpleName();
        String hexAddress = DebugStringsKt.getHexAddress(this);
        JobSupport jobSupport = this.job;
        if (jobSupport == null) {
            jobSupport = null;
        }
        return simpleName + "@" + hexAddress + "[job@" + DebugStringsKt.getHexAddress(jobSupport) + "]";
    }
}
