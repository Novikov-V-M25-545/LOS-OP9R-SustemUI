package com.android.wm.shell.common;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.hardware.display.DisplayTopology;
import android.util.Size;
import android.util.SparseArray;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.IDisplayWindowListener;
import android.view.IWindowManager;
import android.view.InsetsState;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayController {
    public DisplayChangeController mChangeController;
    public Context mContext;
    public DesktopState mDesktopState;
    public ArrayList mDisplayChangedListeners;
    public DisplayWindowListenerImpl mDisplayContainerListener;
    public DisplayManager mDisplayManager;
    public DisplayTopology mDisplayTopology;
    public SparseArray mDisplays;
    public ShellExecutor mMainExecutor;
    public IWindowManager mWmService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplayRecord {
        public boolean mAnimationsDisabled;
        public Context mContext;
        public int mDisplayId;
        public DisplayLayout mDisplayLayout;
        public boolean mHasStatusAndNavBars;
        public InsetsState mInsetsState;
        public String mUniqueId;
        public /* synthetic */ DisplayController this$0;

        public final DisplayLayout createLayout(Context context, Display display) {
            DisplayLayout displayLayout;
            DisplayTopology displayTopology;
            RectF rectF;
            int i = this.mDisplayId;
            if (i == 0 || !this.mHasStatusAndNavBars) {
                displayLayout = new DisplayLayout(context, display);
            } else {
                displayLayout = new DisplayLayout();
                displayLayout.mNonDecorInsets = new Rect();
                displayLayout.mStableInsets = new Rect();
                displayLayout.mHasNavigationBar = false;
                displayLayout.mHasStatusBar = false;
                displayLayout.mNavBarFrameHeight = 0;
                displayLayout.mTaskbarFrameHeight = 0;
                displayLayout.mAllowSeamlessRotationDespiteNavBarMoving = false;
                displayLayout.mNavigationBarCanMove = false;
                displayLayout.mReverseDefaultRotation = false;
                displayLayout.mInsetsState = new InsetsState();
                DisplayInfo displayInfo = new DisplayInfo();
                display.getDisplayInfo(displayInfo);
                displayLayout.init(displayInfo, context.getResources(), true, true);
            }
            if (DesktopExperienceFlags.ENABLE_CONNECTED_DISPLAYS_WINDOW_DRAG.isTrue() && (displayTopology = this.this$0.mDisplayTopology) != null && (rectF = (RectF) displayTopology.getAbsoluteBounds().get(i)) != null) {
                displayLayout.mGlobalBoundsDp = rectF;
            }
            return displayLayout;
        }

        public final void setDisplayLayout(Context context, DisplayLayout displayLayout) {
            this.mContext = context;
            this.mDisplayLayout = displayLayout;
            Resources resources = context.getResources();
            displayLayout.mInsetsState = this.mInsetsState;
            displayLayout.recalcInsets(resources);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnDisplaysChangedListener {
        default void onDisplayConfigurationChanged(int i, Configuration configuration) {
        }

        default void onDisplayConfigurationChanged(int i, Configuration configuration, DisplayLayout displayLayout) {
            onDisplayConfigurationChanged(i, configuration);
        }

        default void onFixedRotationFinished() {
        }

        default void onDesktopModeEligibleChanged(int i) {
        }

        default void onDisplayAdded(int i) {
        }

        default void onDisplayRemoved(int i) {
        }

        default void onFixedRotationStarted(int i) {
        }

        default void onTopologyChanged(DisplayTopology displayTopology) {
        }

        default void onStableInsetsChanging(DisplayLayout displayLayout, int i) {
        }

        default void onKeepClearAreasChanged(int i, Set set, Set set2) {
        }
    }

    public final void addDisplayChangingController(DisplayChangeController.OnDisplayChangingListener onDisplayChangingListener) {
        this.mChangeController.mDisplayChangeListener.add(onDisplayChangingListener);
    }

    public final void addDisplayWindowListener(OnDisplaysChangedListener onDisplaysChangedListener) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplayChangedListeners.contains(onDisplaysChangedListener)) {
                    return;
                }
                this.mDisplayChangedListeners.add(onDisplaysChangedListener);
                for (int i = 0; i < this.mDisplays.size(); i++) {
                    onDisplaysChangedListener.onDisplayAdded(this.mDisplays.keyAt(i));
                }
                onDisplaysChangedListener.onTopologyChanged(this.mDisplayTopology);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Map getAllDisplaysByUniqueId() {
        HashMap map = new HashMap();
        for (int i = 0; i < this.mDisplays.size(); i++) {
            String str = ((DisplayRecord) this.mDisplays.valueAt(i)).mUniqueId;
            if (str != null) {
                map.put(str, Integer.valueOf(this.mDisplays.keyAt(i)));
            }
        }
        return map;
    }

    public final Context getDisplayContext(int i) {
        DisplayRecord displayRecord = (DisplayRecord) this.mDisplays.get(i);
        if (displayRecord != null) {
            return displayRecord.mContext;
        }
        return null;
    }

    public final DisplayLayout getDisplayLayout(int i) {
        DisplayRecord displayRecord = (DisplayRecord) this.mDisplays.get(i);
        if (displayRecord != null) {
            return displayRecord.mDisplayLayout;
        }
        return null;
    }

    public final InsetsState getInsetsState(int i) {
        DisplayRecord displayRecord = (DisplayRecord) this.mDisplays.get(i);
        if (displayRecord != null) {
            return displayRecord.mInsetsState;
        }
        return null;
    }

    public final void onDisplayAdded(int i) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplays.get(i) != null) {
                    return;
                }
                Display display = this.mDisplayManager.getDisplay(i);
                if (display == null) {
                    return;
                }
                Context contextCreateDisplayContext = i == 0 ? this.mContext : this.mContext.createDisplayContext(display);
                boolean zIsDesktopModeSupportedOnDisplay = DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() ? this.mDesktopState.isDesktopModeSupportedOnDisplay(i) : false;
                DisplayRecord displayRecord = new DisplayRecord();
                displayRecord.this$0 = this;
                displayRecord.mInsetsState = new InsetsState();
                displayRecord.mDisplayId = i;
                displayRecord.mHasStatusAndNavBars = zIsDesktopModeSupportedOnDisplay;
                displayRecord.mAnimationsDisabled = false;
                VarHandle.storeStoreFence();
                displayRecord.setDisplayLayout(contextCreateDisplayContext, displayRecord.createLayout(contextCreateDisplayContext, display));
                String uniqueId = display.getUniqueId();
                if (uniqueId != null) {
                    displayRecord.mUniqueId = uniqueId;
                }
                this.mDisplays.put(i, displayRecord);
                for (int i2 = 0; i2 < this.mDisplayChangedListeners.size(); i2++) {
                    ((OnDisplaysChangedListener) this.mDisplayChangedListeners.get(i2)).onDisplayAdded(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onDisplayTopologyChanged(DisplayTopology displayTopology) {
        if (displayTopology == null) {
            return;
        }
        this.mDisplayTopology = displayTopology;
        SparseArray absoluteBounds = displayTopology.getAbsoluteBounds();
        for (int i = 0; i < absoluteBounds.size(); i++) {
            DisplayLayout displayLayout = getDisplayLayout(absoluteBounds.keyAt(i));
            if (displayLayout != null) {
                displayLayout.mGlobalBoundsDp = (RectF) absoluteBounds.valueAt(i);
            }
        }
        for (int i2 = 0; i2 < this.mDisplayChangedListeners.size(); i2++) {
            ((OnDisplaysChangedListener) this.mDisplayChangedListeners.get(i2)).onTopologyChanged(displayTopology);
        }
    }

    public final void removeDisplayWindowListener(OnDisplaysChangedListener onDisplaysChangedListener) {
        synchronized (this.mDisplays) {
            this.mDisplayChangedListeners.remove(onDisplaysChangedListener);
        }
    }

    public final void updateDisplayLayout(int i, Rect rect, int i2, int i3) {
        DisplayLayout displayLayout = getDisplayLayout(i);
        Context displayContext = getDisplayContext(i);
        if (displayLayout == null || displayContext == null) {
            return;
        }
        boolean z = (i2 == i3 || i3 == -1) ? false : true;
        Size size = rect != null ? new Size(rect.width(), rect.height()) : null;
        if (z && size != null) {
            Resources resources = displayContext.getResources();
            displayLayout.rotateTo(i3, resources);
            displayLayout.mWidth = size.getWidth();
            displayLayout.mHeight = size.getHeight();
            displayLayout.recalcInsets(resources);
            return;
        }
        if (z) {
            displayLayout.rotateTo(i3, displayContext.getResources());
        } else if (rect != null) {
            Resources resources2 = displayContext.getResources();
            displayLayout.mWidth = size.getWidth();
            displayLayout.mHeight = size.getHeight();
            displayLayout.recalcInsets(resources2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplayWindowListenerImpl extends IDisplayWindowListener.Stub {
        public DisplayWindowListenerImpl() {
        }

        public final void onDesktopModeEligibleChanged(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(3);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public final void onDisplayAdded(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(0);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public final void onDisplayAnimationsDisabledChanged(int i, boolean z) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0);
        }

        public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7.f$2 = configuration;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7);
        }

        public final void onDisplayRemoved(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(1);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public final void onFixedRotationFinished(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(2);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public final void onFixedRotationStarted(int i, int i2) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3.f$2 = i2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3);
        }

        public final void onKeepClearAreasChanged(int i, List list, List list2) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$2 = list;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$3 = list2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4);
        }

        public final void onDisplayAddSystemDecorations(int i) {
        }

        public final void onDisplayRemoveSystemDecorations(int i) {
        }
    }
}
