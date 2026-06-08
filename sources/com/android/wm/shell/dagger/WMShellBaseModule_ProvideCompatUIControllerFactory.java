package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.ArraySet;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityManager;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DockStateReader;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.CompatUIConfiguration;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.CompatUIController$$ExternalSyntheticLambda5;
import com.android.wm.shell.compatui.CompatUIController$$ExternalSyntheticLambda6;
import com.android.wm.shell.compatui.CompatUIShellCommandHandler;
import com.android.wm.shell.compatui.CompatUIStatusManager;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideCompatUIControllerFactory implements Provider {
    public static Optional provideCompatUIController(Context context, ShellInit shellInit, ShellController shellController, DisplayController displayController, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, SyncTransactionQueue syncTransactionQueue, ShellExecutor shellExecutor, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Optional optional, CompatUIStatusManager compatUIStatusManager, DesktopState desktopState, Lazy lazy6, Lazy lazy7) {
        Optional optionalOf;
        if (context.getResources().getBoolean(R.bool.config_enableCompatUIController)) {
            DockStateReader dockStateReader = (DockStateReader) lazy2.get();
            CompatUIConfiguration compatUIConfiguration = (CompatUIConfiguration) lazy3.get();
            CompatUIShellCommandHandler compatUIShellCommandHandler = (CompatUIShellCommandHandler) lazy4.get();
            AccessibilityManager accessibilityManager = (AccessibilityManager) lazy5.get();
            CompatUIController compatUIController = new CompatUIController();
            compatUIController.mDisplaysWithIme = new ArraySet(1);
            compatUIController.mOnInsetsChangedListeners = new SparseArray(0);
            compatUIController.mActiveCompatLayouts = new SparseArray(0);
            compatUIController.mTaskIdToRestartDialogWindowManagerMap = new SparseArray(0);
            compatUIController.mTaskIdToCompatUIInfoMap = new SparseArray(0);
            compatUIController.mSetOfTaskIdsShowingRestartDialog = new HashSet();
            compatUIController.mDisplayContextCache = new SparseArray(0);
            compatUIController.mHasShownUserAspectRatioSettingsButton = false;
            compatUIController.mContext = context;
            compatUIController.mShellController = shellController;
            compatUIController.mDisplayController = displayController;
            compatUIController.mDisplayInsetsController = displayInsetsController;
            compatUIController.mImeController = displayImeController;
            compatUIController.mSyncQueue = syncTransactionQueue;
            compatUIController.mMainExecutor = shellExecutor;
            compatUIController.mTransitionsLazy = lazy;
            compatUIController.mCompatUIHintsState = new CompatUIController.CompatUIHintsState();
            compatUIController.mDockStateReader = dockStateReader;
            compatUIController.mCompatUIConfiguration = compatUIConfiguration;
            compatUIController.mCompatUIShellCommandHandler = compatUIShellCommandHandler;
            CompatUIController$$ExternalSyntheticLambda5 compatUIController$$ExternalSyntheticLambda5 = new CompatUIController$$ExternalSyntheticLambda5();
            compatUIController$$ExternalSyntheticLambda5.f$0 = accessibilityManager;
            VarHandle.storeStoreFence();
            compatUIController.mDisappearTimeSupplier = compatUIController$$ExternalSyntheticLambda5;
            compatUIController.mCompatUIStatusManager = compatUIStatusManager;
            compatUIController.mDesktopUserRepositories = optional;
            compatUIController.mDesktopState = desktopState;
            CompatUIController$$ExternalSyntheticLambda6 compatUIController$$ExternalSyntheticLambda6 = new CompatUIController$$ExternalSyntheticLambda6();
            compatUIController$$ExternalSyntheticLambda6.f$0 = compatUIController;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(compatUIController$$ExternalSyntheticLambda6, compatUIController);
            VarHandle.storeStoreFence();
            optionalOf = Optional.of(compatUIController);
        } else {
            optionalOf = Optional.empty();
        }
        optionalOf.getClass();
        return optionalOf;
    }
}
