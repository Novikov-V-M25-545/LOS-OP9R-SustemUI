package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: renamed from: androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt$lambda$-1571120048$1, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$ContextMenuUiKt$lambda$1571120048$1 implements Function8 {
    public static final ComposableSingletons$ContextMenuUiKt$lambda$1571120048$1 INSTANCE = new ComposableSingletons$ContextMenuUiKt$lambda$1571120048$1();

    @Override // kotlin.jvm.functions.Function8
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Composer composer, Object obj7) {
        int i;
        Modifier modifier = (Modifier) obj;
        String str = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ContextMenuColors contextMenuColors = (ContextMenuColors) obj4;
        Function3 function3 = (Function3) obj5;
        Function0 function0 = (Function0) obj6;
        int iIntValue = ((Number) obj7).intValue();
        if ((iIntValue & 6) == 0) {
            i = (composer.changed(modifier) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= composer.changed(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= composer.changed(zBooleanValue) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= composer.changed(contextMenuColors) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((iIntValue & 24576) == 0) {
            i |= composer.changedInstance(function3) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((iIntValue & 196608) == 0) {
            i |= composer.changedInstance(function0) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composer.shouldExecute((599187 & i) != 599186, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1571120048.<anonymous> (ContextMenuUi.kt:136)");
            }
            ContextMenuUiKt.ContextMenuItem(str, zBooleanValue, contextMenuColors, modifier, function3, function0, composer, ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i) | (i & 458752));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
