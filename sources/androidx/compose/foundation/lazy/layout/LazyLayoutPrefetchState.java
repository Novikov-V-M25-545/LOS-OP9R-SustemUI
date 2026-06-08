package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutPrefetchState {
    public int idealNestedPrefetchCount;
    public int lastNumberOfNestedPrefetchItems;
    public final Function1 onNestedPrefetch;
    public PrefetchHandleProvider prefetchHandleProvider;
    public final PrefetchMetrics prefetchMetrics;
    public int realizedNestedPrefetchCount;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NestedPrefetchScopeImpl {
        public List _requests;
        public int nestedPrefetchItemCount;
        public /* synthetic */ LazyLayoutPrefetchState this$0;

        public final void schedulePrecomposition(int i) {
            LazyLayoutPrefetchState lazyLayoutPrefetchState = this.this$0;
            PrefetchHandleProvider prefetchHandleProvider = lazyLayoutPrefetchState.prefetchHandleProvider;
            if (prefetchHandleProvider == null) {
                return;
            }
            List list = this._requests;
            PrefetchMetrics prefetchMetrics = lazyLayoutPrefetchState.prefetchMetrics;
            PrefetchScheduler prefetchScheduler = prefetchHandleProvider.executor;
            if (prefetchScheduler instanceof AndroidPrefetchScheduler) {
            }
            list.add(prefetchHandleProvider.new HandleAndRequestImpl(i, prefetchMetrics, null));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PrefetchHandle {
        void cancel();

        void markAsUrgent();
    }

    public LazyLayoutPrefetchState(Function1 function1) {
        PrefetchMetrics prefetchMetrics = new PrefetchMetrics();
        long[] jArr = ScatterMapKt.EmptyGroup;
        prefetchMetrics.averagesByContentType = new MutableScatterMap();
        VarHandle.storeStoreFence();
        this.prefetchMetrics = prefetchMetrics;
        this.realizedNestedPrefetchCount = -1;
        this.idealNestedPrefetchCount = -1;
        this.onNestedPrefetch = function1;
    }

    /* JADX INFO: renamed from: schedulePrecompositionAndPremeasure-_EkL_-Y$foundation, reason: not valid java name */
    public final PrefetchHandle m167schedulePrecompositionAndPremeasure_EkL_Y$foundation(int i, long j, boolean z, Function1 function1) {
        PrefetchHandleProvider prefetchHandleProvider = this.prefetchHandleProvider;
        if (prefetchHandleProvider == null) {
            return DummyHandle.INSTANCE;
        }
        PrefetchScheduler prefetchScheduler = prefetchHandleProvider.executor;
        boolean z2 = prefetchScheduler instanceof AndroidPrefetchScheduler;
        if (z2) {
        }
        PrefetchHandleProvider.HandleAndRequestImpl handleAndRequestImpl = prefetchHandleProvider.new HandleAndRequestImpl(i, this.prefetchMetrics, function1);
        handleAndRequestImpl.premeasureConstraints = Constraints.m717boximpl(j);
        if (!z2) {
            prefetchScheduler.schedulePrefetch(handleAndRequestImpl);
        } else if (z) {
            AndroidPrefetchScheduler androidPrefetchScheduler = (AndroidPrefetchScheduler) prefetchScheduler;
            androidPrefetchScheduler.prefetchRequests.add(new PriorityTask(1, handleAndRequestImpl));
            if (!androidPrefetchScheduler.prefetchScheduled) {
                androidPrefetchScheduler.prefetchScheduled = true;
                androidPrefetchScheduler.view.post(androidPrefetchScheduler);
            }
        } else {
            AndroidPrefetchScheduler androidPrefetchScheduler2 = (AndroidPrefetchScheduler) prefetchScheduler;
            androidPrefetchScheduler2.prefetchRequests.add(new PriorityTask(0, handleAndRequestImpl));
            if (!androidPrefetchScheduler2.prefetchScheduled) {
                androidPrefetchScheduler2.prefetchScheduled = true;
                androidPrefetchScheduler2.view.post(androidPrefetchScheduler2);
            }
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i);
        return handleAndRequestImpl;
    }
}
