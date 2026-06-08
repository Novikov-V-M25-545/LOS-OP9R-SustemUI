package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.Dumpable;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BigPictureStatsManager implements Dumpable {
    public List durations;
    public LatencyTracker latencyTracker;
    public Object lock;
    public CoroutineDispatcher mainDispatcher;
    public ConcurrentHashMap startTimes;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.BigPictureStatsManager$trackEvent$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $duration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, Continuation continuation) {
            super(2, continuation);
            this.$duration = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BigPictureStatsManager.this.new AnonymousClass3(this.$duration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BigPictureStatsManager.this.latencyTracker.logAction(23, this.$duration);
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        synchronized (this.lock) {
            if (this.durations.isEmpty()) {
                printWriter.println("No entries");
                return;
            }
            int iIntValue = ((Number) CollectionsKt.maxOrThrow(this.durations)).intValue();
            Iterator it = this.durations.iterator();
            double dIntValue = 0.0d;
            int i = 0;
            while (it.hasNext()) {
                dIntValue += (double) ((Number) it.next()).intValue();
                i++;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
            int iRoundToInt = MathKt.roundToInt(i == 0 ? Double.NaN : dIntValue / ((double) i));
            int iIntValue2 = ((Number) CollectionsKt.sorted((ArrayList) this.durations).get(MathKt.roundToInt(0.9d * ((double) r2.size())) - 1)).intValue();
            int iIntValue3 = ((Number) CollectionsKt.sorted((ArrayList) this.durations).get(MathKt.roundToInt(0.99d * ((double) r3.size())) - 1)).intValue();
            IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
            indentingPrintWriter.println("Lazy-loaded " + ((ArrayList) this.durations).size() + " images:");
            indentingPrintWriter.increaseIndent();
            indentingPrintWriter.println("Avg: " + iRoundToInt + " ms");
            indentingPrintWriter.println("Max: " + iIntValue + " ms");
            indentingPrintWriter.println("P90: " + iIntValue2 + " ms");
            indentingPrintWriter.println("P99: " + iIntValue3 + " ms");
        }
    }

    public final Integer onEnd(String str) {
        Long l = (Long) this.startTimes.remove(str);
        if (l != null) {
            return Integer.valueOf((int) ((System.nanoTime() - l.longValue()) / ((long) 1000000)));
        }
        Log.wtf("BigPictureStatsManager", "No matching begin call for this " + str);
        return null;
    }

    public final Object trackEvent(int i, Continuation continuation) throws Throwable {
        synchronized (this.lock) {
            this.durations.add(new Integer(i));
        }
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new AnonymousClass3(i, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
