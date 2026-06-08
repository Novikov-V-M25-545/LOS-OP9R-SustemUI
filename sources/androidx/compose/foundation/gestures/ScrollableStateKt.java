package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.SnapshotStateKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollableStateKt {
    public static final DefaultScrollableState ScrollableState(Function1 function1) {
        DefaultScrollableState defaultScrollableState = new DefaultScrollableState();
        defaultScrollableState.onDelta = function1;
        DefaultScrollableState$scrollScope$1 defaultScrollableState$scrollScope$1 = new DefaultScrollableState$scrollScope$1();
        defaultScrollableState$scrollScope$1.this$0 = defaultScrollableState;
        VarHandle.storeStoreFence();
        defaultScrollableState.scrollScope = defaultScrollableState$scrollScope$1;
        defaultScrollableState.scrollMutex = new MutatorMutex();
        Boolean bool = Boolean.FALSE;
        defaultScrollableState.isScrollingState = SnapshotStateKt.mutableStateOf$default(bool);
        defaultScrollableState.isLastScrollForwardState = SnapshotStateKt.mutableStateOf$default(bool);
        defaultScrollableState.isLastScrollBackwardState = SnapshotStateKt.mutableStateOf$default(bool);
        VarHandle.storeStoreFence();
        return defaultScrollableState;
    }
}
