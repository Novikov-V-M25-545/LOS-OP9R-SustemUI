package com.android.systemui.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SysuiTestTagKt {
    public static final Modifier TestTagAsResourceIdModifier = SemanticsModifierKt.semantics(Modifier.Companion, false, new SysuiTestTagKt$$ExternalSyntheticLambda0());

    public static final Modifier sysuiResTag(Modifier modifier, String str) {
        return TestTagKt.testTag(modifier, "com.android.systemui:id/" + str);
    }
}
