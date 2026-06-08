package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18 implements Function3 {
    public /* synthetic */ Shortcut f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Shortcut shortcut = this.f$0;
        Function0 function0 = this.f$1;
        boolean z = this.f$2;
        Function0 function02 = this.f$3;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyCombinations.<anonymous>.<anonymous> (ShortcutHelperSharedComponents.kt:535)");
        }
        if (shortcut.containsCustomShortcutCommands) {
            composer.startReplaceGroup(-2093595930);
            ShortcutHelperSharedComponentsKt.DeleteShortcutButton(function0, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (shortcut.containsDefaultShortcutCommands || z) {
                composer.startReplaceGroup(-2093394740);
                ShortcutHelperSharedComponentsKt.AddShortcutButton(function02, composer, 0);
            } else {
                composer.startReplaceGroup(-2113886763);
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
