package com.android.systemui.keyboard.shortcut.ui;

import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel;
import com.android.wm.shell.R;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperDialogStarter$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShortcutHelperDialogStarter$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((ShortcutHelperDialogStarter) obj2).shortcutHelperViewModel.searchQuery.setValue((String) obj);
                return unit;
            case 1:
                ((ShortcutHelperDialogStarter) obj2).shortcutHelperViewModel.customizationModeInteractor.toggleCustomizationMode(((Boolean) obj).booleanValue());
                return unit;
            default:
                ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo = (ShortcutCustomizationRequestInfo) obj;
                ShortcutCustomizationViewModel shortcutCustomizationViewModel = ((ShortcutCustomizationDialogStarter) obj2).viewModel;
                StateFlowImpl stateFlowImpl = shortcutCustomizationViewModel._shortcutCustomizationUiState;
                shortcutCustomizationViewModel.shortcutCustomizationInteractor.customShortcutRepository._shortcutBeingCustomized.setValue(shortcutCustomizationRequestInfo);
                if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) {
                    String str = ((ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) shortcutCustomizationRequestInfo).label;
                    Map map = ShortcutHelperKeys.keyIcons;
                    ShortcutCustomizationUiState.AddShortcutDialog addShortcutDialog = new ShortcutCustomizationUiState.AddShortcutDialog(str, "", new ShortcutKey.Icon.ResIdIcon(R.drawable.ic_ksh_key_meta), EmptyList.INSTANCE, "");
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, addShortcutDialog);
                } else if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete) {
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, ShortcutCustomizationUiState.DeleteShortcutDialog.INSTANCE);
                } else {
                    if (!Intrinsics.areEqual(shortcutCustomizationRequestInfo, ShortcutCustomizationRequestInfo.Reset.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, ShortcutCustomizationUiState.ResetShortcutDialog.INSTANCE);
                }
                return unit;
        }
    }
}
