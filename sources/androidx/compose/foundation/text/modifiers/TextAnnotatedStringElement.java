package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.AutoSizeStepBased;
import androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextAnnotatedStringElement extends ModifierNodeElement {
    public AutoSizeStepBased autoSize;
    public ColorProducer color;
    public FontFamilyResolverImpl fontFamilyResolver;
    public int maxLines;
    public int minLines;
    public Function1 onPlaceholderLayout;
    public Function1 onShowTranslation;
    public Function1 onTextLayout;
    public int overflow;
    public List placeholders;
    public boolean softWrap;
    public TextStyle style;
    public AnnotatedString text;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        AnnotatedString annotatedString = this.text;
        TextStyle textStyle = this.style;
        FontFamilyResolverImpl fontFamilyResolverImpl = this.fontFamilyResolver;
        Function1 function1 = this.onTextLayout;
        int i = this.overflow;
        boolean z = this.softWrap;
        int i2 = this.maxLines;
        int i3 = this.minLines;
        List list = this.placeholders;
        Function1 function12 = this.onPlaceholderLayout;
        ColorProducer colorProducer = this.color;
        AutoSizeStepBased autoSizeStepBased = this.autoSize;
        Function1 function13 = this.onShowTranslation;
        TextAnnotatedStringNode textAnnotatedStringNode = new TextAnnotatedStringNode();
        textAnnotatedStringNode.text = annotatedString;
        textAnnotatedStringNode.style = textStyle;
        textAnnotatedStringNode.fontFamilyResolver = fontFamilyResolverImpl;
        textAnnotatedStringNode.onTextLayout = function1;
        textAnnotatedStringNode.overflow = i;
        textAnnotatedStringNode.softWrap = z;
        textAnnotatedStringNode.maxLines = i2;
        textAnnotatedStringNode.minLines = i3;
        textAnnotatedStringNode.placeholders = list;
        textAnnotatedStringNode.onPlaceholderLayout = function12;
        textAnnotatedStringNode.overrideColor = colorProducer;
        textAnnotatedStringNode.autoSize = autoSizeStepBased;
        textAnnotatedStringNode.onShowTranslation = function13;
        return textAnnotatedStringNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return Intrinsics.areEqual(this.color, textAnnotatedStringElement.color) && Intrinsics.areEqual(this.text, textAnnotatedStringElement.text) && Intrinsics.areEqual(this.style, textAnnotatedStringElement.style) && Intrinsics.areEqual(this.placeholders, textAnnotatedStringElement.placeholders) && Intrinsics.areEqual(this.fontFamilyResolver, textAnnotatedStringElement.fontFamilyResolver) && this.onTextLayout == textAnnotatedStringElement.onTextLayout && this.onShowTranslation == textAnnotatedStringElement.onShowTranslation && this.overflow == textAnnotatedStringElement.overflow && this.softWrap == textAnnotatedStringElement.softWrap && this.maxLines == textAnnotatedStringElement.maxLines && this.minLines == textAnnotatedStringElement.minLines && this.onPlaceholderLayout == textAnnotatedStringElement.onPlaceholderLayout;
    }

    public final int hashCode() {
        int iHashCode = (this.fontFamilyResolver.hashCode() + TextFieldTextLayoutModifier$$ExternalSyntheticOutline0.m(this.style, this.text.hashCode() * 31, 31)) * 31;
        Function1 function1 = this.onTextLayout;
        int iM = (((TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.overflow, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.softWrap) + this.maxLines) * 31) + this.minLines) * 31;
        List list = this.placeholders;
        int iHashCode2 = (iM + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function12 = this.onPlaceholderLayout;
        int iHashCode3 = (iHashCode2 + (function12 != null ? function12.hashCode() : 0)) * 961;
        ColorProducer colorProducer = this.color;
        int iHashCode4 = (iHashCode3 + (colorProducer != null ? colorProducer.hashCode() : 0)) * 31;
        Function1 function13 = this.onShowTranslation;
        return iHashCode4 + (function13 != null ? function13.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void update(androidx.compose.ui.Modifier.Node r14) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement.update(androidx.compose.ui.Modifier$Node):void");
    }
}
