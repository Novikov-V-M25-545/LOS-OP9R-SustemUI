package com.google.common.util.concurrent;

import com.android.settingslib.notification.modes.ZenIconLoader$$ExternalSyntheticLambda1;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.FluentFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AbstractCatchingFuture$CatchingFuture extends FluentFuture.TrustedFuture implements Runnable {
    public Class exceptionType;
    public ZenIconLoader$$ExternalSyntheticLambda1 fallback;
    public FluentFuture inputFuture;

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.exceptionType = null;
        this.fallback = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        String str;
        FluentFuture fluentFuture = this.inputFuture;
        Class cls = this.exceptionType;
        ZenIconLoader$$ExternalSyntheticLambda1 zenIconLoader$$ExternalSyntheticLambda1 = this.fallback;
        String strPendingToString = super.pendingToString();
        if (fluentFuture != null) {
            str = "inputFuture=[" + fluentFuture + "], ";
        } else {
            str = "";
        }
        if (cls == null || zenIconLoader$$ExternalSyntheticLambda1 == null) {
            if (strPendingToString != null) {
                return str.concat(strPendingToString);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + zenIconLoader$$ExternalSyntheticLambda1 + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        FluentFuture fluentFuture = this.inputFuture;
        Class cls = this.exceptionType;
        ZenIconLoader$$ExternalSyntheticLambda1 zenIconLoader$$ExternalSyntheticLambda1 = this.fallback;
        if (((zenIconLoader$$ExternalSyntheticLambda1 == null) || ((fluentFuture == null) | (cls == null))) || (this.value instanceof AbstractFuture.Cancellation)) {
            return;
        }
        this.inputFuture = null;
        if (fluentFuture != null) {
            try {
                th = fluentFuture.tryInternalFastPathGetFailure();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = new NullPointerException("Future type " + fluentFuture.getClass() + " threw " + e.getClass() + " without a cause");
                }
                th = cause;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            th = null;
        }
        Object done = th == null ? Futures.getDone(fluentFuture) : null;
        if (th == null) {
            set(done);
            return;
        }
        if (!cls.isInstance(th)) {
            setFuture(fluentFuture);
            return;
        }
        try {
            Object objApply = zenIconLoader$$ExternalSyntheticLambda1.apply(th);
            this.exceptionType = null;
            this.fallback = null;
            set(objApply);
        } catch (Throwable th3) {
            try {
                if (th3 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                setException(th3);
            } finally {
                this.exceptionType = null;
                this.fallback = null;
            }
        }
    }
}
