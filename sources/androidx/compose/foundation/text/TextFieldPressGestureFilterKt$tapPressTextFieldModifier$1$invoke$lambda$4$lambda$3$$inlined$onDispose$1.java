package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction$Cancel;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$invoke$lambda$4$lambda$3$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ MutableInteractionSource $interactionSource$inlined;
    public /* synthetic */ MutableState $pressedInteraction$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        MutableState mutableState = this.$pressedInteraction$inlined;
        PressInteraction$Press pressInteraction$Press = (PressInteraction$Press) mutableState.getValue();
        if (pressInteraction$Press != null) {
            PressInteraction$Cancel pressInteraction$Cancel = new PressInteraction$Cancel(pressInteraction$Press);
            MutableInteractionSource mutableInteractionSource = this.$interactionSource$inlined;
            if (mutableInteractionSource != null) {
                ((MutableInteractionSourceImpl) mutableInteractionSource).tryEmit(pressInteraction$Cancel);
            }
            mutableState.setValue(null);
        }
    }
}
