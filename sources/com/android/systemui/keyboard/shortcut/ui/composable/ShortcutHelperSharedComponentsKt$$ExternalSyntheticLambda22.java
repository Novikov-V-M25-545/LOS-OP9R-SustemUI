package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda22 implements Function3 {
    public /* synthetic */ ShortcutKey f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShortcutKey shortcutKey = this.f$0;
        BoxScope boxScope = (BoxScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(boxScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCommand.<anonymous>.<anonymous>.<anonymous> (ShortcutHelperSharedComponents.kt:201)");
            }
            if (shortcutKey instanceof ShortcutKey.Text) {
                composer.startReplaceGroup(-193339324);
                ShortcutHelperSharedComponentsKt.ShortcutTextKey(boxScope, (ShortcutKey.Text) shortcutKey, composer, iIntValue & 14);
                composer.endReplaceGroup();
            } else {
                if (shortcutKey instanceof ShortcutKey.Icon) {
                    composer.startReplaceGroup(-193245084);
                    ShortcutHelperSharedComponentsKt.ShortcutIconKey(boxScope, (ShortcutKey.Icon) shortcutKey, composer, iIntValue & 14);
                } else {
                    composer.startReplaceGroup(-201690848);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
