package kotlinx.coroutines.channels;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConflatedBufferedChannel extends BufferedChannel {
    public final BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int i, BufferOverflow bufferOverflow, Function1 function1) {
        super(i, function1);
        this.onBufferOverflow = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("This implementation does not support suspension for senders, use ", Reflection.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName(), " instead").toString());
        }
        if (i < 1) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final boolean isConflatedDropOldest() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object send(Object obj, Continuation continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        if (!(m2680trySendImplMj0NB7M(obj, true) instanceof ChannelResult.Closed)) {
            return Unit.INSTANCE;
        }
        Function1 function1 = this.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
            throw getSendException();
        }
        ExceptionsKt.addSuppressed(undeliveredElementExceptionCallUndeliveredElementCatchingException, getSendException());
        throw undeliveredElementExceptionCallUndeliveredElementCatchingException;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo2676trySendJP2dKIU(Object obj) {
        return m2680trySendImplMj0NB7M(obj, false);
    }

    /* JADX INFO: renamed from: trySendImpl-Mj0NB7M, reason: not valid java name */
    public final Object m2680trySendImplMj0NB7M(Object obj, boolean z) {
        ChannelResult.Closed closed;
        Throwable sendException;
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        Unit unit = Unit.INSTANCE;
        if (this.onBufferOverflow != BufferOverflow.DROP_LATEST) {
            Object obj2 = obj;
            Object obj3 = BufferedChannelKt.BUFFERED;
            ChannelSegment channelSegment = (ChannelSegment) this.sendSegment.value;
            while (true) {
                AtomicLong atomicLong = this.sendersAndCloseStatus;
                atomicLong.getClass();
                long andIncrement = AtomicLong.FU.getAndIncrement(atomicLong);
                long j = 1152921504606846975L & andIncrement;
                boolean zIsClosed = isClosed(andIncrement, false);
                long j2 = BufferedChannelKt.SEGMENT_SIZE;
                long j3 = j / j2;
                int i = (int) (j % j2);
                if (channelSegment.id != j3) {
                    ChannelSegment channelSegmentAccess$findSegmentSend = BufferedChannel.access$findSegmentSend(this, j3, channelSegment);
                    if (channelSegmentAccess$findSegmentSend != null) {
                        channelSegment = channelSegmentAccess$findSegmentSend;
                    } else if (zIsClosed) {
                        sendException = getSendException();
                        closed = new ChannelResult.Closed();
                        break;
                    }
                }
                int iAccess$updateCellSend = BufferedChannel.access$updateCellSend(this, channelSegment, i, obj2, j, obj3, zIsClosed);
                if (iAccess$updateCellSend == 0) {
                    channelSegment.cleanPrev();
                    return unit;
                }
                if (iAccess$updateCellSend == 1) {
                    break;
                }
                if (iAccess$updateCellSend != 2) {
                    if (iAccess$updateCellSend == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iAccess$updateCellSend != 4) {
                        if (iAccess$updateCellSend == 5) {
                            channelSegment.cleanPrev();
                        }
                        obj2 = obj;
                    } else {
                        if (j < this.receivers.value) {
                            channelSegment.cleanPrev();
                        }
                        sendException = getSendException();
                        closed = new ChannelResult.Closed();
                    }
                } else if (zIsClosed) {
                    channelSegment.onSlotCleaned();
                    sendException = getSendException();
                    closed = new ChannelResult.Closed();
                } else {
                    Waiter waiter = obj3 instanceof Waiter ? (Waiter) obj3 : null;
                    if (waiter != null) {
                        waiter.invokeOnCancellation(channelSegment, BufferedChannelKt.SEGMENT_SIZE + i);
                    }
                    dropFirstElementUntilTheSpecifiedCellIsInTheBuffer((channelSegment.id * j2) + ((long) i));
                }
            }
            closed.cause = sendException;
            VarHandle.storeStoreFence();
            return closed;
        }
        Object objMo2676trySendJP2dKIU = super.mo2676trySendJP2dKIU(obj);
        if (!(objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) || (objMo2676trySendJP2dKIU instanceof ChannelResult.Closed)) {
            return objMo2676trySendJP2dKIU;
        }
        if (z && (function1 = this.onUndeliveredElement) != null && (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, obj, null)) != null) {
            throw undeliveredElementExceptionCallUndeliveredElementCatchingException;
        }
        return unit;
    }
}
