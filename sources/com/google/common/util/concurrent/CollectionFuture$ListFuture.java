package com.google.common.util.concurrent;

import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.AbstractFuture;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CollectionFuture$ListFuture extends AggregateFutureState {
    public static final LazyLogger logger = new LazyLogger(CollectionFuture$ListFuture.class);
    public boolean allMustSucceed;
    public boolean collectsValues;
    public ImmutableList futures;
    public List values;

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        ImmutableList immutableList = this.futures;
        this.futures = null;
        this.values = null;
        if ((this.value instanceof AbstractFuture.Cancellation) && (immutableList != null)) {
            boolean zWasInterrupted = wasInterrupted();
            ImmutableList.Itr itrListIterator = immutableList.listIterator(0);
            while (itrListIterator.hasNext()) {
                ((Future) itrListIterator.next()).cancel(zWasInterrupted);
            }
        }
    }

    public final void collectValueFromNonCancelledFuture(int i, Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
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
            } catch (ExecutionException e) {
                handleException(e.getCause());
                return;
            } catch (Throwable th2) {
                handleException(th2);
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        List list = this.values;
        if (list != null) {
            CollectionFuture$Present collectionFuture$Present = new CollectionFuture$Present();
            collectionFuture$Present.value = obj;
            VarHandle.storeStoreFence();
            list.set(i, collectionFuture$Present);
        }
    }

    public final void decrementCountAndMaybeComplete(ImmutableCollection immutableCollection) {
        int iDecrementAndGetRemainingCount = AggregateFutureState.ATOMIC_HELPER.decrementAndGetRemainingCount(this);
        int i = 0;
        if (!(iDecrementAndGetRemainingCount >= 0)) {
            throw new IllegalStateException("Less than 0 remaining futures");
        }
        if (iDecrementAndGetRemainingCount == 0) {
            if (immutableCollection != null) {
                UnmodifiableIterator it = immutableCollection.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        collectValueFromNonCancelledFuture(i, future);
                    }
                    i++;
                }
            }
            this.seenExceptions = null;
            handleAllCompleted();
            this.futures = null;
            this.values = null;
        }
    }

    public final void handleAllCompleted() {
        List<CollectionFuture$Present> list = this.values;
        if (list != null) {
            int size = list.size();
            CollectPreconditions.checkNonnegative(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            for (CollectionFuture$Present collectionFuture$Present : list) {
                arrayList.add(collectionFuture$Present != null ? collectionFuture$Present.value : null);
            }
            set(Collections.unmodifiableList(arrayList));
        }
    }

    public final void handleException(Throwable th) {
        th.getClass();
        if (this.allMustSucceed && !setException(th)) {
            Set set = this.seenExceptions;
            if (set == null) {
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                setNewSetFromMap.getClass();
                if (!(this.value instanceof AbstractFuture.Cancellation)) {
                    Throwable thTryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
                    Objects.requireNonNull(thTryInternalFastPathGetFailure);
                    while (thTryInternalFastPathGetFailure != null && setNewSetFromMap.add(thTryInternalFastPathGetFailure)) {
                        thTryInternalFastPathGetFailure = thTryInternalFastPathGetFailure.getCause();
                    }
                }
                AggregateFutureState.ATOMIC_HELPER.compareAndSetSeenExceptions(this, setNewSetFromMap);
                Set set2 = this.seenExceptions;
                Objects.requireNonNull(set2);
                set = set2;
            }
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                if (set.add(cause)) {
                }
            }
            logger.get().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
            return;
        }
        boolean z = th instanceof Error;
        if (z) {
            logger.get().log(Level.SEVERE, z ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        ImmutableList immutableList = this.futures;
        if (immutableList == null) {
            return super.pendingToString();
        }
        return "futures=" + immutableList;
    }

    public final void processAllMustSucceedDoneFuture(int i, ListenableFuture listenableFuture) {
        try {
            if (listenableFuture.isCancelled()) {
                this.futures = null;
                cancel(false);
            } else {
                collectValueFromNonCancelledFuture(i, listenableFuture);
            }
            decrementCountAndMaybeComplete(null);
        } catch (Throwable th) {
            decrementCountAndMaybeComplete(null);
            throw th;
        }
    }
}
