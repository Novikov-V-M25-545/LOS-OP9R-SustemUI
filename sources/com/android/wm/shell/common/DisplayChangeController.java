package com.android.wm.shell.common;

import android.graphics.Rect;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Slog;
import android.view.IDisplayChangeWindowCallback;
import android.view.IDisplayChangeWindowController;
import android.view.IWindowManager;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayChangeController {
    public DisplayChangeWindowControllerImpl mControllerImpl;
    public CopyOnWriteArrayList mDisplayChangeListener;
    public DisplayController mDisplayController;
    public ShellExecutor mMainExecutor;
    public IWindowManager mWmService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplayChangeWindowControllerImpl extends IDisplayChangeWindowController.Stub {
        public DisplayChangeWindowControllerImpl() {
        }

        public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, IDisplayChangeWindowCallback iDisplayChangeWindowCallback) {
            if (Trace.isTagEnabled(32L)) {
                Trace.beginAsyncSection("HandleRemoteDisplayChange", iDisplayChangeWindowCallback.hashCode());
            }
            ShellExecutor shellExecutor = DisplayChangeController.this.mMainExecutor;
            DisplayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0 displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0 = new DisplayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0();
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$1 = i;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$2 = i2;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$3 = i3;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$4 = displayAreaInfo;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$5 = iDisplayChangeWindowCallback;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnDisplayChangingListener {
        void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction);
    }

    public final void dispatchOnDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (Trace.isTagEnabled(32L)) {
            Trace.beginSection("dispatchOnDisplayChange");
        }
        Iterator it = this.mDisplayChangeListener.iterator();
        while (it.hasNext()) {
            ((OnDisplayChangingListener) it.next()).onDisplayChange(i, i2, i3, displayAreaInfo, windowContainerTransaction);
        }
        if (Trace.isTagEnabled(32L)) {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, IDisplayChangeWindowCallback iDisplayChangeWindowCallback) {
        DisplayController displayController = this.mDisplayController;
        DisplayLayout displayLayout = displayController.getDisplayLayout(i);
        if (displayLayout != null) {
            new Rect(0, 0, displayLayout.mWidth, displayLayout.mHeight);
            displayController.updateDisplayLayout(i, displayAreaInfo != null ? displayAreaInfo.configuration.windowConfiguration.getBounds() : null, i2, i3);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        dispatchOnDisplayChange(i, i2, i3, displayAreaInfo, windowContainerTransaction);
        long j = 32;
        j = 32;
        try {
            try {
                iDisplayChangeWindowCallback.continueDisplayChange(windowContainerTransaction);
                boolean zIsTagEnabled = Trace.isTagEnabled(32L);
                j = zIsTagEnabled;
                if (zIsTagEnabled) {
                    Trace.endAsyncSection("HandleRemoteDisplayChange", iDisplayChangeWindowCallback.hashCode());
                }
            } catch (RemoteException e) {
                Slog.e("DisplayChangeController", "Failed to continue handling display change", e);
                boolean zIsTagEnabled2 = Trace.isTagEnabled(32L);
                j = zIsTagEnabled2;
                if (zIsTagEnabled2) {
                    int iHashCode = iDisplayChangeWindowCallback.hashCode();
                    Trace.endAsyncSection("HandleRemoteDisplayChange", iHashCode);
                    j = iHashCode;
                }
            }
        } finally {
        }
    }
}
