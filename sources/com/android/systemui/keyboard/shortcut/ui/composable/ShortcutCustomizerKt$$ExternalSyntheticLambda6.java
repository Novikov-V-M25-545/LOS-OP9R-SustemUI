package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((FocusProperties) obj).setCanFocus(true);
                break;
            case 1:
                ((FocusProperties) obj).setCanFocus(true);
                break;
            case 2:
                break;
            default:
                SemanticsPropertiesKt.hideFromAccessibility((SemanticsConfiguration) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
