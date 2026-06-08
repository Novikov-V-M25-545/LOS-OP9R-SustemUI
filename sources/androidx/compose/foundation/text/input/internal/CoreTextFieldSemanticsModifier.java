package androidx.compose.foundation.text.input.internal;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TransformedText;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldSemanticsModifier extends ModifierNodeElement {
    public boolean enabled;
    public FocusRequester focusRequester;
    public ImeOptions imeOptions;
    public TextFieldSelectionManager manager;
    public OffsetMapping offsetMapping;
    public LegacyTextFieldState state;
    public TransformedText transformedText;
    public TextFieldValue value;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        TransformedText transformedText = this.transformedText;
        TextFieldValue textFieldValue = this.value;
        LegacyTextFieldState legacyTextFieldState = this.state;
        boolean z = this.enabled;
        OffsetMapping offsetMapping = this.offsetMapping;
        TextFieldSelectionManager textFieldSelectionManager = this.manager;
        ImeOptions imeOptions = this.imeOptions;
        FocusRequester focusRequester = this.focusRequester;
        CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = new CoreTextFieldSemanticsModifierNode();
        coreTextFieldSemanticsModifierNode.transformedText = transformedText;
        coreTextFieldSemanticsModifierNode.value = textFieldValue;
        coreTextFieldSemanticsModifierNode.state = legacyTextFieldState;
        coreTextFieldSemanticsModifierNode.enabled = z;
        coreTextFieldSemanticsModifierNode.offsetMapping = offsetMapping;
        coreTextFieldSemanticsModifierNode.manager = textFieldSelectionManager;
        coreTextFieldSemanticsModifierNode.imeOptions = imeOptions;
        coreTextFieldSemanticsModifierNode.focusRequester = focusRequester;
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(4);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = coreTextFieldSemanticsModifierNode;
        VarHandle.storeStoreFence();
        textFieldSelectionManager.requestAutofillAction = coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0;
        return coreTextFieldSemanticsModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoreTextFieldSemanticsModifier)) {
            return false;
        }
        CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier = (CoreTextFieldSemanticsModifier) obj;
        return this.transformedText.equals(coreTextFieldSemanticsModifier.transformedText) && this.value.equals(coreTextFieldSemanticsModifier.value) && this.state.equals(coreTextFieldSemanticsModifier.state) && this.enabled == coreTextFieldSemanticsModifier.enabled && this.offsetMapping.equals(coreTextFieldSemanticsModifier.offsetMapping) && this.manager.equals(coreTextFieldSemanticsModifier.manager) && Intrinsics.areEqual(this.imeOptions, coreTextFieldSemanticsModifier.imeOptions) && Intrinsics.areEqual(this.focusRequester, coreTextFieldSemanticsModifier.focusRequester);
    }

    public final int hashCode() {
        return this.focusRequester.hashCode() + ((this.imeOptions.hashCode() + ((this.manager.hashCode() + ((this.offsetMapping.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.state.hashCode() + ((this.value.hashCode() + (this.transformedText.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.enabled), 31, false)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.transformedText + ", value=" + this.value + ", state=" + this.state + ", readOnly=false, enabled=" + this.enabled + ", isPassword=false, offsetMapping=" + this.offsetMapping + ", manager=" + this.manager + ", imeOptions=" + this.imeOptions + ", focusRequester=" + this.focusRequester + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = (CoreTextFieldSemanticsModifierNode) node;
        TransformedText transformedText = this.transformedText;
        TextFieldValue textFieldValue = this.value;
        LegacyTextFieldState legacyTextFieldState = this.state;
        boolean z = this.enabled;
        OffsetMapping offsetMapping = this.offsetMapping;
        TextFieldSelectionManager textFieldSelectionManager = this.manager;
        ImeOptions imeOptions = this.imeOptions;
        FocusRequester focusRequester = this.focusRequester;
        boolean z2 = coreTextFieldSemanticsModifierNode.enabled;
        ImeOptions imeOptions2 = coreTextFieldSemanticsModifierNode.imeOptions;
        TextFieldSelectionManager textFieldSelectionManager2 = coreTextFieldSemanticsModifierNode.manager;
        coreTextFieldSemanticsModifierNode.transformedText = transformedText;
        coreTextFieldSemanticsModifierNode.value = textFieldValue;
        coreTextFieldSemanticsModifierNode.state = legacyTextFieldState;
        coreTextFieldSemanticsModifierNode.enabled = z;
        coreTextFieldSemanticsModifierNode.offsetMapping = offsetMapping;
        coreTextFieldSemanticsModifierNode.manager = textFieldSelectionManager;
        coreTextFieldSemanticsModifierNode.imeOptions = imeOptions;
        coreTextFieldSemanticsModifierNode.focusRequester = focusRequester;
        if (z != z2 || z != z2 || !Intrinsics.areEqual(imeOptions, imeOptions2) || !TextRange.m676getCollapsedimpl(textFieldValue.selection)) {
            SemanticsModifierNodeKt.invalidateSemantics(coreTextFieldSemanticsModifierNode);
        }
        if (textFieldSelectionManager.equals(textFieldSelectionManager2)) {
            return;
        }
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(0);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = coreTextFieldSemanticsModifierNode;
        VarHandle.storeStoreFence();
        textFieldSelectionManager.requestAutofillAction = coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0;
    }
}
