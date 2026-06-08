package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ ShortcutsUiState.Active f$0;
    public /* synthetic */ ShortcutCategoryType f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShortcutsUiState.Active active = this.f$0;
        ShortcutCategoryType shortcutCategoryType = this.f$1;
        Function1 function1 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        ShortcutHelperSinglePaneKt.CategoriesPanelSinglePane(active, shortcutCategoryType, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
