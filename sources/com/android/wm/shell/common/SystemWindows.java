package com.android.wm.shell.common;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Slog;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.IScrollCaptureResponseListener;
import android.view.IWindow;
import android.view.IWindowManager;
import android.view.IWindowSessionCallback;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.ScrollCaptureResponse;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowRelayoutResult;
import android.view.WindowlessWindowManager;
import android.view.inputmethod.ImeTracker;
import com.android.internal.os.IResultReceiver;
import com.android.wm.shell.common.DisplayController;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemWindows {
    public DisplayController mDisplayController;
    public AnonymousClass1 mDisplayListener;
    public SparseArray mPerDisplay;
    public HashMap mViewRoots;
    public IWindowManager mWmService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PerDisplay {
        public int mDisplayId;
        public SparseArray mWwms;
        public /* synthetic */ SystemWindows this$0;

        public final void setShellRootAccessibilityWindow(View view) {
            int i = this.mDisplayId;
            if (((SysUiWindowManager) this.mWwms.get(1)) == null) {
                return;
            }
            try {
                SystemWindows systemWindows = this.this$0;
                systemWindows.mWmService.setShellRootAccessibilityWindow(i, 1, view != null ? ((SurfaceControlViewHost) systemWindows.mViewRoots.get(view)).getWindowToken() : null);
            } catch (RemoteException e) {
                Slog.e("SystemWindows", "Error setting accessibility window for " + i + ":1", e);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SysUiWindowManager extends WindowlessWindowManager {
        public HashMap mLeashForWindow;

        public final SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setContainerLayer().setName("SystemWindowLeash").setHidden(false).setParent(((WindowlessWindowManager) this).mRootSurface).setCallsite("SysUiWIndowManager#attachToParentSurface").build();
            synchronized (this) {
                this.mLeashForWindow.put(iWindow.asBinder(), surfaceControlBuild);
            }
            return surfaceControlBuild;
        }

        public final SurfaceControl getSurfaceControlForWindow(View view) {
            SurfaceControl surfaceControl;
            synchronized (this) {
                surfaceControl = (SurfaceControl) this.mLeashForWindow.get(getWindowBinder(view));
            }
            return surfaceControl;
        }

        public final void remove(IBinder iBinder) {
            super.remove(iBinder);
            synchronized (this) {
                new SurfaceControl.Transaction().remove((SurfaceControl) this.mLeashForWindow.get(iBinder)).apply();
                this.mLeashForWindow.remove(iBinder);
            }
        }
    }

    public final void addView(View view, WindowManager.LayoutParams layoutParams, int i) {
        SurfaceControl surfaceControlAddShellRoot;
        PerDisplay perDisplay = (PerDisplay) this.mPerDisplay.get(i);
        if (perDisplay == null) {
            perDisplay = new PerDisplay();
            perDisplay.this$0 = this;
            perDisplay.mWwms = new SparseArray();
            perDisplay.mDisplayId = i;
            VarHandle.storeStoreFence();
            this.mPerDisplay.put(i, perDisplay);
        }
        int i2 = perDisplay.mDisplayId;
        SystemWindows systemWindows = perDisplay.this$0;
        DisplayController displayController = systemWindows.mDisplayController;
        SysUiWindowManager sysUiWindowManager = (SysUiWindowManager) perDisplay.mWwms.get(1);
        if (sysUiWindowManager == null) {
            try {
                surfaceControlAddShellRoot = systemWindows.mWmService.addShellRoot(i2, new ContainerWindow(), 1);
            } catch (RemoteException unused) {
                surfaceControlAddShellRoot = null;
            }
            if (surfaceControlAddShellRoot == null) {
                Slog.e("SystemWindows", "Unable to get root surfacecontrol for systemui");
                sysUiWindowManager = null;
            } else {
                SysUiWindowManager sysUiWindowManager2 = new SysUiWindowManager(displayController.getDisplayContext(i2).getResources().getConfiguration(), surfaceControlAddShellRoot, null);
                sysUiWindowManager2.mLeashForWindow = new HashMap();
                VarHandle.storeStoreFence();
                perDisplay.mWwms.put(1, sysUiWindowManager2);
                sysUiWindowManager = sysUiWindowManager2;
            }
        }
        if (sysUiWindowManager == null) {
            Slog.e("SystemWindows", "Unable to create systemui root");
            return;
        }
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(view.getContext(), displayController.mDisplayManager.getDisplay(i2), sysUiWindowManager, "SystemWindows");
        layoutParams.flags |= 16777216;
        surfaceControlViewHost.setView(view, layoutParams);
        systemWindows.mViewRoots.put(view, surfaceControlViewHost);
        perDisplay.setShellRootAccessibilityWindow(view);
    }

    public final SurfaceControl getViewSurface(View view) {
        for (int i = 0; i < this.mPerDisplay.size(); i++) {
            for (int i2 = 0; i2 < ((PerDisplay) this.mPerDisplay.valueAt(i)).mWwms.size(); i2++) {
                SurfaceControl surfaceControlForWindow = ((SysUiWindowManager) ((PerDisplay) this.mPerDisplay.valueAt(i)).mWwms.valueAt(i2)).getSurfaceControlForWindow(view);
                if (surfaceControlForWindow != null) {
                    return surfaceControlForWindow;
                }
            }
        }
        return null;
    }

    public final boolean requestInputFocus(View view, boolean z) {
        SurfaceControlViewHost surfaceControlViewHost = (SurfaceControlViewHost) this.mViewRoots.get(view);
        if (surfaceControlViewHost != null) {
            return surfaceControlViewHost.requestInputFocus(z);
        }
        Slog.e("SystemWindows", "Couldn't get focus grant token since view does not exist in SystemWindow:" + view);
        return false;
    }

    public final void setShellRootAccessibilityWindow(View view) {
        PerDisplay perDisplay = (PerDisplay) this.mPerDisplay.get(0);
        if (perDisplay == null) {
            return;
        }
        perDisplay.setShellRootAccessibilityWindow(view);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ContainerWindow extends IWindow.Stub {
        public final void requestScrollCapture(IScrollCaptureResponseListener iScrollCaptureResponseListener) {
            try {
                iScrollCaptureResponseListener.onScrollCaptureResponse(new ScrollCaptureResponse.Builder().setDescription("Not Implemented").build());
            } catch (RemoteException unused) {
            }
        }

        public final void dispatchGetNewSurface() {
        }

        public final void dispatchWindowShown() {
        }

        public final void closeSystemDialogs(String str) {
        }

        public final void dispatchDragEvent(DragEvent dragEvent) {
        }

        public final void dumpWindow(ParcelFileDescriptor parcelFileDescriptor) {
        }

        public final void dispatchAppVisibility(boolean z, int i) {
        }

        public final void hideInsets(int i, ImeTracker.Token token) {
        }

        public final void insetsControlChanged(InsetsState insetsState, InsetsSourceControl.Array array) {
        }

        public final void moved(int i, int i2) {
        }

        public final void requestAppKeyboardShortcuts(IResultReceiver iResultReceiver, int i) {
        }

        public final void showInsets(int i, ImeTracker.Token token) {
        }

        public final void executeCommand(String str, String str2, ParcelFileDescriptor parcelFileDescriptor) {
        }

        public final void dispatchWallpaperCommand(String str, int i, int i2, int i3, Bundle bundle) {
        }

        public final void dispatchWallpaperOffsets(float f, float f2, float f3, float f4, float f5) {
        }

        public final void resized(WindowRelayoutResult windowRelayoutResult, boolean z, boolean z2, int i, boolean z3, boolean z4) {
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.common.SystemWindows$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayController.OnDisplaysChangedListener {
        public /* synthetic */ SystemWindows this$0;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            PerDisplay perDisplay = (PerDisplay) this.this$0.mPerDisplay.get(i);
            if (perDisplay == null) {
                return;
            }
            for (int i2 = 0; i2 < perDisplay.mWwms.size(); i2++) {
                ((SysUiWindowManager) perDisplay.mWwms.valueAt(i2)).setConfiguration(configuration);
            }
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayAdded(int i) {
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.common.SystemWindows$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends IWindowSessionCallback.Stub {
        public final void onAnimatorScaleChanged(float f) {
        }
    }
}
