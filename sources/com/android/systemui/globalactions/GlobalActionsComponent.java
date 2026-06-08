package com.android.systemui.globalactions;

import android.os.RemoteException;
import android.os.ServiceManager;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ExtensionControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlobalActionsComponent implements CoreStartable, CommandQueue.Callbacks, GlobalActions.GlobalActionsManager {
    public IStatusBarService mBarService;
    public CommandQueue mCommandQueue;
    public ExtensionControllerImpl.ExtensionImpl mExtension;
    public ExtensionControllerImpl mExtensionController;
    public Provider mGlobalActionsProvider;
    public GlobalActions mPlugin;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleShowGlobalActionsMenu() {
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        statusBarKeyguardViewManager.mGlobalActionsVisible = true;
        statusBarKeyguardViewManager.updateStates();
        ((GlobalActions) this.mExtension.mItem).showGlobalActions(this);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleShowShutdownUi(boolean z, String str, boolean z2) {
        ((GlobalActions) this.mExtension.mItem).showShutdownUi(z, str, z2);
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void onGlobalActionsHidden() {
        try {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
            statusBarKeyguardViewManager.mGlobalActionsVisible = false;
            statusBarKeyguardViewManager.updateStates();
            this.mBarService.onGlobalActionsHidden();
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void onGlobalActionsShown() {
        try {
            this.mBarService.onGlobalActionsShown();
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void reboot(boolean z, String str) {
        try {
            this.mBarService.reboot(z, str);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void shutdown() {
        try {
            this.mBarService.shutdown();
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar"));
        ExtensionControllerImpl.ExtensionBuilder extensionBuilderNewExtension$1 = this.mExtensionController.newExtension$1();
        extensionBuilderNewExtension$1.withPlugin(GlobalActions.class);
        Provider provider = this.mGlobalActionsProvider;
        Objects.requireNonNull(provider);
        GlobalActionsComponent$$ExternalSyntheticLambda0 globalActionsComponent$$ExternalSyntheticLambda0 = new GlobalActionsComponent$$ExternalSyntheticLambda0();
        globalActionsComponent$$ExternalSyntheticLambda0.f$0 = provider;
        VarHandle.storeStoreFence();
        extensionBuilderNewExtension$1.withDefault(globalActionsComponent$$ExternalSyntheticLambda0);
        GlobalActionsComponent$$ExternalSyntheticLambda1 globalActionsComponent$$ExternalSyntheticLambda1 = new GlobalActionsComponent$$ExternalSyntheticLambda1();
        globalActionsComponent$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        extensionBuilderNewExtension$1.mExtension.mCallbacks.add(globalActionsComponent$$ExternalSyntheticLambda1);
        ExtensionControllerImpl.ExtensionImpl extensionImplBuild = extensionBuilderNewExtension$1.build();
        this.mExtension = extensionImplBuild;
        this.mPlugin = (GlobalActions) extensionImplBuild.mItem;
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
    }
}
