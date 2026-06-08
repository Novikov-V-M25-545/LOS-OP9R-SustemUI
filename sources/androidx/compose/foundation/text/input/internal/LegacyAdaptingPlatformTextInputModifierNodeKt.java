package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LegacyAdaptingPlatformTextInputModifierNodeKt {
    public static final Modifier legacyTextInputAdapter(Modifier modifier, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager) {
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = new LegacyAdaptingPlatformTextInputModifier();
        legacyAdaptingPlatformTextInputModifier.serviceAdapter = androidLegacyPlatformTextInputServiceAdapter;
        legacyAdaptingPlatformTextInputModifier.legacyTextFieldState = legacyTextFieldState;
        legacyAdaptingPlatformTextInputModifier.textFieldSelectionManager = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        return modifier.then(legacyAdaptingPlatformTextInputModifier);
    }
}
