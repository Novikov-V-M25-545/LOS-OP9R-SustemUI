package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutsUiState.Active f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ ShortcutCategoryUi f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ShortcutsUiState.Active active = this.f$0;
                Function1 function1 = this.f$1;
                ShortcutCategoryUi shortcutCategoryUi = this.f$2;
                Modifier modifier = this.f$3;
                Function1 function12 = this.f$4;
                int i = this.f$5;
                ((Integer) obj2).getClass();
                ShortcutHelperEndSidePanelKt.EndSidePanel(active, function1, shortcutCategoryUi, modifier, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ShortcutsUiState.Active active2 = this.f$0;
                Function1 function13 = this.f$1;
                ShortcutCategoryUi shortcutCategoryUi2 = this.f$2;
                Modifier modifier2 = this.f$3;
                Function1 function14 = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).getClass();
                ShortcutHelperEndSidePanelKt.EndSidePanel(active2, function13, shortcutCategoryUi2, modifier2, function14, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
