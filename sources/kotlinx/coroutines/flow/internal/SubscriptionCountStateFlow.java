package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SubscriptionCountStateFlow extends SharedFlowImpl implements StateFlow {
    @Override // kotlinx.coroutines.flow.StateFlow
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.buffer;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.replayIndex + ((long) ((int) ((getHead() + ((long) this.bufferSize)) - this.replayIndex)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void increment(int i) {
        synchronized (this) {
            Object[] objArr = this.buffer;
            objArr.getClass();
            tryEmit(Integer.valueOf(((Number) objArr[((int) ((this.replayIndex + ((long) ((int) ((getHead() + ((long) this.bufferSize)) - this.replayIndex)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
