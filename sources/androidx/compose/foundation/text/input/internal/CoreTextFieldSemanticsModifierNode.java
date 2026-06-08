package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.LegacyTextFieldState$$ExternalSyntheticLambda1;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.autofill.AndroidContentDataType;
import androidx.compose.ui.autofill.ContentDataType;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteAllCommand;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldSemanticsModifierNode extends DelegatingNode implements SemanticsModifierNode {
    public boolean enabled;
    public FocusRequester focusRequester;
    public ImeOptions imeOptions;
    public TextFieldSelectionManager manager;
    public OffsetMapping offsetMapping;
    public LegacyTextFieldState state;
    public TransformedText transformedText;
    public TextFieldValue value;

    public static void handleTextUpdateFromSemantics(LegacyTextFieldState legacyTextFieldState, String str, boolean z) {
        if (z) {
            TextInputSession textInputSession = legacyTextFieldState.inputSession;
            LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda1 = legacyTextFieldState.onValueChange;
            if (textInputSession == null) {
                int length = str.length();
                legacyTextFieldState$$ExternalSyntheticLambda1.invoke(new TextFieldValue(4, TextRangeKt.TextRange(length, length), str));
            } else {
                TextFieldValue textFieldValueApply = legacyTextFieldState.processor.apply(Arrays.asList(new DeleteAllCommand(), new CommitTextCommand(str, 1)));
                textInputSession.updateState(null, textFieldValueApply);
                legacyTextFieldState$$ExternalSyntheticLambda1.invoke(textFieldValueApply);
            }
        }
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        AnnotatedString annotatedString = this.value.annotatedString;
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.InputText;
        KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
        KProperty kProperty = kPropertyArr2[17];
        semanticsConfiguration.set(semanticsPropertyKey, annotatedString);
        AnnotatedString annotatedString2 = this.transformedText.text;
        SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
        KProperty kProperty2 = kPropertyArr2[18];
        semanticsConfiguration.set(semanticsPropertyKey2, annotatedString2);
        long j = this.value.selection;
        SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.TextSelectionRange;
        KProperty kProperty3 = kPropertyArr2[19];
        semanticsConfiguration.set(semanticsPropertyKey3, TextRange.m672boximpl(j));
        ContentDataType.Companion.getClass();
        AndroidContentDataType androidContentDataType = ContentDataType.Companion.Text;
        SemanticsPropertyKey semanticsPropertyKey4 = SemanticsProperties.ContentDataType;
        KProperty kProperty4 = kPropertyArr2[9];
        semanticsConfiguration.set(semanticsPropertyKey4, androidContentDataType);
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(0);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.OnAutofillText, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2));
        if (!this.enabled) {
            SemanticsPropertiesKt.disabled(semanticsConfiguration);
        }
        boolean z = this.enabled;
        SemanticsPropertyKey semanticsPropertyKey5 = SemanticsProperties.IsEditable;
        KProperty kProperty5 = kPropertyArr2[25];
        semanticsConfiguration.set(semanticsPropertyKey5, Boolean.valueOf(z));
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda22 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(1);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda22));
        if (z) {
            CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda23 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(2);
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda23.f$0 = this;
            VarHandle.storeStoreFence();
            semanticsConfiguration.set(SemanticsActions.SetText, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda23));
            CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda24 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(3);
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda24.f$0 = this;
            VarHandle.storeStoreFence();
            semanticsConfiguration.set(SemanticsActions.InsertTextAtCursor, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda24));
        }
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7();
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.SetSelection, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7));
        int i = this.imeOptions.imeAction;
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(6);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsProperties.ImeAction, ImeAction.m695boximpl(i));
        semanticsConfiguration.set(SemanticsActions.OnImeAction, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0));
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda02 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(7);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsConfiguration, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda02);
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda03 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(1);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onLongClick(semanticsConfiguration, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda03);
        if (!TextRange.m676getCollapsedimpl(this.value.selection)) {
            CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda04 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(2);
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda04.f$0 = this;
            VarHandle.storeStoreFence();
            semanticsConfiguration.set(SemanticsActions.CopyText, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda04));
            if (this.enabled) {
                CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda05 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(3);
                coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda05.f$0 = this;
                VarHandle.storeStoreFence();
                semanticsConfiguration.set(SemanticsActions.CutText, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda05));
            }
        }
        if (this.enabled) {
            CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda06 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(5);
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda06.f$0 = this;
            VarHandle.storeStoreFence();
            semanticsConfiguration.set(SemanticsActions.PasteText, new AccessibilityAction(null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda06));
        }
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean getShouldMergeDescendantSemantics() {
        return true;
    }
}
