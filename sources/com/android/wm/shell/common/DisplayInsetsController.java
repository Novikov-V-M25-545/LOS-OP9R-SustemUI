package com.android.wm.shell.common;

import android.content.ComponentName;
import android.os.RemoteException;
import android.util.Slog;
import android.util.SparseArray;
import android.view.IDisplayWindowInsetsController;
import android.view.IWindowManager;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.inputmethod.ImeTracker;
import com.android.wm.shell.common.DisplayController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayInsetsController implements DisplayController.OnDisplaysChangedListener {
    public DisplayController mDisplayController;
    public CopyOnWriteArrayList mGlobalListeners;
    public SparseArray mInsetsPerDisplay;
    public SparseArray mListeners;
    public ShellExecutor mMainExecutor;
    public IWindowManager mWmService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnInsetsChangedListener {
        default void insetsChanged(InsetsState insetsState) {
        }

        default void insetsChanged(int i, InsetsState insetsState) {
            insetsChanged(insetsState);
        }

        default void hideInsets(int i, ImeTracker.Token token) {
        }

        default void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
        }

        default void setImeInputTargetRequestedVisibility(boolean z, ImeTracker.Token token) {
        }

        default void showInsets(int i, ImeTracker.Token token) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PerDisplay {
        public int mDisplayId;
        public /* synthetic */ DisplayInsetsController this$0;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class DisplayWindowInsetsControllerImpl extends IDisplayWindowInsetsController.Stub {
            public DisplayWindowInsetsControllerImpl() {
            }

            public final void hideInsets(int i, ImeTracker.Token token) {
                ShellExecutor shellExecutor = PerDisplay.this.this$0.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2(0);
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$1 = i;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$2 = token;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2);
            }

            public final void insetsChanged(InsetsState insetsState) {
                ShellExecutor shellExecutor = PerDisplay.this.this$0.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0(1);
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0.f$1 = insetsState;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0);
            }

            public final void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
                ShellExecutor shellExecutor = PerDisplay.this.this$0.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3();
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3.f$1 = insetsState;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3.f$2 = insetsSourceControlArr;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3);
            }

            public final void setImeInputTargetRequestedVisibility(boolean z, ImeTracker.Token token) {
                ShellExecutor shellExecutor = PerDisplay.this.this$0.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1();
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1.f$1 = z;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1.f$2 = token;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1);
            }

            public final void showInsets(int i, ImeTracker.Token token) {
                ShellExecutor shellExecutor = PerDisplay.this.this$0.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2(1);
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$1 = i;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$2 = token;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2);
            }

            public final void topFocusedWindowChanged(ComponentName componentName, int i) {
                ShellExecutor shellExecutor = PerDisplay.this.this$0.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0(0);
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0.f$1 = componentName;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0);
            }
        }
    }

    public final void addInsetsChangedListener(int i, OnInsetsChangedListener onInsetsChangedListener) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.mListeners.get(i);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.mListeners.put(i, copyOnWriteArrayList);
        }
        if (copyOnWriteArrayList.contains(onInsetsChangedListener)) {
            return;
        }
        copyOnWriteArrayList.add(onInsetsChangedListener);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        PerDisplay perDisplay = new PerDisplay();
        perDisplay.this$0 = this;
        PerDisplay.DisplayWindowInsetsControllerImpl displayWindowInsetsControllerImpl = perDisplay.new DisplayWindowInsetsControllerImpl();
        perDisplay.mDisplayId = i;
        VarHandle.storeStoreFence();
        try {
            this.mWmService.setDisplayWindowInsetsController(i, displayWindowInsetsControllerImpl);
        } catch (RemoteException unused) {
            Slog.w("DisplayInsetsController", "Unable to set insets controller on display " + i);
        }
        this.mInsetsPerDisplay.put(i, perDisplay);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        PerDisplay perDisplay = (PerDisplay) this.mInsetsPerDisplay.get(i);
        if (perDisplay == null) {
            return;
        }
        int i2 = perDisplay.mDisplayId;
        try {
            perDisplay.this$0.mWmService.setDisplayWindowInsetsController(i2, (IDisplayWindowInsetsController) null);
        } catch (RemoteException unused) {
            Slog.w("DisplayInsetsController", "Unable to remove insets controller on display " + i2);
        }
        this.mInsetsPerDisplay.remove(i);
    }

    public final void removeInsetsChangedListener(int i, OnInsetsChangedListener onInsetsChangedListener) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.mListeners.get(i);
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.remove(onInsetsChangedListener);
    }
}
