package androidx.datastore.core;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SimpleActor {
    public Function2 consumeMessage;
    public BufferedChannel messageQueue;
    public AtomicInt remainingMessages;
    public CoroutineScope scope;
}
