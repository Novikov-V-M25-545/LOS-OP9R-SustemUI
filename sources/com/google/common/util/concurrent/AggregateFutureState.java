package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AggregateFutureState extends AbstractFuture.TrustedFuture {
    public static final AtomicHelper ATOMIC_HELPER;
    public static final LazyLogger log = new LazyLogger(AggregateFutureState.class);
    public volatile int remaining;
    public volatile Set seenExceptions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class AtomicHelper {
        public abstract void compareAndSetSeenExceptions(CollectionFuture$ListFuture collectionFuture$ListFuture, Set set);

        public abstract int decrementAndGetRemainingCount(CollectionFuture$ListFuture collectionFuture$ListFuture);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SafeAtomicHelper extends AtomicHelper {
        public AtomicIntegerFieldUpdater remainingCountUpdater;
        public AtomicReferenceFieldUpdater seenExceptionsUpdater;

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final void compareAndSetSeenExceptions(CollectionFuture$ListFuture collectionFuture$ListFuture, Set set) {
            this.seenExceptionsUpdater.compareAndSet(collectionFuture$ListFuture, null, set);
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final int decrementAndGetRemainingCount(CollectionFuture$ListFuture collectionFuture$ListFuture) {
            return this.remainingCountUpdater.decrementAndGet(collectionFuture$ListFuture);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SynchronizedAtomicHelper extends AtomicHelper {
        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final void compareAndSetSeenExceptions(CollectionFuture$ListFuture collectionFuture$ListFuture, Set set) {
            synchronized (collectionFuture$ListFuture) {
                try {
                    if (collectionFuture$ListFuture.seenExceptions == null) {
                        collectionFuture$ListFuture.seenExceptions = set;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final int decrementAndGetRemainingCount(CollectionFuture$ListFuture collectionFuture$ListFuture) {
            int i;
            synchronized (collectionFuture$ListFuture) {
                i = collectionFuture$ListFuture.remaining - 1;
                collectionFuture$ListFuture.remaining = i;
            }
            return i;
        }
    }

    static {
        Throwable th;
        AtomicHelper synchronizedAtomicHelper;
        try {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(AggregateFutureState.class, Set.class, "seenExceptions");
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(AggregateFutureState.class, "remaining");
            SafeAtomicHelper safeAtomicHelper = new SafeAtomicHelper();
            safeAtomicHelper.seenExceptionsUpdater = atomicReferenceFieldUpdaterNewUpdater;
            safeAtomicHelper.remainingCountUpdater = atomicIntegerFieldUpdaterNewUpdater;
            VarHandle.storeStoreFence();
            th = null;
            synchronizedAtomicHelper = safeAtomicHelper;
        } catch (Throwable th2) {
            th = th2;
            synchronizedAtomicHelper = new SynchronizedAtomicHelper();
        }
        ATOMIC_HELPER = synchronizedAtomicHelper;
        if (th != null) {
            log.get().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
