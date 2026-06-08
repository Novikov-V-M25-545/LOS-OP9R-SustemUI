package com.android.systemui.statusbar.notification.collection;

import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifCollectionCache implements Dumpable {
    public final SystemClock systemClock;
    public final ConcurrentHashMap cache = new ConcurrentHashMap();
    public final AtomicInteger misses = new AtomicInteger(0);
    public final AtomicInteger hits = new AtomicInteger(0);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CacheEntry {
        public String key;
        public long lastValidPurge;
        public int lives;
        public /* synthetic */ NotifCollectionCache this$0;
        public Object value;

        public final int getLives() {
            return this.lives;
        }

        public final void resetLives() {
            synchronized (this.key) {
                this.lives = 2;
                this.lastValidPurge = -1000L;
            }
            this.this$0.getCache().put(this.key, this);
        }

        public final String toString() {
            return this.key + " = " + this.value;
        }
    }

    public NotifCollectionCache(SystemClock systemClock) {
        this.systemClock = systemClock;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("NotifCollectionCache(retainCount = 1, purgeTimeoutMillis = 1000)");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            List list = this.cache.values().stream().map(NotifCollectionCache$dump$1$1.INSTANCE).sorted().toList();
            indentingPrintWriterAsIndenting.append("entries present in cache").append((CharSequence) ": ").println(list.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            int i = this.misses.get();
            int i2 = this.hits.get();
            indentingPrintWriterAsIndenting.println("cache hit ratio = " + ((i2 / (i2 + i)) * 100) + "% (" + i2 + " hits, " + i + " misses)");
        } catch (Throwable th) {
            throw th;
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final ConcurrentHashMap getCache() {
        return this.cache;
    }

    public final AtomicInteger getHits() {
        return this.hits;
    }

    public final AtomicInteger getMisses() {
        return this.misses;
    }

    public final Object getOrFetch(String str, Function1 function1) {
        CacheEntry cacheEntry = (CacheEntry) this.cache.get(str);
        if (cacheEntry != null) {
            this.hits.incrementAndGet();
            cacheEntry.resetLives();
            return cacheEntry.value;
        }
        this.misses.incrementAndGet();
        Object objInvoke = function1.invoke(str);
        ConcurrentHashMap concurrentHashMap = this.cache;
        CacheEntry cacheEntry2 = new CacheEntry();
        cacheEntry2.this$0 = this;
        cacheEntry2.key = str;
        cacheEntry2.value = objInvoke;
        cacheEntry2.lives = 2;
        cacheEntry2.lastValidPurge = -1000L;
        VarHandle.storeStoreFence();
        concurrentHashMap.put(str, cacheEntry2);
        return objInvoke;
    }

    public final void purgeUnless(Function1 function1) {
        boolean z;
        for (Map.Entry entry : this.cache.entrySet()) {
            String str = (String) entry.getKey();
            CacheEntry cacheEntry = (CacheEntry) entry.getValue();
            if (((Boolean) function1.invoke(str)).booleanValue()) {
                cacheEntry.resetLives();
            } else {
                ((SystemClockImpl) cacheEntry.this$0.systemClock).getClass();
                long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                synchronized (cacheEntry.key) {
                    if (jElapsedRealtime - cacheEntry.lastValidPurge >= 1000) {
                        cacheEntry.lastValidPurge = jElapsedRealtime;
                        int i = cacheEntry.lives - 1;
                        cacheEntry.lives = i;
                        z = i <= 0;
                    }
                }
                if (z) {
                    this.cache.remove(str);
                }
            }
        }
    }
}
