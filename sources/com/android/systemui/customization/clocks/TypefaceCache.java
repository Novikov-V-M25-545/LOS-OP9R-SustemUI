package com.android.systemui.customization.clocks;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.animation.FontCacheImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.shared.clocks.DefaultClockProvider$$ExternalSyntheticLambda2;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequencesKt$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TypefaceCache {
    public Map cache;
    public FontCacheImpl fontCache;
    public Logger logger;
    public ReferenceQueue queue;
    public int totalEvictions;
    public int totalMisses;
    public DefaultClockProvider$$ExternalSyntheticLambda2 typefaceFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CacheKey {
        public final String fvar;

        public CacheKey(String str) {
            this.fvar = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CacheKey) {
                return "".equals("") && Intrinsics.areEqual(this.fvar, ((CacheKey) obj).fvar);
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = "".hashCode() * 31;
            String str = this.fvar;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("CacheKey(res=, fvar=", this.fvar, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WeakTypefaceRef extends WeakReference {
        public CacheKey key;
    }

    public final void checkQueue() {
        TypefaceCache$$ExternalSyntheticLambda0 typefaceCache$$ExternalSyntheticLambda0 = new TypefaceCache$$ExternalSyntheticLambda0();
        typefaceCache$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SequencesKt__SequencesKt$$ExternalSyntheticLambda1 sequencesKt__SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda1();
        sequencesKt__SequencesKt$$ExternalSyntheticLambda1.f$0 = typefaceCache$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        GeneratorSequence generatorSequence = new GeneratorSequence(typefaceCache$$ExternalSyntheticLambda0, sequencesKt__SequencesKt$$ExternalSyntheticLambda1);
        ConstrainedOnceSequence constrainedOnceSequence = new ConstrainedOnceSequence();
        constrainedOnceSequence.sequenceRef = new AtomicReference(generatorSequence);
        VarHandle.storeStoreFence();
        Iterator it = SequencesKt.filter(constrainedOnceSequence, TypefaceCache$checkQueue$$inlined$filterIsInstance$1.INSTANCE).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return;
            }
            WeakTypefaceRef weakTypefaceRef = (WeakTypefaceRef) anonymousClass1.next();
            CacheKey cacheKey = weakTypefaceRef.key;
            this.totalEvictions++;
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new TypefaceCache$$ExternalSyntheticLambda1(1), null);
            logMessageObtain.setStr1(cacheKey.toString());
            logMessageObtain.setInt1(this.totalEvictions);
            logger.getBuffer().commit(logMessageObtain);
            this.cache.remove(weakTypefaceRef.key);
        }
    }

    public final void logMiss(CacheKey cacheKey) {
        this.totalMisses++;
        Logger logger = this.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new TypefaceCache$$ExternalSyntheticLambda1(0), null);
        logMessageObtain.setStr1(cacheKey.toString());
        logMessageObtain.setInt1(this.totalMisses);
        logger.getBuffer().commit(logMessageObtain);
    }
}
