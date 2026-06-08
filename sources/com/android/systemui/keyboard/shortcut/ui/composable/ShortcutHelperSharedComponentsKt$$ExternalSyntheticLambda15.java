package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15 implements Function3 {
    public /* synthetic */ Shortcut f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        Shortcut shortcut = this.f$0;
        boolean z = this.f$1;
        Function0 function0 = this.f$2;
        boolean z2 = this.f$3;
        Function0 function02 = this.f$4;
        FlowRowScopeInstance flowRowScopeInstance = (FlowRowScopeInstance) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(flowRowScopeInstance) ? 4 : 2;
        }
        int i = 0;
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyCombinations.<anonymous> (ShortcutHelperSharedComponents.kt:525)");
            }
            composer.startReplaceGroup(733754166);
            int i2 = 0;
            for (Object obj4 : shortcut.commands) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ShortcutCommand shortcutCommand = (ShortcutCommand) obj4;
                if (i2 > 0) {
                    composer.startReplaceGroup(281111675);
                    ShortcutHelperSharedComponentsKt.m2303ShortcutOrSeparatorziNgDLE(flowRowScopeInstance, Dp.m739constructorimpl(16), composer, (iIntValue & 14) | 48);
                } else {
                    composer.startReplaceGroup(261179295);
                }
                composer.endReplaceGroup();
                boolean z3 = shortcutCommand.isCustom;
                ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17(i);
                shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17.f$0 = shortcutCommand;
                VarHandle.storeStoreFence();
                ShortcutHelperSharedComponentsKt.ShortcutCommandContainer(z3, ComposableLambdaKt.rememberComposableLambda(-1168063315, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17, composer, 54), composer, 48);
                i2 = i3;
                i = 0;
            }
            composer.endReplaceGroup();
            if (z) {
                composer.startReplaceGroup(733762605);
                SpacerKt.Spacer(SizeKt.m144width3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(16)), composer, 6);
            } else {
                composer.startReplaceGroup(1251666429);
            }
            composer.endReplaceGroup();
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18.f$0 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18.f$1 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18.f$2 = z2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18.f$3 = function02;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(flowRowScopeInstance, z, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-611639251, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda18, composer, 54), composer, (iIntValue & 14) | 1572864, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
