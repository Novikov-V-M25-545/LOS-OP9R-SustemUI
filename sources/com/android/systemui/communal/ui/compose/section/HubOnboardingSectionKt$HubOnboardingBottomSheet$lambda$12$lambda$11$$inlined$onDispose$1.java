package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ MutableState $dialog$delegate$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        MutableState mutableState = this.$dialog$delegate$inlined;
        ComponentSystemUIDialog componentSystemUIDialog = (ComponentSystemUIDialog) mutableState.getValue();
        if (componentSystemUIDialog != null) {
            componentSystemUIDialog.cancel();
        }
        mutableState.setValue(null);
    }
}
