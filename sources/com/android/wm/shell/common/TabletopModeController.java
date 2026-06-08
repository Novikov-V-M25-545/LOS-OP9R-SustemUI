package com.android.wm.shell.common;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.SystemProperties;
import android.util.ArraySet;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TabletopModeController implements DisplayController.OnDisplaysChangedListener {
    public static final boolean PREFER_TOP_HALF_IN_TABLETOP = SystemProperties.getBoolean("persist.wm.debug.prefer_top_half_in_tabletop", true);
    public final Context mContext;
    public int mDevicePosture;
    public final DevicePostureController mDevicePostureController;
    public final DisplayController mDisplayController;
    public int mDisplayRotation;
    public Boolean mLastIsInTabletopModeForCallback;
    public final ShellExecutor mMainExecutor;
    final Runnable mOnEnterTabletopModeCallback;
    public final Set mTabletopModeRotations = new ArraySet();
    public final List mListeners = new ArrayList();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnTabletopModeChangedListener {
        void onTabletopModeChanged(boolean z);
    }

    public TabletopModeController(Context context, ShellInit shellInit, DevicePostureController devicePostureController, DisplayController displayController, ShellExecutor shellExecutor) {
        TabletopModeController$$ExternalSyntheticLambda1 tabletopModeController$$ExternalSyntheticLambda1 = new TabletopModeController$$ExternalSyntheticLambda1(0);
        tabletopModeController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnEnterTabletopModeCallback = tabletopModeController$$ExternalSyntheticLambda1;
        this.mDevicePosture = 0;
        this.mDisplayRotation = -1;
        this.mContext = context;
        this.mDevicePostureController = devicePostureController;
        this.mDisplayController = displayController;
        this.mMainExecutor = shellExecutor;
        TabletopModeController$$ExternalSyntheticLambda1 tabletopModeController$$ExternalSyntheticLambda12 = new TabletopModeController$$ExternalSyntheticLambda1(1);
        tabletopModeController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(tabletopModeController$$ExternalSyntheticLambda12, this);
    }

    public final boolean isInTabletopMode() {
        if (this.mDevicePosture == 2) {
            return ((ArraySet) this.mTabletopModeRotations).contains(Integer.valueOf(this.mDisplayRotation));
        }
        return false;
    }

    public final void mayBroadcastOnTabletopModeChange(boolean z) {
        Boolean bool = this.mLastIsInTabletopModeForCallback;
        if (bool == null || bool.booleanValue() != z) {
            List list = this.mListeners;
            TabletopModeController$$ExternalSyntheticLambda0 tabletopModeController$$ExternalSyntheticLambda0 = new TabletopModeController$$ExternalSyntheticLambda0();
            tabletopModeController$$ExternalSyntheticLambda0.f$0 = z;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(tabletopModeController$$ExternalSyntheticLambda0);
            this.mLastIsInTabletopModeForCallback = Boolean.valueOf(z);
        }
    }

    public final void onDevicePostureOrDisplayRotationChanged(int i, int i2) {
        boolean zIsInTabletopMode = isInTabletopMode();
        this.mDevicePosture = i;
        this.mDisplayRotation = i2;
        boolean zIsInTabletopMode2 = isInTabletopMode();
        Runnable runnable = this.mOnEnterTabletopModeCallback;
        ShellExecutor shellExecutor = this.mMainExecutor;
        ((HandlerExecutor) shellExecutor).removeCallbacks(runnable);
        if (zIsInTabletopMode || !zIsInTabletopMode2) {
            mayBroadcastOnTabletopModeChange(false);
        } else {
            ((HandlerExecutor) shellExecutor).executeDelayed(this.mOnEnterTabletopModeCallback, 1000L);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
        int displayRotation = configuration.windowConfiguration.getDisplayRotation();
        if (i != 0 || displayRotation == this.mDisplayRotation) {
            return;
        }
        onDevicePostureOrDisplayRotationChanged(this.mDevicePosture, displayRotation);
    }

    public void onInit() {
        DevicePostureController devicePostureController = this.mDevicePostureController;
        if (!devicePostureController.mListeners.contains(this)) {
            devicePostureController.mListeners.add(this);
            int i = devicePostureController.mDevicePosture;
            if (this.mDevicePosture != i) {
                onDevicePostureOrDisplayRotationChanged(i, this.mDisplayRotation);
            }
        }
        this.mDisplayController.addDisplayWindowListener(this);
        int[] intArray = this.mContext.getResources().getIntArray(R.array.config_displayCutoutSideOverrideArray);
        if (intArray == null || intArray.length == 0) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_FOLDABLE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_FOLDABLE, 1209522085953878031L, 0, null);
                return;
            }
            return;
        }
        for (int i2 : intArray) {
            if (i2 == 0) {
                ((ArraySet) this.mTabletopModeRotations).add(0);
            } else if (i2 == 90) {
                ((ArraySet) this.mTabletopModeRotations).add(1);
            } else if (i2 == 180) {
                ((ArraySet) this.mTabletopModeRotations).add(2);
            } else if (i2 == 270) {
                ((ArraySet) this.mTabletopModeRotations).add(3);
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_FOLDABLE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_FOLDABLE, -8225940378403785830L, 1, Long.valueOf(i2));
            }
        }
    }
}
