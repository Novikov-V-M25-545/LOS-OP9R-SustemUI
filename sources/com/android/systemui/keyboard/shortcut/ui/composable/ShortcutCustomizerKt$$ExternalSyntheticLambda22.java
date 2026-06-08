package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda22 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                ShortcutCustomizerKt.PlusIconContainer(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 1:
                ShortcutCustomizerKt.ShortcutKeySeparator(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 2:
                ShortcutCustomizerKt.PressKeyPrompt(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ShortcutCustomizerKt.ActionKeyText(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
