package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.MutableState;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MutableState mutableState = this.f$0;
        ShortcutCategoryType shortcutCategoryType = (ShortcutCategoryType) obj;
        switch (i) {
            case 0:
                mutableState.setValue(shortcutCategoryType);
                break;
            default:
                mutableState.setValue(shortcutCategoryType);
                break;
        }
        return Unit.INSTANCE;
    }
}
