package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.Role;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ClickableKt {
    /* JADX INFO: renamed from: clickable-O2vRcR0, reason: not valid java name */
    public static final Modifier m39clickableO2vRcR0(Modifier modifier, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, String str, Role role, Function0 function0) {
        Modifier modifierComposed;
        if (indicationNodeFactory instanceof IndicationNodeFactory) {
            modifierComposed = new ClickableElement(mutableInteractionSource, indicationNodeFactory, false, z, str, role, function0);
        } else if (indicationNodeFactory == null) {
            modifierComposed = new ClickableElement(mutableInteractionSource, null, false, z, str, role, function0);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indicationNodeFactory).then(new ClickableElement(mutableInteractionSource, null, false, z, str, role, function0));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            ClickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 = new ClickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1();
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$indication = indicationNodeFactory;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = z;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onClickLabel$inlined = str;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$role$inlined = role;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onClick$inlined = function0;
            VarHandle.storeStoreFence();
            Function1 function1 = InspectableValueKt.NoInspectorInfo;
            modifierComposed = ComposedModifierKt.composed(companion, clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }

    /* JADX INFO: renamed from: clickable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m40clickableO2vRcR0$default(Modifier modifier, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, String str, Role role, Function0 function0, int i) {
        Role role2;
        Modifier modifier2;
        MutableInteractionSource mutableInteractionSource2;
        IndicationNodeFactory indicationNodeFactory2;
        Function0 function02;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        String str2 = (i & 8) != 0 ? null : str;
        if ((i & 16) != 0) {
            role2 = null;
            mutableInteractionSource2 = mutableInteractionSource;
            indicationNodeFactory2 = indicationNodeFactory;
            function02 = function0;
            modifier2 = modifier;
        } else {
            role2 = role;
            modifier2 = modifier;
            mutableInteractionSource2 = mutableInteractionSource;
            indicationNodeFactory2 = indicationNodeFactory;
            function02 = function0;
        }
        return m39clickableO2vRcR0(modifier2, mutableInteractionSource2, indicationNodeFactory2, z2, str2, role2, function02);
    }

    /* JADX INFO: renamed from: clickable-oSLSa3U$default, reason: not valid java name */
    public static Modifier m41clickableoSLSa3U$default(Modifier modifier, boolean z, String str, Role role, Function0 function0, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return modifier.then(new ClickableElement(null, null, true, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : role, function0));
    }

    /* JADX INFO: renamed from: combinedClickable-auXiCPI$default, reason: not valid java name */
    public static Modifier m42combinedClickableauXiCPI$default(Modifier modifier, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, Function0 function0, Function0 function02, int i) {
        Modifier modifierComposed;
        if ((i & 64) != 0) {
            function0 = null;
        }
        Function0 function03 = function0;
        if (indicationNodeFactory instanceof IndicationNodeFactory) {
            modifierComposed = new CombinedClickableElement(mutableInteractionSource, indicationNodeFactory, false, null, function02, null, function03, true);
        } else if (indicationNodeFactory == null) {
            modifierComposed = new CombinedClickableElement(mutableInteractionSource, null, false, null, function02, null, function03, true);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indicationNodeFactory).then(new CombinedClickableElement(mutableInteractionSource, null, false, null, function02, null, function03, true));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            ClickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1 clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1 = new ClickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1();
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$indication = indicationNodeFactory;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$onClick$inlined = function02;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$onLongClick$inlined = function03;
            VarHandle.storeStoreFence();
            Function1 function1 = InspectableValueKt.NoInspectorInfo;
            modifierComposed = ComposedModifierKt.composed(companion, clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }

    /* JADX INFO: renamed from: isEnter-ZmokQxo, reason: not valid java name */
    public static final boolean m44isEnterZmokQxo(KeyEvent keyEvent) {
        long jM524getKeyZmokQxo = KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent);
        int i = Key.$r8$clinit;
        return Key.m522equalsimpl0(jM524getKeyZmokQxo, Key.DirectionCenter) || Key.m522equalsimpl0(jM524getKeyZmokQxo, Key.Enter) || Key.m522equalsimpl0(jM524getKeyZmokQxo, Key.NumPadEnter) || Key.m522equalsimpl0(jM524getKeyZmokQxo, Key.Spacebar);
    }
}
