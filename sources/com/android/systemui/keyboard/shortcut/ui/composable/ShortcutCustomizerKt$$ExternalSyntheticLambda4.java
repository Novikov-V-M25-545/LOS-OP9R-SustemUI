package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        String str = this.f$0;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
                SemanticsPropertiesKt.m646setLiveRegionhR3wRGc(semanticsConfiguration, 0);
                break;
            default:
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
                break;
        }
        return Unit.INSTANCE;
    }
}
