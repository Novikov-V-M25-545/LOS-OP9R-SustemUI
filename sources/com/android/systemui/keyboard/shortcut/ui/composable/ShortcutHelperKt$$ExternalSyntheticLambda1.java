package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ ShortcutsUiState f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function1 f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ShortcutHelperKt.ShortcutHelper(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
