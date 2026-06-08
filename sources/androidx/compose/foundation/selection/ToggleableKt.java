package androidx.compose.foundation.selection;

import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.RippleNodeFactory;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.Role;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ToggleableKt {
    /* JADX INFO: renamed from: toggleable-O2vRcR0, reason: not valid java name */
    public static final Modifier m178toggleableO2vRcR0(Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, RippleNodeFactory rippleNodeFactory, boolean z2, Role role, Function1 function1) {
        Modifier modifierComposed;
        if (rippleNodeFactory != null) {
            modifierComposed = new ToggleableElement(z, mutableInteractionSource, rippleNodeFactory, z2, role, function1);
        } else if (rippleNodeFactory == null) {
            modifierComposed = new ToggleableElement(z, mutableInteractionSource, null, z2, role, function1);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, rippleNodeFactory).then(new ToggleableElement(z, mutableInteractionSource, null, z2, role, function1));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            ToggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 = new ToggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1();
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$indication = rippleNodeFactory;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$value$inlined = z;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = z2;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$role$inlined = role;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onValueChange$inlined = function1;
            VarHandle.storeStoreFence();
            Function1 function12 = InspectableValueKt.NoInspectorInfo;
            modifierComposed = ComposedModifierKt.composed(companion, toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }
}
