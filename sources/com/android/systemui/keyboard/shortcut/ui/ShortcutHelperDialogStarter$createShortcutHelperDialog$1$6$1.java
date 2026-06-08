package com.android.systemui.keyboard.shortcut.ui;

import android.content.DialogInterface;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperDialogStarter$createShortcutHelperDialog$1$6$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ ShortcutHelperDialogStarter this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ShortcutHelperViewModel shortcutHelperViewModel = this.this$0.shortcutHelperViewModel;
        shortcutHelperViewModel.stateInteractor.onViewClosed();
        StateFlowImpl stateFlowImpl = shortcutHelperViewModel.searchQuery;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, "");
        shortcutHelperViewModel.customizationModeInteractor.toggleCustomizationMode(false);
    }
}
