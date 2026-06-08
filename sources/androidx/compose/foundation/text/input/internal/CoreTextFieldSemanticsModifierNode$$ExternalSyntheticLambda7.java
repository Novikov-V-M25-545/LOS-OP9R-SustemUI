package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7 implements Function3 {
    public /* synthetic */ CoreTextFieldSemanticsModifierNode f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        if (!zBooleanValue) {
            iIntValue = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(iIntValue);
        }
        if (!zBooleanValue) {
            iIntValue2 = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(iIntValue2);
        }
        boolean z = false;
        if (coreTextFieldSemanticsModifierNode.enabled) {
            long j = coreTextFieldSemanticsModifierNode.value.selection;
            int i = TextRange.$r8$clinit;
            if (iIntValue != ((int) (j >> 32)) || iIntValue2 != ((int) (j & 4294967295L))) {
                if (Math.min(iIntValue, iIntValue2) < 0 || Math.max(iIntValue, iIntValue2) > coreTextFieldSemanticsModifierNode.value.annotatedString.text.length()) {
                    TextFieldSelectionManager textFieldSelectionManager = coreTextFieldSemanticsModifierNode.manager;
                    textFieldSelectionManager.updateFloatingToolbar(false);
                    textFieldSelectionManager.setHandleState(HandleState.None);
                } else {
                    if (zBooleanValue || iIntValue == iIntValue2) {
                        TextFieldSelectionManager textFieldSelectionManager2 = coreTextFieldSemanticsModifierNode.manager;
                        textFieldSelectionManager2.updateFloatingToolbar(false);
                        textFieldSelectionManager2.setHandleState(HandleState.None);
                    } else {
                        coreTextFieldSemanticsModifierNode.manager.enterSelectionMode$foundation(true);
                    }
                    coreTextFieldSemanticsModifierNode.state.onValueChange.invoke(new TextFieldValue(coreTextFieldSemanticsModifierNode.value.annotatedString, TextRangeKt.TextRange(iIntValue, iIntValue2), (TextRange) null));
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
