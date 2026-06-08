package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.TextFieldDelegate$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TextFieldValue f$0;
    public /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter f$1;
    public /* synthetic */ ImeOptions f$2;
    public /* synthetic */ TextFieldDelegate$Companion$$ExternalSyntheticLambda0 f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextFieldValue textFieldValue = this.f$0;
        AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = this.f$1;
        ImeOptions imeOptions = this.f$2;
        TextFieldDelegate$Companion$$ExternalSyntheticLambda0 textFieldDelegate$Companion$$ExternalSyntheticLambda0 = this.f$3;
        Function1 function1 = this.f$4;
        LegacyTextInputMethodRequest legacyTextInputMethodRequest = (LegacyTextInputMethodRequest) obj;
        LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode = androidLegacyPlatformTextInputServiceAdapter.textInputModifierNode;
        legacyTextInputMethodRequest.state = textFieldValue;
        legacyTextInputMethodRequest.imeOptions = imeOptions;
        legacyTextInputMethodRequest.onEditCommand = textFieldDelegate$Companion$$ExternalSyntheticLambda0;
        legacyTextInputMethodRequest.onImeActionPerformed = function1;
        legacyTextInputMethodRequest.legacyTextFieldState = legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode != null ? ((LegacyAdaptingPlatformTextInputModifierNode) legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode).legacyTextFieldState : null;
        legacyTextInputMethodRequest.textFieldSelectionManager = legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode != null ? ((LegacyAdaptingPlatformTextInputModifierNode) legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode).textFieldSelectionManager : null;
        legacyTextInputMethodRequest.viewConfiguration = legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode != null ? (ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf((LegacyAdaptingPlatformTextInputModifierNode) legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode, CompositionLocalsKt.LocalViewConfiguration) : null;
        return Unit.INSTANCE;
    }
}
