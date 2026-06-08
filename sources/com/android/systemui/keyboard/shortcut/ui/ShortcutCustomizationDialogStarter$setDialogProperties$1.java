package com.android.systemui.keyboard.shortcut.ui;

import android.content.DialogInterface;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCustomizationDialogStarter$setDialogProperties$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ ShortcutCustomizationDialogStarter this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ShortcutCustomizationViewModel shortcutCustomizationViewModel = this.this$0.viewModel;
        StateFlowImpl stateFlowImpl = shortcutCustomizationViewModel._shortcutCustomizationUiState;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, ShortcutCustomizationUiState.Inactive.INSTANCE);
        ShortcutCustomizationInteractor shortcutCustomizationInteractor = shortcutCustomizationViewModel.shortcutCustomizationInteractor;
        shortcutCustomizationInteractor.customShortcutRepository._shortcutBeingCustomized.setValue(null);
        shortcutCustomizationInteractor.customShortcutRepository._selectedKeyCombination.setValue(null);
    }
}
