package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.MoreObjects$ToStringHelper;
import com.google.common.base.Strings;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.AbstractTransformFuture;
import com.google.common.util.concurrent.TimeoutFuture;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Futures {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CallbackListener implements Runnable {
        public FutureCallback callback;
        public ListenableFuture future;

        @Override // java.lang.Runnable
        public final void run() {
            Throwable thTryInternalFastPathGetFailure;
            ListenableFuture listenableFuture = this.future;
            if ((listenableFuture instanceof AbstractFuture) && (thTryInternalFastPathGetFailure = ((AbstractFuture) listenableFuture).tryInternalFastPathGetFailure()) != null) {
                this.callback.onFailure(thTryInternalFastPathGetFailure);
                return;
            }
            try {
                this.callback.onSuccess(Futures.getDone(this.future));
            } catch (ExecutionException e) {
                this.callback.onFailure(e.getCause());
            } catch (Throwable th) {
                this.callback.onFailure(th);
            }
        }

        public final String toString() {
            String simpleName = CallbackListener.class.getSimpleName();
            MoreObjects$ToStringHelper moreObjects$ToStringHelper = new MoreObjects$ToStringHelper(0);
            MoreObjects$ToStringHelper moreObjects$ToStringHelper2 = new MoreObjects$ToStringHelper(1);
            moreObjects$ToStringHelper.holderHead = moreObjects$ToStringHelper2;
            moreObjects$ToStringHelper.className = simpleName;
            VarHandle.storeStoreFence();
            FutureCallback futureCallback = this.callback;
            MoreObjects$ToStringHelper moreObjects$ToStringHelper3 = new MoreObjects$ToStringHelper(1);
            moreObjects$ToStringHelper2.holderHead = moreObjects$ToStringHelper3;
            moreObjects$ToStringHelper3.className = futureCallback;
            return moreObjects$ToStringHelper.toString();
        }
    }

    public static void addCallback(ListenableFuture listenableFuture, FutureCallback futureCallback, Executor executor) {
        CallbackListener callbackListener = new CallbackListener();
        callbackListener.future = listenableFuture;
        callbackListener.callback = futureCallback;
        VarHandle.storeStoreFence();
        listenableFuture.addListener(callbackListener, executor);
    }

    public static CollectionFuture$ListFuture allAsList(Iterable iterable) {
        List arrayList;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(iterable);
        int size = immutableListCopyOf.size();
        CollectionFuture$ListFuture collectionFuture$ListFuture = new CollectionFuture$ListFuture();
        collectionFuture$ListFuture.seenExceptions = null;
        collectionFuture$ListFuture.remaining = size;
        collectionFuture$ListFuture.futures = immutableListCopyOf;
        collectionFuture$ListFuture.allMustSucceed = true;
        collectionFuture$ListFuture.collectsValues = true;
        if (immutableListCopyOf.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            int size2 = immutableListCopyOf.size();
            CollectPreconditions.checkNonnegative(size2, "initialArraySize");
            arrayList = new ArrayList(size2);
        }
        int i = 0;
        for (int i2 = 0; i2 < immutableListCopyOf.size(); i2++) {
            arrayList.add(null);
        }
        collectionFuture$ListFuture.values = arrayList;
        Objects.requireNonNull(collectionFuture$ListFuture.futures);
        if (collectionFuture$ListFuture.futures.isEmpty()) {
            collectionFuture$ListFuture.handleAllCompleted();
            return collectionFuture$ListFuture;
        }
        if (collectionFuture$ListFuture.allMustSucceed) {
            ImmutableList.Itr itrListIterator = collectionFuture$ListFuture.futures.listIterator(0);
            while (itrListIterator.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) itrListIterator.next();
                int i3 = i + 1;
                if (listenableFuture.isDone()) {
                    collectionFuture$ListFuture.processAllMustSucceedDoneFuture(i, listenableFuture);
                } else {
                    AggregateFuture$$ExternalSyntheticLambda0 aggregateFuture$$ExternalSyntheticLambda0 = new AggregateFuture$$ExternalSyntheticLambda0();
                    aggregateFuture$$ExternalSyntheticLambda0.f$0 = collectionFuture$ListFuture;
                    aggregateFuture$$ExternalSyntheticLambda0.f$1 = i;
                    aggregateFuture$$ExternalSyntheticLambda0.f$2 = listenableFuture;
                    VarHandle.storeStoreFence();
                    listenableFuture.addListener(aggregateFuture$$ExternalSyntheticLambda0, DirectExecutor.INSTANCE);
                }
                i = i3;
            }
        } else {
            ImmutableList immutableList = collectionFuture$ListFuture.collectsValues ? collectionFuture$ListFuture.futures : null;
            AggregateFuture$$ExternalSyntheticLambda1 aggregateFuture$$ExternalSyntheticLambda1 = new AggregateFuture$$ExternalSyntheticLambda1();
            aggregateFuture$$ExternalSyntheticLambda1.f$0 = collectionFuture$ListFuture;
            aggregateFuture$$ExternalSyntheticLambda1.f$1 = immutableList;
            VarHandle.storeStoreFence();
            ImmutableList.Itr itrListIterator2 = collectionFuture$ListFuture.futures.listIterator(0);
            while (itrListIterator2.hasNext()) {
                ListenableFuture listenableFuture2 = (ListenableFuture) itrListIterator2.next();
                if (listenableFuture2.isDone()) {
                    collectionFuture$ListFuture.decrementCountAndMaybeComplete(immutableList);
                } else {
                    listenableFuture2.addListener(aggregateFuture$$ExternalSyntheticLambda1, DirectExecutor.INSTANCE);
                }
            }
        }
        return collectionFuture$ListFuture;
    }

    public static Object getDone(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(Strings.lenientFormat("Future was expected to be done: %s", future));
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static ImmediateFuture immediateFuture(Object obj) {
        return obj == null ? ImmediateFuture.NULL : new ImmediateFuture(obj);
    }

    public static AbstractTransformFuture.TransformFuture transform(ListenableFuture listenableFuture, Function function, Executor executor) {
        int i = AbstractTransformFuture.$r8$clinit;
        AbstractTransformFuture.TransformFuture transformFuture = new AbstractTransformFuture.TransformFuture();
        transformFuture.inputFuture = listenableFuture;
        transformFuture.function = function;
        listenableFuture.addListener(transformFuture, MoreExecutors.rejectionPropagatingExecutor(executor, transformFuture));
        return transformFuture;
    }

    public static ListenableFuture withTimeout(SettableFuture settableFuture, ScheduledExecutorService scheduledExecutorService) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (settableFuture.isDone()) {
            return settableFuture;
        }
        TimeoutFuture timeoutFuture = new TimeoutFuture();
        timeoutFuture.delegateRef = settableFuture;
        TimeoutFuture.Fire fire = new TimeoutFuture.Fire();
        fire.timeoutFutureRef = timeoutFuture;
        timeoutFuture.timer = scheduledExecutorService.schedule(fire, 5L, timeUnit);
        settableFuture.addListener(fire, DirectExecutor.INSTANCE);
        return timeoutFuture;
    }
}
