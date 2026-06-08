package androidx.compose.foundation.selection;

import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperIndication;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SelectableKt {
    /* JADX INFO: renamed from: selectable-O2vRcR0$default, reason: not valid java name */
    public static Modifier m177selectableO2vRcR0$default(Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ShortcutHelperIndication shortcutHelperIndication, Function0 function0, int i) {
        Modifier modifierComposed;
        if (shortcutHelperIndication != null) {
            modifierComposed = new SelectableElement(z, mutableInteractionSource, shortcutHelperIndication, true, function0);
        } else if (shortcutHelperIndication == null) {
            modifierComposed = new SelectableElement(z, mutableInteractionSource, null, true, function0);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, shortcutHelperIndication).then(new SelectableElement(z, mutableInteractionSource, null, true, function0));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            SelectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 = new SelectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1();
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$indication = shortcutHelperIndication;
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$selected$inlined = z;
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = true;
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onClick$inlined = function0;
            VarHandle.storeStoreFence();
            Function1 function1 = InspectableValueKt.NoInspectorInfo;
            modifierComposed = ComposedModifierKt.composed(companion, selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }
}
