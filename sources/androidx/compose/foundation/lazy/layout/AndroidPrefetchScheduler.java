package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidPrefetchScheduler implements PrefetchScheduler, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long frameIntervalNs;
    public Choreographer choreographer;
    public long frameStartTimeNanos;
    public boolean isActive;
    public PriorityQueue prefetchRequests;
    public boolean prefetchScheduled;
    public PrefetchRequestScopeImpl scope;
    public View view;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PrefetchRequestScopeImpl {
        public boolean isFrameIdle;
        public long nextFrameTimeNs;

        public final long availableTimeNanos() {
            if (this.isFrameIdle) {
                return Long.MAX_VALUE;
            }
            return Math.max(0L, this.nextFrameTimeNs - System.nanoTime());
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.isActive) {
            this.frameStartTimeNanos = j;
            this.view.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.isActive = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.isActive = false;
        this.view.removeCallbacks(this);
        this.choreographer.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.prefetchRequests.isEmpty() || !this.prefetchScheduled || !this.isActive || this.view.getWindowVisibility() != 0) {
            this.prefetchScheduled = false;
            return;
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(this.view.getDrawingTime());
        this.scope.isFrameIdle = System.nanoTime() > (((long) 2) * frameIntervalNs) + nanos;
        this.scope.nextFrameTimeNs = Math.max(this.frameStartTimeNanos, nanos) + frameIntervalNs;
        boolean zRunRequest = false;
        while (!this.prefetchRequests.isEmpty() && !zRunRequest) {
            if (this.scope.isFrameIdle) {
                Trace.beginSection("compose:lazy:prefetch:idle_frame");
                try {
                    zRunRequest = runRequest();
                } finally {
                    Trace.endSection();
                }
            } else {
                zRunRequest = runRequest();
            }
        }
        if (zRunRequest) {
            this.choreographer.postFrameCallback(this);
        } else {
            this.prefetchScheduled = false;
        }
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
    }

    public final boolean runRequest() {
        long jAvailableTimeNanos = this.scope.availableTimeNanos();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jAvailableTimeNanos);
        boolean z = true;
        if (jAvailableTimeNanos > 0) {
            Object objPeek = this.prefetchRequests.peek();
            objPeek.getClass();
            if (!((PriorityTask) objPeek).request.execute(this.scope)) {
                this.prefetchRequests.poll();
                z = false;
            }
            this.scope.isFrameIdle = false;
        }
        return z;
    }

    @Override // androidx.compose.foundation.lazy.layout.PrefetchScheduler
    public final void schedulePrefetch(PrefetchHandleProvider.HandleAndRequestImpl handleAndRequestImpl) {
        this.prefetchRequests.add(new PriorityTask(1, handleAndRequestImpl));
        if (this.prefetchScheduled) {
            return;
        }
        this.prefetchScheduled = true;
        this.view.post(this);
    }
}
