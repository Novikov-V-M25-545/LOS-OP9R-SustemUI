package com.android.systemui.unfold.updates;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.RemoteException;
import android.os.Trace;
import android.view.Display;
import com.android.systemui.unfold.util.CallbackController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RotationChangeProvider implements CallbackController {
    public Handler bgHandler;
    public Handler callbackHandler;
    public Context context;
    public RotationDisplayListener displayListener;
    public DisplayManager displayManager;
    public AtomicInteger lastRotation;
    public CopyOnWriteArrayList listeners;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface RotationListener {
        void onRotationChanged(int i);
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.updates.RotationChangeProvider$addCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ RotationListener $listener;
        public /* synthetic */ RotationChangeProvider this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.listeners.isEmpty()) {
                RotationChangeProvider rotationChangeProvider = this.this$0;
                rotationChangeProvider.getClass();
                try {
                    rotationChangeProvider.displayManager.registerDisplayListener(rotationChangeProvider.displayListener, rotationChangeProvider.callbackHandler);
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
            this.this$0.listeners.add(this.$listener);
        }
    }

    public final void addCallback(RotationListener rotationListener) {
        Handler handler = this.bgHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$listener = rotationListener;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RotationDisplayListener implements DisplayManager.DisplayListener {
        public /* synthetic */ RotationChangeProvider this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            Trace.beginSection("RotationChangeProvider.RotationDisplayListener#onDisplayChanged");
            try {
                Display display = this.this$0.context.getDisplay();
                if (display == null) {
                    return;
                }
                if (i == display.getDisplayId()) {
                    int rotation = display.getRotation();
                    if (this.this$0.lastRotation.getAndSet(rotation) != rotation) {
                        Iterator it = this.this$0.listeners.iterator();
                        while (it.hasNext()) {
                            ((RotationListener) it.next()).onRotationChanged(rotation);
                        }
                    }
                }
            } finally {
                Trace.endSection();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }
}
