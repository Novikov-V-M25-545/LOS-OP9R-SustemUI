package androidx.compose.foundation.interaction;

import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class InteractionSourceKt {
    public static final MutableInteractionSourceImpl MutableInteractionSource() {
        MutableInteractionSourceImpl mutableInteractionSourceImpl = new MutableInteractionSourceImpl();
        mutableInteractionSourceImpl.interactions = SharedFlowKt.MutableSharedFlow$default(0, 16, BufferOverflow.DROP_OLDEST, 1);
        VarHandle.storeStoreFence();
        return mutableInteractionSourceImpl;
    }
}
