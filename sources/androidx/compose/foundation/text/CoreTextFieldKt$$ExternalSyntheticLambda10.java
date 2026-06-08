package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ TextInputService f$1;
    public /* synthetic */ TextFieldValue f$2;
    public /* synthetic */ ImeOptions f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        TextInputService textInputService = this.f$1;
        TextFieldValue textFieldValue = this.f$2;
        ImeOptions imeOptions = this.f$3;
        if (legacyTextFieldState.getHasFocus()) {
            EditProcessor editProcessor = legacyTextFieldState.processor;
            LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda1 = legacyTextFieldState.onValueChange;
            LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda12 = legacyTextFieldState.onImeActionPerformed;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            TextFieldDelegate$Companion$$ExternalSyntheticLambda0 textFieldDelegate$Companion$$ExternalSyntheticLambda0 = new TextFieldDelegate$Companion$$ExternalSyntheticLambda0();
            textFieldDelegate$Companion$$ExternalSyntheticLambda0.f$0 = editProcessor;
            textFieldDelegate$Companion$$ExternalSyntheticLambda0.f$1 = legacyTextFieldState$$ExternalSyntheticLambda1;
            textFieldDelegate$Companion$$ExternalSyntheticLambda0.f$2 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            PlatformTextInputService platformTextInputService = textInputService.platformTextInputService;
            platformTextInputService.startInput(textFieldValue, imeOptions, textFieldDelegate$Companion$$ExternalSyntheticLambda0, legacyTextFieldState$$ExternalSyntheticLambda12);
            TextInputSession textInputSession = new TextInputSession(textInputService, platformTextInputService);
            textInputService._currentInputSession.set(textInputSession);
            ref$ObjectRef.element = textInputSession;
            legacyTextFieldState.inputSession = textInputSession;
        }
        return new CoreTextFieldKt$CoreTextField$lambda$36$lambda$35$$inlined$onDispose$1();
    }
}
