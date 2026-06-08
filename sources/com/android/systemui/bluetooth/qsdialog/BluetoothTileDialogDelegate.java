package com.android.systemui.bluetooth.qsdialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothTileDialogDelegate implements SystemUIDialog.Delegate {
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass61 bluetoothDetailsContentManagerFactory;
    public int cachedContentHeight;
    public BluetoothDetailsContentManager contentManager;
    public Runnable dismissListener;
    public BluetoothDetailsContentViewModel.UiProperties initialUiProperties;
    public ShadeDialogContextInteractorImpl shadeDialogContextInteractor;
    public ShadeModeInteractorImpl shadeModeInteractor;
    public SystemUIDialog.Factory systemuiDialogFactory;
    public UiEventLogger uiEventLogger;

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        this.shadeModeInteractor.isDualShade();
        return this.systemuiDialogFactory.create(this.shadeDialogContextInteractor.getContext(), this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        SystemUIDialog.registerDismissListener(systemUIDialog, this.dismissListener);
        this.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_TILE_DIALOG_SHOWN);
        Context context = systemUIDialog.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bluetooth_tile_dialog, (ViewGroup) null);
        viewInflate.setAccessibilityPaneTitle(context.getText(R.string.accessibility_desc_quick_settings));
        systemUIDialog.setContentView(viewInflate);
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass61 anonymousClass61 = this.bluetoothDetailsContentManagerFactory;
        BluetoothDetailsContentViewModel.UiProperties uiProperties = this.initialUiProperties;
        int i = this.cachedContentHeight;
        BluetoothTileDialogDelegate$$ExternalSyntheticLambda0 bluetoothTileDialogDelegate$$ExternalSyntheticLambda0 = new BluetoothTileDialogDelegate$$ExternalSyntheticLambda0();
        bluetoothTileDialogDelegate$$ExternalSyntheticLambda0.f$0 = systemUIDialog;
        VarHandle.storeStoreFence();
        this.contentManager = anonymousClass61.create(uiProperties, i, true, bluetoothTileDialogDelegate$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStart(Dialog dialog) {
        BluetoothDetailsContentManager bluetoothDetailsContentManager = this.contentManager;
        if (bluetoothDetailsContentManager == null) {
            bluetoothDetailsContentManager = null;
        }
        ((SystemClockImpl) bluetoothDetailsContentManager.systemClock).getClass();
        bluetoothDetailsContentManager.lastUiUpdateMs = SystemClock.elapsedRealtime();
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        BluetoothDetailsContentManager bluetoothDetailsContentManager = this.contentManager;
        if (bluetoothDetailsContentManager == null) {
            bluetoothDetailsContentManager = null;
        }
        StateFlowImpl stateFlowImpl = bluetoothDetailsContentManager.mutableContentHeight;
        View view = bluetoothDetailsContentManager.scrollViewContent;
        if (view == null) {
            view = null;
        }
        stateFlowImpl.updateState(null, Integer.valueOf(view.getMeasuredHeight()));
    }
}
