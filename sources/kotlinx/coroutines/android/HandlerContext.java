package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonDisposableHandle;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerContext extends MainCoroutineDispatcher implements Delay {
    public final Handler handler;
    public final HandlerContext immediate;
    public final boolean invokeImmediately;
    public final String name;

    /* JADX INFO: renamed from: kotlinx.coroutines.android.HandlerContext$invokeOnTimeout$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ Runnable $block;
        public /* synthetic */ HandlerContext this$0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            this.this$0.handler.removeCallbacks(this.$block);
        }
    }

    public HandlerContext(Handler handler, String str, boolean z) {
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z;
        this.immediate = z ? this : new HandlerContext(handler, str, true);
    }

    public final void cancelOnRejection(CoroutineContext coroutineContext, Runnable runnable) {
        JobKt.cancel(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        DefaultIoScheduler.INSTANCE.dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.handler.post(runnable)) {
            return;
        }
        cancelOnRejection(coroutineContext, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof HandlerContext)) {
            return false;
        }
        HandlerContext handlerContext = (HandlerContext) obj;
        return handlerContext.handler == this.handler && handlerContext.invokeImmediately == this.invokeImmediately;
    }

    public final int hashCode() {
        return (this.invokeImmediately ? 1231 : 1237) ^ System.identityHashCode(this.handler);
    }

    @Override // kotlinx.coroutines.Delay
    public final DisposableHandle invokeOnTimeout(long j, Runnable runnable, CoroutineContext coroutineContext) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (!this.handler.postDelayed(runnable, j)) {
            cancelOnRejection(coroutineContext, runnable);
            return NonDisposableHandle.INSTANCE;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$block = runnable;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return (this.invokeImmediately && Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.Delay
    public final void scheduleResumeAfterDelay(long j, CancellableContinuationImpl cancellableContinuationImpl) {
        HandlerContext$scheduleResumeAfterDelay$block$1 handlerContext$scheduleResumeAfterDelay$block$1 = new HandlerContext$scheduleResumeAfterDelay$block$1();
        handlerContext$scheduleResumeAfterDelay$block$1.$continuation = cancellableContinuationImpl;
        handlerContext$scheduleResumeAfterDelay$block$1.this$0 = this;
        VarHandle.storeStoreFence();
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (!this.handler.postDelayed(handlerContext$scheduleResumeAfterDelay$block$1, j)) {
            cancelOnRejection(cancellableContinuationImpl.context, handlerContext$scheduleResumeAfterDelay$block$1);
            return;
        }
        HandlerContext$$ExternalSyntheticLambda0 handlerContext$$ExternalSyntheticLambda0 = new HandlerContext$$ExternalSyntheticLambda0();
        handlerContext$$ExternalSyntheticLambda0.f$0 = this;
        handlerContext$$ExternalSyntheticLambda0.f$1 = handlerContext$scheduleResumeAfterDelay$block$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(handlerContext$$ExternalSyntheticLambda0);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        HandlerContext handlerContext;
        String str;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
        if (this == handlerContext2) {
            str = "Dispatchers.Main";
        } else {
            try {
                handlerContext = handlerContext2.immediate;
            } catch (UnsupportedOperationException unused) {
                handlerContext = null;
            }
            str = this == handlerContext ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.name;
        if (string == null) {
            string = this.handler.toString();
        }
        return this.invokeImmediately ? TextUndoManager$$ExternalSyntheticOutline0.m(string, ".immediate") : string;
    }

    public HandlerContext(Handler handler) {
        this(handler, null, false);
    }
}
