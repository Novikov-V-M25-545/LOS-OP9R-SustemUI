package com.android.systemui.settings;

import android.hardware.display.DisplayManager;
import android.os.Trace;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayTrackerImpl$displayChangedListener$1 implements DisplayManager.DisplayListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayTrackerImpl this$0;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        List<DisplayTrackerImpl.DisplayTrackerDataItem> list;
        switch (this.$r8$classId) {
            case 0:
                DisplayTrackerImpl displayTrackerImpl = this.this$0;
                boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled) {
                    Trace.traceBegin(4096L, "DisplayTrackerImpl.displayChangedDisplayListener#onDisplayAdded");
                }
                try {
                    synchronized (displayTrackerImpl.displayCallbacks) {
                        list = CollectionsKt.toList(displayTrackerImpl.displayCallbacks);
                    }
                    Assert.isNotMainThread();
                    for (DisplayTrackerImpl.DisplayTrackerDataItem displayTrackerDataItem : list) {
                        if (displayTrackerDataItem.callback.get() != null) {
                            Executor executor = displayTrackerDataItem.executor;
                            DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 = new DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1(0);
                            displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$it = displayTrackerDataItem;
                            displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$displayId$inlined = i;
                            VarHandle.storeStoreFence();
                            executor.execute(displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1);
                        }
                    }
                    if (zIsTagEnabled) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        List list;
        List list2;
        switch (this.$r8$classId) {
            case 0:
                DisplayTrackerImpl displayTrackerImpl = this.this$0;
                boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled) {
                    Trace.traceBegin(4096L, "DisplayTrackerImpl.displayChangedDisplayListener#onDisplayChanged");
                }
                try {
                    synchronized (displayTrackerImpl.displayCallbacks) {
                        list = CollectionsKt.toList(displayTrackerImpl.displayCallbacks);
                    }
                    DisplayTrackerImpl.access$onDisplayChanged(displayTrackerImpl, i, list);
                    if (zIsTagEnabled) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                DisplayTrackerImpl displayTrackerImpl2 = this.this$0;
                boolean zIsTagEnabled2 = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled2) {
                    Trace.traceBegin(4096L, "DisplayTrackerImpl.displayBrightnessChangedDisplayListener#onDisplayChanged");
                }
                try {
                    synchronized (displayTrackerImpl2.brightnessCallbacks) {
                        list2 = CollectionsKt.toList(displayTrackerImpl2.brightnessCallbacks);
                    }
                    DisplayTrackerImpl.access$onDisplayChanged(displayTrackerImpl2, i, list2);
                    if (zIsTagEnabled2) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (zIsTagEnabled2) {
                        Trace.traceEnd(4096L);
                    }
                }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        List<DisplayTrackerImpl.DisplayTrackerDataItem> list;
        switch (this.$r8$classId) {
            case 0:
                DisplayTrackerImpl displayTrackerImpl = this.this$0;
                boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled) {
                    Trace.traceBegin(4096L, "DisplayTrackerImpl.displayChangedDisplayListener#onDisplayRemoved");
                }
                try {
                    synchronized (displayTrackerImpl.displayCallbacks) {
                        list = CollectionsKt.toList(displayTrackerImpl.displayCallbacks);
                    }
                    Assert.isNotMainThread();
                    for (DisplayTrackerImpl.DisplayTrackerDataItem displayTrackerDataItem : list) {
                        if (displayTrackerDataItem.callback.get() != null) {
                            Executor executor = displayTrackerDataItem.executor;
                            DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 = new DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1(1);
                            displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$it = displayTrackerDataItem;
                            displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$displayId$inlined = i;
                            VarHandle.storeStoreFence();
                            executor.execute(displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1);
                        }
                    }
                    if (zIsTagEnabled) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                return;
        }
    }

    private final void onDisplayAdded$com$android$systemui$settings$DisplayTrackerImpl$displayBrightnessChangedListener$1(int i) {
    }

    private final void onDisplayRemoved$com$android$systemui$settings$DisplayTrackerImpl$displayBrightnessChangedListener$1(int i) {
    }
}
