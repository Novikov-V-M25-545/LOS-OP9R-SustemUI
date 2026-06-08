package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                ShortcutCustomizationUiState.AddShortcutDialog addShortcutDialog = (ShortcutCustomizationUiState.AddShortcutDialog) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                Function0 function0 = this.f$3;
                Function0 function02 = this.f$4;
                Function0 function03 = (Function0) this.f$5;
                int i = this.f$6;
                ((Integer) obj2).getClass();
                ShortcutCustomizerKt.AddShortcutDialog(modifier, addShortcutDialog, function1, function0, function02, function03, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                Modifier modifier2 = this.f$0;
                String str = (String) this.f$1;
                String str2 = (String) this.f$2;
                String str3 = (String) this.f$5;
                Function0 function04 = this.f$3;
                Function0 function05 = this.f$4;
                int i2 = this.f$6;
                ((Integer) obj2).intValue();
                ShortcutCustomizerKt.ConfirmationDialog(modifier2, str, str2, str3, function04, function05, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
