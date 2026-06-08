package com.android.systemui.settings;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayTrackerImpl implements DisplayTracker {
    public Handler backgroundHandler;
    public List brightnessCallbacks;
    public DisplayTrackerImpl$displayChangedListener$1 displayBrightnessChangedListener;
    public List displayCallbacks;
    public DisplayTrackerImpl$displayChangedListener$1 displayChangedListener;
    public DisplayManager displayManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplayTrackerDataItem {
        public final WeakReference callback;
        public final Executor executor;

        public DisplayTrackerDataItem(WeakReference weakReference, Executor executor) {
            this.callback = weakReference;
            this.executor = executor;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayTrackerDataItem)) {
                return false;
            }
            DisplayTrackerDataItem displayTrackerDataItem = (DisplayTrackerDataItem) obj;
            return Intrinsics.areEqual(this.callback, displayTrackerDataItem.callback) && Intrinsics.areEqual(this.executor, displayTrackerDataItem.executor);
        }

        public final int hashCode() {
            return this.executor.hashCode() + (this.callback.hashCode() * 31);
        }

        public final String toString() {
            return "DisplayTrackerDataItem(callback=" + this.callback + ", executor=" + this.executor + ")";
        }
    }

    public static final void access$onDisplayChanged(DisplayTrackerImpl displayTrackerImpl, int i, List list) {
        Assert.isNotMainThread();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DisplayTrackerDataItem displayTrackerDataItem = (DisplayTrackerDataItem) it.next();
            if (displayTrackerDataItem.callback.get() != null) {
                Executor executor = displayTrackerDataItem.executor;
                DisplayTrackerImpl$onDisplayChanged$$inlined$notifySubscribers$1 displayTrackerImpl$onDisplayChanged$$inlined$notifySubscribers$1 = new DisplayTrackerImpl$onDisplayChanged$$inlined$notifySubscribers$1();
                displayTrackerImpl$onDisplayChanged$$inlined$notifySubscribers$1.$it = displayTrackerDataItem;
                VarHandle.storeStoreFence();
                executor.execute(displayTrackerImpl$onDisplayChanged$$inlined$notifySubscribers$1);
            }
        }
    }

    public final void addDisplayChangeCallback(DisplayTracker.Callback callback, Executor executor) {
        synchronized (this.displayCallbacks) {
            try {
                if (this.displayCallbacks.isEmpty()) {
                    this.displayManager.registerDisplayListener(this.displayChangedListener, this.backgroundHandler);
                }
                this.displayCallbacks.add(new DisplayTrackerDataItem(new WeakReference(callback), executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void getDisplayBrightnessChangedListener$annotations() {
    }

    public static /* synthetic */ void getDisplayChangedListener$annotations() {
    }
}
