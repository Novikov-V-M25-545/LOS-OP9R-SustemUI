package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectClause1Impl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProducerCoroutine extends AbstractCoroutine implements ProducerScope, Channel {
    public BufferedChannel _channel;

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled$1()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(cancellationException);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void cancelInternal(Throwable th) {
        CancellationException cancellationException = (CancellationException) th;
        this._channel.closeOrCancelImpl(cancellationException, true);
        cancelImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean close(Throwable th) {
        return this._channel.closeOrCancelImpl(th, false);
    }

    @Override // kotlinx.coroutines.channels.Channel
    public final SelectClause1Impl getOnReceiveCatching() {
        return this._channel.getOnReceiveCatching();
    }

    public final void invokeOnClose(ProduceKt$awaitClose$4$1 produceKt$awaitClose$4$1) {
        Symbol symbol;
        AtomicRef atomicRef;
        Symbol symbol2;
        BufferedChannel bufferedChannel = this._channel;
        AtomicRef atomicRef2 = bufferedChannel.closeHandler;
        atomicRef2.getClass();
        if (AtomicRef.FU.compareAndSet(atomicRef2, null, produceKt$awaitClose$4$1)) {
            return;
        }
        AtomicRef atomicRef3 = bufferedChannel.closeHandler;
        do {
            Object obj = atomicRef3.value;
            symbol = BufferedChannelKt.CLOSE_HANDLER_CLOSED;
            if (obj != symbol) {
                if (obj == BufferedChannelKt.CLOSE_HANDLER_INVOKED) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            atomicRef = bufferedChannel.closeHandler;
            symbol2 = BufferedChannelKt.CLOSE_HANDLER_INVOKED;
            atomicRef.getClass();
        } while (!AtomicRef.FU.compareAndSet(atomicRef, symbol, symbol2));
        produceKt$awaitClose$4$1.invoke(bufferedChannel.getCloseCause());
    }

    @Override // kotlinx.coroutines.channels.Channel
    public final BufferedChannel.BufferedChannelIterator iterator() {
        return this._channel.iterator();
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void onCancelled(Throwable th, boolean z) {
        if (this._channel.closeOrCancelImpl(th, false) || z) {
            return;
        }
        CoroutineExceptionHandlerKt.handleCoroutineException(th, this.context);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void onCompleted(Object obj) {
        this._channel.close(null);
    }

    @Override // kotlinx.coroutines.channels.Channel
    public final Object receive(Continuation continuation) {
        return this._channel.receive(continuation);
    }

    @Override // kotlinx.coroutines.channels.Channel
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU */
    public final Object mo2673receiveCatchingJP2dKIU(Continuation continuation) {
        BufferedChannel bufferedChannel = this._channel;
        bufferedChannel.getClass();
        Object objM2672receiveCatchingJP2dKIU$suspendImpl = BufferedChannel.m2672receiveCatchingJP2dKIU$suspendImpl(bufferedChannel, (ContinuationImpl) continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objM2672receiveCatchingJP2dKIU$suspendImpl;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final Object send(Object obj, Continuation continuation) {
        return this._channel.send(obj, continuation);
    }

    @Override // kotlinx.coroutines.channels.Channel
    /* JADX INFO: renamed from: tryReceive-PtdJZtk */
    public final Object mo2675tryReceivePtdJZtk() {
        return this._channel.mo2675tryReceivePtdJZtk();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo2676trySendJP2dKIU(Object obj) {
        return this._channel.mo2676trySendJP2dKIU(obj);
    }
}
