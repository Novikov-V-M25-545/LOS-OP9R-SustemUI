package com.android.wm.shell.hidedisplaycutout;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.hidedisplaycutout.HideDisplayCutoutOrganizer;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideDisplayCutoutController implements ConfigurationChangeListener {
    public Context mContext;
    boolean mEnabled;
    public HideDisplayCutoutOrganizer mOrganizer;
    public ShellCommandHandler mShellCommandHandler;
    public ShellController mShellController;

    public static HideDisplayCutoutController create(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, ShellExecutor shellExecutor) {
        if (!SystemProperties.getBoolean("ro.support_hide_display_cutout", false)) {
            return null;
        }
        HideDisplayCutoutOrganizer hideDisplayCutoutOrganizer = new HideDisplayCutoutOrganizer(shellExecutor);
        hideDisplayCutoutOrganizer.mDisplayAreaMap = new ArrayMap();
        hideDisplayCutoutOrganizer.mDefaultDisplayBounds = new Rect();
        hideDisplayCutoutOrganizer.mCurrentDisplayBounds = new Rect();
        Insets insets = Insets.NONE;
        hideDisplayCutoutOrganizer.mDefaultCutoutInsets = insets;
        hideDisplayCutoutOrganizer.mCurrentCutoutInsets = insets;
        HideDisplayCutoutOrganizer.AnonymousClass1 anonymousClass1 = new HideDisplayCutoutOrganizer.AnonymousClass1();
        anonymousClass1.this$0 = hideDisplayCutoutOrganizer;
        VarHandle.storeStoreFence();
        hideDisplayCutoutOrganizer.mListener = anonymousClass1;
        hideDisplayCutoutOrganizer.mContext = context;
        hideDisplayCutoutOrganizer.mDisplayController = displayController;
        VarHandle.storeStoreFence();
        HideDisplayCutoutController hideDisplayCutoutController = new HideDisplayCutoutController();
        hideDisplayCutoutController.mContext = context;
        hideDisplayCutoutController.mShellCommandHandler = shellCommandHandler;
        hideDisplayCutoutController.mShellController = shellController;
        hideDisplayCutoutController.mOrganizer = hideDisplayCutoutOrganizer;
        HideDisplayCutoutController$$ExternalSyntheticLambda0 hideDisplayCutoutController$$ExternalSyntheticLambda0 = new HideDisplayCutoutController$$ExternalSyntheticLambda0();
        hideDisplayCutoutController$$ExternalSyntheticLambda0.f$0 = hideDisplayCutoutController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(hideDisplayCutoutController$$ExternalSyntheticLambda0, hideDisplayCutoutController);
        VarHandle.storeStoreFence();
        return hideDisplayCutoutController;
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onConfigurationChanged(Configuration configuration) {
        updateStatus();
    }

    public void updateStatus() {
        HideDisplayCutoutOrganizer hideDisplayCutoutOrganizer = this.mOrganizer;
        boolean z = this.mContext.getResources().getBoolean(R.bool.config_isDisplayHingeAlwaysSeparating);
        if (z == this.mEnabled) {
            return;
        }
        this.mEnabled = z;
        if (!z) {
            hideDisplayCutoutOrganizer.updateBoundsAndOffsets(false);
            hideDisplayCutoutOrganizer.mDisplayController.removeDisplayWindowListener(hideDisplayCutoutOrganizer.mListener);
            hideDisplayCutoutOrganizer.unregisterOrganizer();
            return;
        }
        hideDisplayCutoutOrganizer.mDisplayController.addDisplayWindowListener(hideDisplayCutoutOrganizer.mListener);
        DisplayLayout displayLayout = hideDisplayCutoutOrganizer.mDisplayController.getDisplayLayout(0);
        if (displayLayout != null) {
            hideDisplayCutoutOrganizer.mRotation = displayLayout.mRotation;
        }
        List listRegisterOrganizer = hideDisplayCutoutOrganizer.registerOrganizer(6);
        for (int i = 0; i < listRegisterOrganizer.size(); i++) {
            hideDisplayCutoutOrganizer.addDisplayAreaInfoAndLeashToMap(((DisplayAreaAppearedInfo) listRegisterOrganizer.get(i)).getDisplayAreaInfo(), ((DisplayAreaAppearedInfo) listRegisterOrganizer.get(i)).getLeash());
        }
        hideDisplayCutoutOrganizer.updateBoundsAndOffsets(true);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        hideDisplayCutoutOrganizer.applyAllBoundsAndOffsets(windowContainerTransaction, transaction);
        hideDisplayCutoutOrganizer.applyTransaction(windowContainerTransaction, transaction);
    }
}
