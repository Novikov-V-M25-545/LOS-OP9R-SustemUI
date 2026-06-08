package kotlinx.coroutines.channels;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.TrySelectDetailedResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BufferedChannel implements Channel {
    public final AtomicRef _closeCause;
    public final AtomicLong bufferEnd;
    public final AtomicRef bufferEndSegment;
    public final int capacity;
    public final AtomicRef closeHandler;
    public final AtomicLong completedExpandBuffersAndPauseFlag;
    public final Function1 onUndeliveredElement;
    public final BufferedChannel$$ExternalSyntheticLambda0 onUndeliveredElementReceiveCancellationConstructor;
    public final AtomicRef receiveSegment;
    public final AtomicLong receivers;
    public final AtomicRef sendSegment;
    public final AtomicLong sendersAndCloseStatus;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BufferedChannelIterator implements Waiter {
        public CancellableContinuationImpl continuation;
        public Object receiveResult;
        public /* synthetic */ BufferedChannel this$0;

        public final Object hasNext(ContinuationImpl continuationImpl) {
            ChannelSegment channelSegmentFindSegmentReceive;
            Boolean bool;
            Object obj = this.receiveResult;
            boolean z = true;
            if (obj == BufferedChannelKt.NO_RECEIVE_RESULT || obj == BufferedChannelKt.CHANNEL_CLOSED) {
                BufferedChannel bufferedChannel = this.this$0;
                ChannelSegment channelSegment = (ChannelSegment) bufferedChannel.receiveSegment.value;
                while (true) {
                    if (bufferedChannel.isClosedForReceive()) {
                        this.receiveResult = BufferedChannelKt.CHANNEL_CLOSED;
                        Throwable closeCause = this.this$0.getCloseCause();
                        if (closeCause != null) {
                            int i = StackTraceRecoveryKt.$r8$clinit;
                            throw closeCause;
                        }
                        z = false;
                    } else {
                        AtomicLong atomicLong = bufferedChannel.receivers;
                        atomicLong.getClass();
                        long andIncrement = AtomicLong.FU.getAndIncrement(atomicLong);
                        long j = BufferedChannelKt.SEGMENT_SIZE;
                        long j2 = andIncrement / j;
                        int i2 = (int) (andIncrement % j);
                        if (channelSegment.id != j2) {
                            channelSegmentFindSegmentReceive = bufferedChannel.findSegmentReceive(j2, channelSegment);
                            if (channelSegmentFindSegmentReceive == null) {
                                continue;
                            }
                        } else {
                            channelSegmentFindSegmentReceive = channelSegment;
                        }
                        Object objUpdateCellReceive = bufferedChannel.updateCellReceive(channelSegmentFindSegmentReceive, i2, andIncrement, null);
                        Symbol symbol = BufferedChannelKt.SUSPEND;
                        if (objUpdateCellReceive == symbol) {
                            throw new IllegalStateException("unreachable");
                        }
                        Symbol symbol2 = BufferedChannelKt.FAILED;
                        if (objUpdateCellReceive == symbol2) {
                            if (andIncrement < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                channelSegmentFindSegmentReceive.cleanPrev();
                            }
                            channelSegment = channelSegmentFindSegmentReceive;
                        } else {
                            if (objUpdateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                BufferedChannel bufferedChannel2 = this.this$0;
                                CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
                                try {
                                    this.continuation = orCreateCancellableContinuation;
                                    Object objUpdateCellReceive2 = bufferedChannel2.updateCellReceive(channelSegmentFindSegmentReceive, i2, andIncrement, this);
                                    if (objUpdateCellReceive2 == symbol) {
                                        invokeOnCancellation(channelSegmentFindSegmentReceive, i2);
                                    } else {
                                        BufferedChannel$$ExternalSyntheticLambda1 bufferedChannel$$ExternalSyntheticLambda1 = null;
                                        if (objUpdateCellReceive2 == symbol2) {
                                            if (andIncrement < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                                channelSegmentFindSegmentReceive.cleanPrev();
                                            }
                                            ChannelSegment channelSegment2 = (ChannelSegment) bufferedChannel2.receiveSegment.value;
                                            while (true) {
                                                if (bufferedChannel2.isClosedForReceive()) {
                                                    CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
                                                    cancellableContinuationImpl.getClass();
                                                    this.continuation = null;
                                                    this.receiveResult = BufferedChannelKt.CHANNEL_CLOSED;
                                                    Throwable closeCause2 = this.this$0.getCloseCause();
                                                    if (closeCause2 == null) {
                                                        cancellableContinuationImpl.resumeWith(Boolean.FALSE);
                                                    } else {
                                                        cancellableContinuationImpl.resumeWith(ResultKt.createFailure(closeCause2));
                                                    }
                                                } else {
                                                    AtomicLong atomicLong2 = bufferedChannel2.receivers;
                                                    atomicLong2.getClass();
                                                    long andIncrement2 = AtomicLong.FU.getAndIncrement(atomicLong2);
                                                    long j3 = BufferedChannelKt.SEGMENT_SIZE;
                                                    long j4 = andIncrement2 / j3;
                                                    int i3 = (int) (andIncrement2 % j3);
                                                    if (channelSegment2.id != j4) {
                                                        ChannelSegment channelSegmentFindSegmentReceive2 = bufferedChannel2.findSegmentReceive(j4, channelSegment2);
                                                        if (channelSegmentFindSegmentReceive2 != null) {
                                                            channelSegment2 = channelSegmentFindSegmentReceive2;
                                                        }
                                                    }
                                                    Object objUpdateCellReceive3 = bufferedChannel2.updateCellReceive(channelSegment2, i3, andIncrement2, this);
                                                    if (objUpdateCellReceive3 == BufferedChannelKt.SUSPEND) {
                                                        invokeOnCancellation(channelSegment2, i3);
                                                        break;
                                                    }
                                                    if (objUpdateCellReceive3 == BufferedChannelKt.FAILED) {
                                                        if (andIncrement2 < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                                            channelSegment2.cleanPrev();
                                                        }
                                                    } else {
                                                        if (objUpdateCellReceive3 == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                                            throw new IllegalStateException("unexpected");
                                                        }
                                                        channelSegment2.cleanPrev();
                                                        this.receiveResult = objUpdateCellReceive3;
                                                        this.continuation = null;
                                                        bool = Boolean.TRUE;
                                                        Function1 function1 = bufferedChannel2.onUndeliveredElement;
                                                        if (function1 != null) {
                                                            bufferedChannel$$ExternalSyntheticLambda1 = new BufferedChannel$$ExternalSyntheticLambda1();
                                                            bufferedChannel$$ExternalSyntheticLambda1.f$0 = function1;
                                                            bufferedChannel$$ExternalSyntheticLambda1.f$1 = objUpdateCellReceive3;
                                                        }
                                                    }
                                                }
                                            }
                                            orCreateCancellableContinuation.resume(bool, bufferedChannel$$ExternalSyntheticLambda1);
                                        } else {
                                            channelSegmentFindSegmentReceive.cleanPrev();
                                            this.receiveResult = objUpdateCellReceive2;
                                            this.continuation = null;
                                            bool = Boolean.TRUE;
                                            Function1 function12 = bufferedChannel2.onUndeliveredElement;
                                            if (function12 != null) {
                                                bufferedChannel$$ExternalSyntheticLambda1 = new BufferedChannel$$ExternalSyntheticLambda1();
                                                bufferedChannel$$ExternalSyntheticLambda1.f$0 = function12;
                                                bufferedChannel$$ExternalSyntheticLambda1.f$1 = objUpdateCellReceive2;
                                                VarHandle.storeStoreFence();
                                            }
                                            orCreateCancellableContinuation.resume(bool, bufferedChannel$$ExternalSyntheticLambda1);
                                        }
                                    }
                                    Object result = orCreateCancellableContinuation.getResult();
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    return result;
                                } catch (Throwable th) {
                                    orCreateCancellableContinuation.releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                                    throw th;
                                }
                            }
                            channelSegmentFindSegmentReceive.cleanPrev();
                            this.receiveResult = objUpdateCellReceive;
                        }
                    }
                }
            }
            return Boolean.valueOf(z);
        }

        @Override // kotlinx.coroutines.Waiter
        public final void invokeOnCancellation(Segment segment, int i) {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.invokeOnCancellation(segment, i);
            }
        }

        public final Object next() {
            Object obj = this.receiveResult;
            Symbol symbol = BufferedChannelKt.NO_RECEIVE_RESULT;
            if (obj == symbol) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = symbol;
            if (obj != BufferedChannelKt.CHANNEL_CLOSED) {
                return obj;
            }
            Throwable receiveException = this.this$0.getReceiveException();
            int i = StackTraceRecoveryKt.$r8$clinit;
            throw receiveException;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.BufferedChannel$bindCancellationFun$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Function1 function1 = ((BufferedChannel) this.receiver).onUndeliveredElement;
            function1.getClass();
            OnUndeliveredElementKt.callUndeliveredElement(function1, obj2, (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.BufferedChannel$bindCancellationFunResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Object obj4 = ((ChannelResult) obj2).holder;
            Function1 function1 = ((BufferedChannel) this.receiver).onUndeliveredElement;
            function1.getClass();
            Object objM2679getOrNullimpl = ChannelResult.m2679getOrNullimpl(obj4);
            objM2679getOrNullimpl.getClass();
            OnUndeliveredElementKt.callUndeliveredElement(function1, objM2679getOrNullimpl, (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }
    }

    public BufferedChannel(int i, Function1 function1) {
        BufferedChannel$$ExternalSyntheticLambda0 bufferedChannel$$ExternalSyntheticLambda0;
        this.capacity = i;
        this.onUndeliveredElement = function1;
        if (i < 0) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        this.sendersAndCloseStatus = AtomicFU.atomic(0L);
        this.receivers = AtomicFU.atomic(0L);
        ChannelSegment channelSegment = BufferedChannelKt.NULL_SEGMENT;
        AtomicLong atomicLongAtomic = AtomicFU.atomic(i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L);
        this.bufferEnd = atomicLongAtomic;
        this.completedExpandBuffersAndPauseFlag = AtomicFU.atomic(atomicLongAtomic.value);
        ChannelSegment channelSegment2 = new ChannelSegment(0L, null, this, 3);
        this.sendSegment = AtomicFU.atomic(channelSegment2);
        this.receiveSegment = AtomicFU.atomic(channelSegment2);
        this.bufferEndSegment = AtomicFU.atomic(isRendezvousOrUnlimited() ? BufferedChannelKt.NULL_SEGMENT : channelSegment2);
        if (function1 != null) {
            bufferedChannel$$ExternalSyntheticLambda0 = new BufferedChannel$$ExternalSyntheticLambda0();
            bufferedChannel$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
        } else {
            bufferedChannel$$ExternalSyntheticLambda0 = null;
        }
        this.onUndeliveredElementReceiveCancellationConstructor = bufferedChannel$$ExternalSyntheticLambda0;
        this._closeCause = AtomicFU.atomic(BufferedChannelKt.NO_CLOSE_CAUSE);
        this.closeHandler = AtomicFU.atomic((Object) null);
    }

    public static final ChannelSegment access$findSegmentSend(BufferedChannel bufferedChannel, long j, ChannelSegment channelSegment) {
        Object objFindSegmentInternal;
        long j2;
        long j3;
        AtomicLong atomicLong;
        AtomicRef atomicRef = bufferedChannel.sendSegment;
        ChannelSegment channelSegment2 = BufferedChannelKt.NULL_SEGMENT;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(channelSegment, j, bufferedChannelKt$createSegmentFunction$1);
            if (!SegmentOrClosed.m2685isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM2684getSegmentimpl = SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicRef.value;
                    if (segment.id >= segmentM2684getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM2684getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (AtomicRef.FU.compareAndSet(atomicRef, segment, segmentM2684getSegmentimpl)) {
                        if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment.remove();
                        }
                    } else if (segmentM2684getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segmentM2684getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m2685isClosedimpl(objFindSegmentInternal)) {
            bufferedChannel.isClosedForSend();
            if (channelSegment.id * ((long) BufferedChannelKt.SEGMENT_SIZE) < bufferedChannel.receivers.value) {
                channelSegment.cleanPrev();
                return null;
            }
        } else {
            ChannelSegment channelSegment3 = (ChannelSegment) SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
            long j4 = channelSegment3.id;
            if (j4 <= j) {
                return channelSegment3;
            }
            long j5 = j4 * ((long) BufferedChannelKt.SEGMENT_SIZE);
            AtomicLong atomicLong2 = bufferedChannel.sendersAndCloseStatus;
            do {
                j2 = atomicLong2.value;
                long j6 = 1152921504606846975L & j2;
                if (j6 >= j5) {
                    break;
                }
                j3 = (((long) ((int) (j2 >> 60))) << 60) + j6;
                atomicLong = bufferedChannel.sendersAndCloseStatus;
                atomicLong.getClass();
            } while (!AtomicLong.FU.compareAndSet(atomicLong, j2, j3));
            if (channelSegment3.id * ((long) BufferedChannelKt.SEGMENT_SIZE) < bufferedChannel.receivers.value) {
                channelSegment3.cleanPrev();
            }
        }
        return null;
    }

    public static final void access$onClosedSendOnNoWaiterSuspend(BufferedChannel bufferedChannel, Object obj, CancellableContinuationImpl cancellableContinuationImpl) {
        Function1 function1 = bufferedChannel.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(function1, obj, cancellableContinuationImpl.context);
        }
        cancellableContinuationImpl.resumeWith(ResultKt.createFailure(bufferedChannel.getSendException()));
    }

    public static final int access$updateCellSend(BufferedChannel bufferedChannel, ChannelSegment channelSegment, int i, Object obj, long j, Object obj2, boolean z) {
        channelSegment.setElementLazy(i, obj);
        if (z) {
            return bufferedChannel.updateCellSendSlow(channelSegment, i, obj, j, obj2, z);
        }
        Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
        if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == null) {
            if (bufferedChannel.bufferOrRendezvousSend(j)) {
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof Waiter) {
            channelSegment.setElementLazy(i, null);
            if (bufferedChannel.tryResumeReceiver(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, obj)) {
                channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.DONE_RCV);
                return 0;
            }
            Symbol symbol = BufferedChannelKt.INTERRUPTED_RCV;
            AtomicRef atomicRef = channelSegment.data.array[(i * 2) + 1];
            atomicRef.getClass();
            if (AtomicRef.FU.getAndSet(atomicRef, symbol) == symbol) {
                return 5;
            }
            channelSegment.onCancelledRequest(i, true);
            return 5;
        }
        return bufferedChannel.updateCellSendSlow(channelSegment, i, obj, j, obj2, z);
    }

    public static void incCompletedExpandBufferAttempts$default(BufferedChannel bufferedChannel) {
        AtomicLong atomicLong = bufferedChannel.completedExpandBuffersAndPauseFlag;
        atomicLong.getClass();
        if ((AtomicLong.FU.addAndGet(atomicLong, 1L) & 4611686018427387904L) != 0) {
            while ((bufferedChannel.completedExpandBuffersAndPauseFlag.value & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU$suspendImpl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m2672receiveCatchingJP2dKIU$suspendImpl(kotlinx.coroutines.channels.BufferedChannel r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m2672receiveCatchingJP2dKIU$suspendImpl(kotlinx.coroutines.channels.BufferedChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final FunctionReference bindCancellationFun() {
        return new AnonymousClass2(3, this, BufferedChannel.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    public final FunctionReference bindCancellationFunResult() {
        return new AnonymousClass1(3, this, BufferedChannel.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    public final boolean bufferOrRendezvousSend(long j) {
        return j < this.bufferEnd.value || j < this.receivers.value + ((long) this.capacity);
    }

    @Override // kotlinx.coroutines.channels.Channel
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        closeOrCancelImpl(cancellationException, true);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean close(Throwable th) {
        return closeOrCancelImpl(th, false);
    }

    public final boolean closeOrCancelImpl(Throwable th, boolean z) {
        long j;
        long j2;
        long j3;
        Object obj;
        long j4;
        long j5;
        if (z) {
            AtomicLong atomicLong = this.sendersAndCloseStatus;
            do {
                j5 = atomicLong.value;
                if (((int) (j5 >> 60)) != 0) {
                    break;
                }
                ChannelSegment channelSegment = BufferedChannelKt.NULL_SEGMENT;
            } while (!AtomicLong.FU.compareAndSet(atomicLong, j5, (j5 & 1152921504606846975L) + (((long) 1) << 60)));
        }
        AtomicRef atomicRef = this._closeCause;
        Symbol symbol = BufferedChannelKt.NO_CLOSE_CAUSE;
        atomicRef.getClass();
        boolean zCompareAndSet = AtomicRef.FU.compareAndSet(atomicRef, symbol, th);
        if (z) {
            AtomicLong atomicLong2 = this.sendersAndCloseStatus;
            do {
                j4 = atomicLong2.value;
            } while (!AtomicLong.FU.compareAndSet(atomicLong2, j4, (j4 & 1152921504606846975L) + (((long) 3) << 60)));
        } else {
            AtomicLong atomicLong3 = this.sendersAndCloseStatus;
            do {
                j = atomicLong3.value;
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = j & 1152921504606846975L;
                    j3 = 2;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = j & 1152921504606846975L;
                    j3 = 3;
                }
            } while (!AtomicLong.FU.compareAndSet(atomicLong3, j, (j3 << 60) + j2));
        }
        isClosedForSend();
        if (zCompareAndSet) {
            AtomicRef atomicRef2 = this.closeHandler;
            do {
                obj = atomicRef2.value;
            } while (!AtomicRef.FU.compareAndSet(atomicRef2, obj, obj == null ? BufferedChannelKt.CLOSE_HANDLER_CLOSED : BufferedChannelKt.CLOSE_HANDLER_INVOKED));
            if (obj != null) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, obj);
                ((Function1) obj).invoke(getCloseCause());
            }
        }
        return zCompareAndSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        r1 = (kotlinx.coroutines.channels.ChannelSegment) ((kotlinx.coroutines.internal.Segment) r1._prev.value);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.channels.ChannelSegment completeClose(long r13) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.completeClose(long):kotlinx.coroutines.channels.ChannelSegment");
    }

    public final void dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(long j) {
        ChannelSegment channelSegment;
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        ChannelSegment channelSegment2 = (ChannelSegment) this.receiveSegment.value;
        while (true) {
            long j2 = this.receivers.value;
            if (j < Math.max(((long) this.capacity) + j2, this.bufferEnd.value)) {
                return;
            }
            AtomicLong atomicLong = this.receivers;
            atomicLong.getClass();
            if (AtomicLong.FU.compareAndSet(atomicLong, j2, j2 + 1)) {
                long j3 = BufferedChannelKt.SEGMENT_SIZE;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (channelSegment2.id != j4) {
                    ChannelSegment channelSegmentFindSegmentReceive = this.findSegmentReceive(j4, channelSegment2);
                    if (channelSegmentFindSegmentReceive != null) {
                        channelSegment = channelSegmentFindSegmentReceive;
                    }
                } else {
                    channelSegment = channelSegment2;
                }
                BufferedChannel bufferedChannel = this;
                Object objUpdateCellReceive = bufferedChannel.updateCellReceive(channelSegment, i, j2, null);
                if (objUpdateCellReceive != BufferedChannelKt.FAILED) {
                    channelSegment.cleanPrev();
                    Function1 function1 = bufferedChannel.onUndeliveredElement;
                    if (function1 != null && (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, objUpdateCellReceive, null)) != null) {
                        throw undeliveredElementExceptionCallUndeliveredElementCatchingException;
                    }
                } else if (j2 < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    channelSegment.cleanPrev();
                }
                this = bufferedChannel;
                channelSegment2 = channelSegment;
            }
            this = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x019b, code lost:
    
        incCompletedExpandBufferAttempts$default(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x019e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void expandBuffer() {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.expandBuffer():void");
    }

    public final ChannelSegment findSegmentReceive(long j, ChannelSegment channelSegment) {
        Object objFindSegmentInternal;
        long j2;
        AtomicLong atomicLong;
        AtomicRef atomicRef = this.receiveSegment;
        ChannelSegment channelSegment2 = BufferedChannelKt.NULL_SEGMENT;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(channelSegment, j, bufferedChannelKt$createSegmentFunction$1);
            if (!SegmentOrClosed.m2685isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM2684getSegmentimpl = SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicRef.value;
                    if (segment.id >= segmentM2684getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM2684getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (AtomicRef.FU.compareAndSet(atomicRef, segment, segmentM2684getSegmentimpl)) {
                        if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment.remove();
                        }
                    } else if (segmentM2684getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segmentM2684getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m2685isClosedimpl(objFindSegmentInternal)) {
            isClosedForSend();
            if (channelSegment.id * ((long) BufferedChannelKt.SEGMENT_SIZE) < getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment.cleanPrev();
                return null;
            }
        } else {
            ChannelSegment channelSegment3 = (ChannelSegment) SegmentOrClosed.m2684getSegmentimpl(objFindSegmentInternal);
            if (!isRendezvousOrUnlimited() && j <= this.bufferEnd.value / ((long) BufferedChannelKt.SEGMENT_SIZE)) {
                AtomicRef atomicRef2 = this.bufferEndSegment;
                while (true) {
                    Segment segment2 = (Segment) atomicRef2.value;
                    if (segment2.id >= channelSegment3.id || !channelSegment3.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (AtomicRef.FU.compareAndSet(atomicRef2, segment2, channelSegment3)) {
                        if (segment2.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment2.remove();
                        }
                    } else if (channelSegment3.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        channelSegment3.remove();
                    }
                }
            }
            long j3 = channelSegment3.id;
            if (j3 <= j) {
                return channelSegment3;
            }
            long j4 = j3 * ((long) BufferedChannelKt.SEGMENT_SIZE);
            AtomicLong atomicLong2 = this.receivers;
            do {
                j2 = atomicLong2.value;
                if (j2 >= j4) {
                    break;
                }
                atomicLong = this.receivers;
                atomicLong.getClass();
            } while (!AtomicLong.FU.compareAndSet(atomicLong, j2, j4));
            if (channelSegment3.id * ((long) BufferedChannelKt.SEGMENT_SIZE) < getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment3.cleanPrev();
            }
        }
        return null;
    }

    public final Throwable getCloseCause() {
        return (Throwable) this._closeCause.value;
    }

    @Override // kotlinx.coroutines.channels.Channel
    public final SelectClause1Impl getOnReceiveCatching() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceiveCatching$2);
        SelectClause1Impl selectClause1Impl = new SelectClause1Impl();
        selectClause1Impl.clauseObject = this;
        selectClause1Impl.regFunc = bufferedChannel$onReceiveCatching$1;
        selectClause1Impl.processResFunc = bufferedChannel$onReceiveCatching$2;
        selectClause1Impl.onCancellationConstructor = this.onUndeliveredElementReceiveCancellationConstructor;
        VarHandle.storeStoreFence();
        return selectClause1Impl;
    }

    public final Throwable getReceiveException() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new ClosedReceiveChannelException("Channel was closed") : closeCause;
    }

    public final Throwable getSendException() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new ClosedSendChannelException("Channel was closed") : closeCause;
    }

    public final long getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.sendersAndCloseStatus.value & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0179, code lost:
    
        r11.receivers.compareAndSet(r13, 1 + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b8, code lost:
    
        r12 = (kotlinx.coroutines.channels.ChannelSegment) ((kotlinx.coroutines.internal.Segment) r12._prev.value);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isClosed(long r12, boolean r14) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.isClosed(long, boolean):boolean");
    }

    public final boolean isClosedForReceive() {
        return isClosed(this.sendersAndCloseStatus.value, true);
    }

    public final boolean isClosedForSend() {
        return isClosed(this.sendersAndCloseStatus.value, false);
    }

    public boolean isConflatedDropOldest() {
        return false;
    }

    public final boolean isRendezvousOrUnlimited() {
        long j = this.bufferEnd.value;
        return j == 0 || j == Long.MAX_VALUE;
    }

    @Override // kotlinx.coroutines.channels.Channel
    public final BufferedChannelIterator iterator() {
        BufferedChannelIterator bufferedChannelIterator = new BufferedChannelIterator();
        bufferedChannelIterator.this$0 = this;
        bufferedChannelIterator.receiveResult = BufferedChannelKt.NO_RECEIVE_RESULT;
        VarHandle.storeStoreFence();
        return bufferedChannelIterator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void moveSegmentBufferEndToSpecifiedOrLast(long r5, kotlinx.coroutines.channels.ChannelSegment r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.id
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            kotlinx.coroutines.internal.Segment r0 = r7.getNext()
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.isRemoved()
            if (r5 == 0) goto L22
            kotlinx.coroutines.internal.Segment r5 = r7.getNext()
            kotlinx.coroutines.channels.ChannelSegment r5 = (kotlinx.coroutines.channels.ChannelSegment) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            kotlinx.atomicfu.AtomicRef r5 = r4.bufferEndSegment
        L24:
            java.lang.Object r6 = r5.value
            kotlinx.coroutines.internal.Segment r6 = (kotlinx.coroutines.internal.Segment) r6
            long r0 = r6.id
            long r2 = r7.id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L31
            goto L49
        L31:
            boolean r0 = r7.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            if (r0 != 0) goto L38
            goto L11
        L38:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.atomicfu.AtomicRef.FU
            boolean r0 = r0.compareAndSet(r5, r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            if (r4 == 0) goto L49
            r6.remove()
        L49:
            return
        L4a:
            boolean r6 = r7.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            if (r6 == 0) goto L24
            r7.remove()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.moveSegmentBufferEndToSpecifiedOrLast(long, kotlinx.coroutines.channels.ChannelSegment):void");
    }

    public final Object onClosedSend(Object obj, Continuation continuation) throws IllegalAccessException, InvocationTargetException {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        Function1 function1 = this.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(getSendException()));
        } else {
            ExceptionsKt.addSuppressed(undeliveredElementExceptionCallUndeliveredElementCatchingException, getSendException());
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(undeliveredElementExceptionCallUndeliveredElementCatchingException));
        }
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.channels.Channel
    public final Object receive(Continuation continuation) throws Throwable {
        ChannelSegment channelSegment;
        ChannelSegment channelSegment2;
        CancellableContinuationImpl cancellableContinuationImpl;
        BufferedChannel bufferedChannel;
        ChannelSegment channelSegment3 = (ChannelSegment) this.receiveSegment.value;
        while (!this.isClosedForReceive()) {
            AtomicLong atomicLong = this.receivers;
            atomicLong.getClass();
            long andIncrement = AtomicLong.FU.getAndIncrement(atomicLong);
            long j = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (channelSegment3.id != j2) {
                ChannelSegment channelSegmentFindSegmentReceive = this.findSegmentReceive(j2, channelSegment3);
                if (channelSegmentFindSegmentReceive == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentFindSegmentReceive;
                }
            } else {
                channelSegment = channelSegment3;
            }
            BufferedChannel bufferedChannel2 = this;
            Object objUpdateCellReceive = bufferedChannel2.updateCellReceive(channelSegment, i, andIncrement, null);
            Symbol symbol = BufferedChannelKt.SUSPEND;
            if (objUpdateCellReceive == symbol) {
                throw new IllegalStateException("unexpected");
            }
            Symbol symbol2 = BufferedChannelKt.FAILED;
            if (objUpdateCellReceive == symbol2) {
                if (andIncrement < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    channelSegment.cleanPrev();
                }
                this = bufferedChannel2;
                channelSegment3 = channelSegment;
            } else {
                if (objUpdateCellReceive != BufferedChannelKt.SUSPEND_NO_WAITER) {
                    channelSegment.cleanPrev();
                    return objUpdateCellReceive;
                }
                CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                try {
                    Object objUpdateCellReceive2 = bufferedChannel2.updateCellReceive(channelSegment, i, andIncrement, orCreateCancellableContinuation);
                    if (objUpdateCellReceive2 == symbol) {
                        orCreateCancellableContinuation.invokeOnCancellation(channelSegment, i);
                    } else {
                        Function functionBindCancellationFun = null;
                        if (objUpdateCellReceive2 == symbol2) {
                            if (andIncrement < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                channelSegment.cleanPrev();
                            }
                            ChannelSegment channelSegment4 = (ChannelSegment) bufferedChannel2.receiveSegment.value;
                            while (true) {
                                if (bufferedChannel2.isClosedForReceive()) {
                                    orCreateCancellableContinuation.resumeWith(ResultKt.createFailure(bufferedChannel2.getReceiveException()));
                                    break;
                                }
                                AtomicLong atomicLong2 = bufferedChannel2.receivers;
                                atomicLong2.getClass();
                                long andIncrement2 = AtomicLong.FU.getAndIncrement(atomicLong2);
                                long j3 = BufferedChannelKt.SEGMENT_SIZE;
                                long j4 = andIncrement2 / j3;
                                int i2 = (int) (andIncrement2 % j3);
                                try {
                                    if (channelSegment4.id != j4) {
                                        ChannelSegment channelSegmentFindSegmentReceive2 = bufferedChannel2.findSegmentReceive(j4, channelSegment4);
                                        if (channelSegmentFindSegmentReceive2 == null) {
                                            continue;
                                        } else {
                                            channelSegment2 = channelSegmentFindSegmentReceive2;
                                        }
                                    } else {
                                        channelSegment2 = channelSegment4;
                                    }
                                    objUpdateCellReceive2 = bufferedChannel.updateCellReceive(channelSegment2, i2, andIncrement2, cancellableContinuationImpl);
                                    bufferedChannel2 = bufferedChannel;
                                    ChannelSegment channelSegment5 = channelSegment2;
                                    orCreateCancellableContinuation = cancellableContinuationImpl;
                                    if (objUpdateCellReceive2 == BufferedChannelKt.SUSPEND) {
                                        orCreateCancellableContinuation.invokeOnCancellation(channelSegment5, i2);
                                        break;
                                    }
                                    if (objUpdateCellReceive2 == BufferedChannelKt.FAILED) {
                                        if (andIncrement2 < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                            channelSegment5.cleanPrev();
                                        }
                                        channelSegment4 = channelSegment5;
                                    } else {
                                        if (objUpdateCellReceive2 == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        channelSegment5.cleanPrev();
                                        if (bufferedChannel2.onUndeliveredElement != null) {
                                            functionBindCancellationFun = bufferedChannel2.bindCancellationFun();
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    orCreateCancellableContinuation = cancellableContinuationImpl;
                                    Throwable th2 = th;
                                    orCreateCancellableContinuation.releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                                    throw th2;
                                }
                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                bufferedChannel = bufferedChannel2;
                            }
                        } else {
                            channelSegment.cleanPrev();
                            if (bufferedChannel2.onUndeliveredElement != null) {
                                functionBindCancellationFun = bufferedChannel2.bindCancellationFun();
                            }
                        }
                        orCreateCancellableContinuation.resume(objUpdateCellReceive2, (Function3) functionBindCancellationFun);
                    }
                    Object result = orCreateCancellableContinuation.getResult();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return result;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        Throwable receiveException = this.getReceiveException();
        int i3 = StackTraceRecoveryKt.$r8$clinit;
        throw receiveException;
    }

    @Override // kotlinx.coroutines.channels.Channel
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU, reason: not valid java name */
    public final Object mo2673receiveCatchingJP2dKIU(Continuation continuation) {
        return m2672receiveCatchingJP2dKIU$suspendImpl(this, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: receiveCatchingOnNoWaiterSuspend-GKJJFZk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2674receiveCatchingOnNoWaiterSuspendGKJJFZk(kotlinx.coroutines.channels.ChannelSegment r9, int r10, long r11, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m2674receiveCatchingOnNoWaiterSuspendGKJJFZk(kotlinx.coroutines.channels.ChannelSegment, int, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void resumeWaiterOnClosedChannel(Waiter waiter, boolean z) {
        if (waiter instanceof CancellableContinuation) {
            ((Continuation) waiter).resumeWith(ResultKt.createFailure(z ? getReceiveException() : getSendException()));
            return;
        }
        if (waiter instanceof ReceiveCatching) {
            CancellableContinuationImpl cancellableContinuationImpl = ((ReceiveCatching) waiter).cont;
            Throwable closeCause = getCloseCause();
            ChannelResult.Closed closed = new ChannelResult.Closed();
            closed.cause = closeCause;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.resumeWith(ChannelResult.m2677boximpl(closed));
            return;
        }
        if (!(waiter instanceof BufferedChannelIterator)) {
            if (waiter instanceof SelectImplementation) {
                ((SelectImplementation) waiter).trySelectInternal(this, BufferedChannelKt.CHANNEL_CLOSED);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + waiter).toString());
            }
        }
        BufferedChannelIterator bufferedChannelIterator = (BufferedChannelIterator) waiter;
        CancellableContinuationImpl cancellableContinuationImpl2 = bufferedChannelIterator.continuation;
        cancellableContinuationImpl2.getClass();
        bufferedChannelIterator.continuation = null;
        bufferedChannelIterator.receiveResult = BufferedChannelKt.CHANNEL_CLOSED;
        Throwable closeCause2 = bufferedChannelIterator.this$0.getCloseCause();
        if (closeCause2 == null) {
            cancellableContinuationImpl2.resumeWith(Boolean.FALSE);
        } else {
            cancellableContinuationImpl2.resumeWith(ResultKt.createFailure(closeCause2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0143 A[RETURN] */
    @Override // kotlinx.coroutines.channels.SendChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object send(java.lang.Object r22, kotlin.coroutines.Continuation r23) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.send(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a5, code lost:
    
        r4 = (kotlinx.coroutines.channels.ChannelSegment) r4.getNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ac, code lost:
    
        if (r4 != null) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.toString():java.lang.String");
    }

    @Override // kotlinx.coroutines.channels.Channel
    /* JADX INFO: renamed from: tryReceive-PtdJZtk, reason: not valid java name */
    public final Object mo2675tryReceivePtdJZtk() {
        ChannelSegment channelSegment;
        ChannelResult.Failed failed = ChannelResult.failed;
        long j = this.receivers.value;
        long j2 = this.sendersAndCloseStatus.value;
        if (isClosed(j2, true)) {
            Throwable closeCause = getCloseCause();
            ChannelResult.Closed closed = new ChannelResult.Closed();
            closed.cause = closeCause;
            VarHandle.storeStoreFence();
            return closed;
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return failed;
        }
        Object obj = BufferedChannelKt.INTERRUPTED_RCV;
        ChannelSegment channelSegment2 = (ChannelSegment) this.receiveSegment.value;
        while (!this.isClosedForReceive()) {
            AtomicLong atomicLong = this.receivers;
            atomicLong.getClass();
            long andIncrement = AtomicLong.FU.getAndIncrement(atomicLong);
            long j3 = BufferedChannelKt.SEGMENT_SIZE;
            long j4 = andIncrement / j3;
            int i = (int) (andIncrement % j3);
            if (channelSegment2.id != j4) {
                ChannelSegment channelSegmentFindSegmentReceive = this.findSegmentReceive(j4, channelSegment2);
                if (channelSegmentFindSegmentReceive == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentFindSegmentReceive;
                }
            } else {
                channelSegment = channelSegment2;
            }
            BufferedChannel bufferedChannel = this;
            Object objUpdateCellReceive = bufferedChannel.updateCellReceive(channelSegment, i, andIncrement, obj);
            channelSegment2 = channelSegment;
            if (objUpdateCellReceive == BufferedChannelKt.SUSPEND) {
                Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                if (waiter != null) {
                    waiter.invokeOnCancellation(channelSegment2, i);
                }
                bufferedChannel.waitExpandBufferCompletion$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(andIncrement);
                channelSegment2.onSlotCleaned();
                return failed;
            }
            if (objUpdateCellReceive != BufferedChannelKt.FAILED) {
                if (objUpdateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                    throw new IllegalStateException("unexpected");
                }
                channelSegment2.cleanPrev();
                return objUpdateCellReceive;
            }
            if (andIncrement < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment2.cleanPrev();
            }
            this = bufferedChannel;
        }
        Throwable closeCause2 = this.getCloseCause();
        ChannelResult.Closed closed2 = new ChannelResult.Closed();
        closed2.cause = closeCause2;
        VarHandle.storeStoreFence();
        return closed2;
    }

    public final boolean tryResumeReceiver(Object obj, Object obj2) {
        if (obj instanceof SelectImplementation) {
            return ((SelectImplementation) obj).trySelectInternal(this, obj2) == 0;
        }
        boolean z = obj instanceof ReceiveCatching;
        Function1 function1 = this.onUndeliveredElement;
        BufferedChannel$$ExternalSyntheticLambda1 bufferedChannel$$ExternalSyntheticLambda1 = null;
        if (z) {
            return BufferedChannelKt.tryResume0(((ReceiveCatching) obj).cont, ChannelResult.m2677boximpl(obj2), (Function3) (function1 != null ? bindCancellationFunResult() : null));
        }
        if (!(obj instanceof BufferedChannelIterator)) {
            if (obj instanceof CancellableContinuation) {
                return BufferedChannelKt.tryResume0((CancellableContinuation) obj, obj2, (Function3) (function1 != null ? bindCancellationFun() : null));
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        BufferedChannelIterator bufferedChannelIterator = (BufferedChannelIterator) obj;
        CancellableContinuationImpl cancellableContinuationImpl = bufferedChannelIterator.continuation;
        cancellableContinuationImpl.getClass();
        bufferedChannelIterator.continuation = null;
        bufferedChannelIterator.receiveResult = obj2;
        Boolean bool = Boolean.TRUE;
        Function1 function12 = bufferedChannelIterator.this$0.onUndeliveredElement;
        if (function12 != null) {
            bufferedChannel$$ExternalSyntheticLambda1 = new BufferedChannel$$ExternalSyntheticLambda1();
            bufferedChannel$$ExternalSyntheticLambda1.f$0 = function12;
            bufferedChannel$$ExternalSyntheticLambda1.f$1 = obj2;
            VarHandle.storeStoreFence();
        }
        return BufferedChannelKt.tryResume0(cancellableContinuationImpl, bool, bufferedChannel$$ExternalSyntheticLambda1);
    }

    public final boolean tryResumeSender(Object obj, ChannelSegment channelSegment, int i) {
        TrySelectDetailedResult trySelectDetailedResult;
        boolean z = obj instanceof CancellableContinuation;
        Unit unit = Unit.INSTANCE;
        if (z) {
            return BufferedChannelKt.tryResume0((CancellableContinuation) obj, unit, null);
        }
        if (!(obj instanceof SelectImplementation)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int iTrySelectInternal = ((SelectImplementation) obj).trySelectInternal(this, unit);
        if (iTrySelectInternal == 0) {
            trySelectDetailedResult = TrySelectDetailedResult.SUCCESSFUL;
        } else if (iTrySelectInternal == 1) {
            trySelectDetailedResult = TrySelectDetailedResult.REREGISTER;
        } else if (iTrySelectInternal == 2) {
            trySelectDetailedResult = TrySelectDetailedResult.CANCELLED;
        } else {
            if (iTrySelectInternal != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iTrySelectInternal).toString());
            }
            trySelectDetailedResult = TrySelectDetailedResult.ALREADY_SELECTED;
        }
        if (trySelectDetailedResult == TrySelectDetailedResult.REREGISTER) {
            channelSegment.setElementLazy(i, null);
        }
        return trySelectDetailedResult == TrySelectDetailedResult.SUCCESSFUL;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: trySend-JP2dKIU, reason: not valid java name */
    public Object mo2676trySendJP2dKIU(Object obj) {
        Throwable sendException;
        ChannelResult.Closed closed;
        Unit unit = Unit.INSTANCE;
        ChannelResult.Failed failed = ChannelResult.failed;
        boolean z = false;
        long j = 1152921504606846975L;
        if (isClosed(this.sendersAndCloseStatus.value, false) ? false : !bufferOrRendezvousSend(r1 & 1152921504606846975L)) {
            return failed;
        }
        Object obj2 = BufferedChannelKt.INTERRUPTED_SEND;
        ChannelSegment channelSegment = (ChannelSegment) this.sendSegment.value;
        while (true) {
            AtomicLong atomicLong = this.sendersAndCloseStatus;
            atomicLong.getClass();
            long andIncrement = AtomicLong.FU.getAndIncrement(atomicLong);
            long j2 = andIncrement & j;
            boolean zIsClosed = isClosed(andIncrement, z);
            int i = BufferedChannelKt.SEGMENT_SIZE;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (channelSegment.id != j4) {
                ChannelSegment channelSegmentAccess$findSegmentSend = access$findSegmentSend(this, j4, channelSegment);
                if (channelSegmentAccess$findSegmentSend != null) {
                    channelSegment = channelSegmentAccess$findSegmentSend;
                } else {
                    if (zIsClosed) {
                        sendException = getSendException();
                        closed = new ChannelResult.Closed();
                        break;
                    }
                    z = false;
                    j = 1152921504606846975L;
                }
            }
            int iAccess$updateCellSend = access$updateCellSend(this, channelSegment, i2, obj, j2, obj2, zIsClosed);
            if (iAccess$updateCellSend == 0) {
                channelSegment.cleanPrev();
                return unit;
            }
            if (iAccess$updateCellSend == 1) {
                return unit;
            }
            if (iAccess$updateCellSend != 2) {
                if (iAccess$updateCellSend == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iAccess$updateCellSend != 4) {
                    if (iAccess$updateCellSend == 5) {
                        channelSegment.cleanPrev();
                    }
                    z = false;
                    j = 1152921504606846975L;
                } else {
                    if (j2 < this.receivers.value) {
                        channelSegment.cleanPrev();
                    }
                    sendException = getSendException();
                    closed = new ChannelResult.Closed();
                }
            } else {
                if (!zIsClosed) {
                    Waiter waiter = obj2 instanceof Waiter ? (Waiter) obj2 : null;
                    if (waiter != null) {
                        waiter.invokeOnCancellation(channelSegment, i2 + i);
                    }
                    channelSegment.onSlotCleaned();
                    return failed;
                }
                channelSegment.onSlotCleaned();
                sendException = getSendException();
                closed = new ChannelResult.Closed();
            }
        }
        closed.cause = sendException;
        VarHandle.storeStoreFence();
        return closed;
    }

    public final Object updateCellReceive(ChannelSegment channelSegment, int i, long j, Object obj) {
        Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
        if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == null) {
            if (j >= (this.sendersAndCloseStatus.value & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.SUSPEND_NO_WAITER;
                }
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, obj)) {
                    expandBuffer();
                    return BufferedChannelKt.SUSPEND;
                }
            }
        } else if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == BufferedChannelKt.BUFFERED && channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, BufferedChannelKt.DONE_RCV)) {
            expandBuffer();
            Object element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
            channelSegment.setElementLazy(i, null);
            return element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        }
        while (true) {
            Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
            if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == null || state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == BufferedChannelKt.IN_BUFFER) {
                if (j < (this.sendersAndCloseStatus.value & 1152921504606846975L)) {
                    if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, BufferedChannelKt.POISONED)) {
                        expandBuffer();
                        return BufferedChannelKt.FAILED;
                    }
                } else {
                    if (obj == null) {
                        return BufferedChannelKt.SUSPEND_NO_WAITER;
                    }
                    if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, obj)) {
                        expandBuffer();
                        return BufferedChannelKt.SUSPEND;
                    }
                }
            } else if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 != BufferedChannelKt.BUFFERED) {
                Symbol symbol = BufferedChannelKt.INTERRUPTED_SEND;
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == symbol) {
                    return BufferedChannelKt.FAILED;
                }
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == BufferedChannelKt.POISONED) {
                    return BufferedChannelKt.FAILED;
                }
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == BufferedChannelKt.CHANNEL_CLOSED) {
                    expandBuffer();
                    return BufferedChannelKt.FAILED;
                }
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 != BufferedChannelKt.RESUMING_BY_EB && channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, BufferedChannelKt.RESUMING_BY_RCV)) {
                    boolean z = state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 instanceof WaiterEB;
                    if (z) {
                        state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 = ((WaiterEB) state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2).waiter;
                    }
                    if (tryResumeSender(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, channelSegment, i)) {
                        channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.DONE_RCV);
                        expandBuffer();
                        Object element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 = channelSegment.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
                        channelSegment.setElementLazy(i, null);
                        return element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2;
                    }
                    channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, symbol);
                    channelSegment.onSlotCleaned();
                    if (z) {
                        expandBuffer();
                    }
                    return BufferedChannelKt.FAILED;
                }
            } else if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, BufferedChannelKt.DONE_RCV)) {
                expandBuffer();
                Object element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host3 = channelSegment.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
                channelSegment.setElementLazy(i, null);
                return element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host3;
            }
        }
    }

    public final int updateCellSendSlow(ChannelSegment channelSegment, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
            if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == null) {
                if (!bufferOrRendezvousSend(j) || z) {
                    if (z) {
                        if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, BufferedChannelKt.INTERRUPTED_SEND)) {
                            channelSegment.onSlotCleaned();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, BufferedChannelKt.BUFFERED)) {
                    break;
                }
            } else {
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host != BufferedChannelKt.IN_BUFFER) {
                    Symbol symbol = BufferedChannelKt.INTERRUPTED_RCV;
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == symbol) {
                        channelSegment.setElementLazy(i, null);
                        return 5;
                    }
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == BufferedChannelKt.POISONED) {
                        channelSegment.setElementLazy(i, null);
                        return 5;
                    }
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == BufferedChannelKt.CHANNEL_CLOSED) {
                        channelSegment.setElementLazy(i, null);
                        isClosedForSend();
                        return 4;
                    }
                    channelSegment.setElementLazy(i, null);
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof WaiterEB) {
                        state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = ((WaiterEB) state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host).waiter;
                    }
                    if (tryResumeReceiver(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, obj)) {
                        channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.DONE_RCV);
                        return 0;
                    }
                    AtomicRef atomicRef = channelSegment.data.array[(i * 2) + 1];
                    atomicRef.getClass();
                    if (AtomicRef.FU.getAndSet(atomicRef, symbol) != symbol) {
                        channelSegment.onCancelledRequest(i, true);
                    }
                    return 5;
                }
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, BufferedChannelKt.BUFFERED)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void waitExpandBufferCompletion$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(long j) {
        long j2;
        long j3;
        if (isRendezvousOrUnlimited()) {
            return;
        }
        while (this.bufferEnd.value <= j) {
        }
        int i = BufferedChannelKt.EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS;
        for (int i2 = 0; i2 < i; i2++) {
            long j4 = this.bufferEnd.value;
            if (j4 == (4611686018427387903L & this.completedExpandBuffersAndPauseFlag.value) && j4 == this.bufferEnd.value) {
                return;
            }
        }
        AtomicLong atomicLong = this.completedExpandBuffersAndPauseFlag;
        do {
            j2 = atomicLong.value;
        } while (!AtomicLong.FU.compareAndSet(atomicLong, j2, (j2 & 4611686018427387903L) + 4611686018427387904L));
        while (true) {
            long j5 = this.bufferEnd.value;
            long j6 = this.completedExpandBuffersAndPauseFlag.value;
            long j7 = j6 & 4611686018427387903L;
            boolean z = (j6 & 4611686018427387904L) != 0;
            if (j5 == j7 && j5 == this.bufferEnd.value) {
                break;
            } else if (!z) {
                this.completedExpandBuffersAndPauseFlag.compareAndSet(j6, j7 + 4611686018427387904L);
            }
        }
        AtomicLong atomicLong2 = this.completedExpandBuffersAndPauseFlag;
        do {
            j3 = atomicLong2.value;
        } while (!AtomicLong.FU.compareAndSet(atomicLong2, j3, j3 & 4611686018427387903L));
    }
}
