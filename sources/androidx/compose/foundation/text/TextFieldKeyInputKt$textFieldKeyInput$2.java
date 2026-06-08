package androidx.compose.foundation.text;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldKeyInputKt$textFieldKeyInput$2 implements Function3 {
    public /* synthetic */ boolean $editable;
    public /* synthetic */ int $imeAction;
    public /* synthetic */ TextFieldSelectionManager $manager;
    public /* synthetic */ OffsetMapping $offsetMapping;
    public /* synthetic */ Function1 $onValueChange;
    public /* synthetic */ boolean $singleLine;
    public /* synthetic */ LegacyTextFieldState $state;
    public /* synthetic */ UndoManager $undoManager;
    public /* synthetic */ TextFieldValue $value;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Composer composer = (Composer) obj2;
        if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer, 851809892)) {
            ComposerKt.traceEventStart("androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:255)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new TextPreparedSelectionState();
            composer.updateRememberedValue(objRememberedValue);
        }
        TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) objRememberedValue;
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new DeadKeyCombiner();
            composer.updateRememberedValue(objRememberedValue2);
        }
        LegacyTextFieldState legacyTextFieldState = this.$state;
        TextFieldSelectionManager textFieldSelectionManager = this.$manager;
        TextFieldValue textFieldValue = this.$value;
        boolean z = this.$editable;
        boolean z2 = this.$singleLine;
        OffsetMapping offsetMapping = this.$offsetMapping;
        UndoManager undoManager = this.$undoManager;
        Function1 function1 = this.$onValueChange;
        int i = this.$imeAction;
        TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput();
        textFieldKeyInput.state = legacyTextFieldState;
        textFieldKeyInput.selectionManager = textFieldSelectionManager;
        textFieldKeyInput.value = textFieldValue;
        textFieldKeyInput.editable = z;
        textFieldKeyInput.singleLine = z2;
        textFieldKeyInput.preparedSelectionState = textPreparedSelectionState;
        textFieldKeyInput.offsetMapping = offsetMapping;
        textFieldKeyInput.undoManager = undoManager;
        textFieldKeyInput.keyCombiner = (DeadKeyCombiner) objRememberedValue2;
        textFieldKeyInput.keyMapping = KeyMapping_androidKt.platformDefaultKeyMapping;
        textFieldKeyInput.onValueChange = function1;
        textFieldKeyInput.imeAction = i;
        VarHandle.storeStoreFence();
        Modifier.Companion companion2 = Modifier.Companion;
        boolean zChangedInstance = composer.changedInstance(textFieldKeyInput);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
            TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
            composer.updateRememberedValue(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
            objRememberedValue3 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
        }
        Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(companion2, (Function1) ((FunctionReference) objRememberedValue3));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierOnKeyEvent;
    }
}
