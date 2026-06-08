package com.android.systemui.keyboard.shortcut.ui.composable;

import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperDualPaneKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ ShortcutsUiState.Active f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.invoke(Boolean.valueOf(!this.f$1.isCustomizationModeEnabled));
        return Unit.INSTANCE;
    }
}
