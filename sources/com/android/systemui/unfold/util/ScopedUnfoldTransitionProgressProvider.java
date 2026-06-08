package com.android.systemui.unfold.util;

import android.os.Handler;
import android.os.Looper;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScopedUnfoldTransitionProgressProvider implements UnfoldTransitionProgressProvider, UnfoldTransitionProgressProvider.TransitionProgressListener {
    public boolean isReadyToHandleTransition;
    public boolean isTransitionRunning;
    public Handler progressHandler;
    public final UnfoldTransitionProgressProvider source;
    public final CopyOnWriteArrayList listeners = new CopyOnWriteArrayList();
    public final Object lock = new Object();
    public float lastTransitionProgress = -1.0f;

    public ScopedUnfoldTransitionProgressProvider(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        UnfoldTransitionProgressProvider unfoldTransitionProgressProvider2 = this.source;
        if (unfoldTransitionProgressProvider2 != null) {
            unfoldTransitionProgressProvider2.removeCallback(this);
        }
        if (unfoldTransitionProgressProvider == null) {
            this.source = null;
        } else {
            this.source = unfoldTransitionProgressProvider;
            unfoldTransitionProgressProvider.addCallback(this);
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void addCallback(Object obj) {
        this.listeners.add((UnfoldTransitionProgressProvider.TransitionProgressListener) obj);
    }

    public final void assertInProgressThread$1() {
        Handler handler = this.progressHandler;
        if (handler == null) {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("This thread is expected to have a looper.");
            }
            this.progressHandler = new Handler(looperMyLooper);
            return;
        }
        if (handler.getLooper().isCurrentThread()) {
            return;
        }
        throw new IllegalStateException(StringsKt__IndentKt.trimMargin$default("Receiving unfold transition callback from different threads.\n                    |Current: " + Thread.currentThread() + "\n                    |expected: " + handler.getLooper().getThread()).toString());
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        assertInProgressThread$1();
        synchronized (this.lock) {
            try {
                if (this.isReadyToHandleTransition) {
                    Iterator it = this.listeners.iterator();
                    while (it.hasNext()) {
                        ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionFinished();
                    }
                }
                this.isTransitionRunning = false;
                this.lastTransitionProgress = -1.0f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinishing() {
        assertInProgressThread$1();
        synchronized (this.lock) {
            if (this.isReadyToHandleTransition) {
                Iterator it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionFinishing();
                }
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        assertInProgressThread$1();
        synchronized (this.lock) {
            try {
                if (this.isReadyToHandleTransition) {
                    Iterator it = this.listeners.iterator();
                    while (it.hasNext()) {
                        ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionProgress(f);
                    }
                }
                this.lastTransitionProgress = f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        assertInProgressThread$1();
        synchronized (this.lock) {
            this.isTransitionRunning = true;
            if (this.isReadyToHandleTransition) {
                Iterator it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionStarted();
                }
            }
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void removeCallback(Object obj) {
        this.listeners.remove((UnfoldTransitionProgressProvider.TransitionProgressListener) obj);
    }

    public final void setReadyToHandleTransition(boolean z) {
        synchronized (this.lock) {
            this.isReadyToHandleTransition = z;
            Handler handler = this.progressHandler;
            if (handler != null) {
                ScopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0 scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0 = new ScopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0();
                scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                if (handler.getLooper().isCurrentThread()) {
                    scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0.invoke();
                } else {
                    ScopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0 scopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0 = new ScopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0();
                    scopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0.function = scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    handler.post(scopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0);
                }
            }
        }
    }
}
