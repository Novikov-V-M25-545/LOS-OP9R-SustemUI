package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends ModifierNodeElement {
    public ColorProducer color;
    public FontFamilyResolverImpl fontFamilyResolver;
    public int maxLines;
    public int minLines;
    public int overflow;
    public boolean softWrap;
    public TextStyle style;
    public String text;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        String str = this.text;
        TextStyle textStyle = this.style;
        FontFamilyResolverImpl fontFamilyResolverImpl = this.fontFamilyResolver;
        int i = this.overflow;
        boolean z = this.softWrap;
        int i2 = this.maxLines;
        int i3 = this.minLines;
        ColorProducer colorProducer = this.color;
        TextStringSimpleNode textStringSimpleNode = new TextStringSimpleNode();
        textStringSimpleNode.text = str;
        textStringSimpleNode.style = textStyle;
        textStringSimpleNode.fontFamilyResolver = fontFamilyResolverImpl;
        textStringSimpleNode.overflow = i;
        textStringSimpleNode.softWrap = z;
        textStringSimpleNode.maxLines = i2;
        textStringSimpleNode.minLines = i3;
        textStringSimpleNode.overrideColor = colorProducer;
        return textStringSimpleNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return Intrinsics.areEqual(this.color, textStringSimpleElement.color) && Intrinsics.areEqual(this.text, textStringSimpleElement.text) && Intrinsics.areEqual(this.style, textStringSimpleElement.style) && Intrinsics.areEqual(this.fontFamilyResolver, textStringSimpleElement.fontFamilyResolver) && this.overflow == textStringSimpleElement.overflow && this.softWrap == textStringSimpleElement.softWrap && this.maxLines == textStringSimpleElement.maxLines && this.minLines == textStringSimpleElement.minLines;
    }

    public final int hashCode() {
        int iM = (((TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.overflow, (this.fontFamilyResolver.hashCode() + TextFieldTextLayoutModifier$$ExternalSyntheticOutline0.m(this.style, this.text.hashCode() * 31, 31)) * 31, 31), 31, this.softWrap) + this.maxLines) * 31) + this.minLines) * 31;
        ColorProducer colorProducer = this.color;
        return iM + (colorProducer != null ? colorProducer.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void update(androidx.compose.ui.Modifier.Node r11) {
        /*
            r10 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode r11 = (androidx.compose.foundation.text.modifiers.TextStringSimpleNode) r11
            androidx.compose.ui.graphics.ColorProducer r0 = r10.color
            androidx.compose.ui.text.TextStyle r1 = r10.style
            androidx.compose.ui.graphics.ColorProducer r2 = r11.overrideColor
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            r11.overrideColor = r0
            r0 = 0
            r3 = 1
            if (r2 == 0) goto L26
            androidx.compose.ui.text.TextStyle r2 = r11.style
            if (r1 == r2) goto L21
            androidx.compose.ui.text.SpanStyle r4 = r1.spanStyle
            androidx.compose.ui.text.SpanStyle r2 = r2.spanStyle
            boolean r2 = r4.hasSameNonLayoutAttributes$ui_text(r2)
            if (r2 == 0) goto L26
            goto L24
        L21:
            r1.getClass()
        L24:
            r2 = r0
            goto L27
        L26:
            r2 = r3
        L27:
            java.lang.String r4 = r10.text
            java.lang.String r5 = r11.text
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r5 == 0) goto L32
            goto L38
        L32:
            r11.text = r4
            r0 = 0
            r11.textSubstitution = r0
            r0 = r3
        L38:
            int r4 = r10.minLines
            int r5 = r10.maxLines
            boolean r6 = r10.softWrap
            androidx.compose.ui.text.font.FontFamilyResolverImpl r7 = r10.fontFamilyResolver
            int r10 = r10.overflow
            androidx.compose.ui.text.TextStyle r8 = r11.style
            boolean r8 = r8.hasSameLayoutAffectingAttributes(r1)
            r8 = r8 ^ r3
            r11.style = r1
            int r1 = r11.minLines
            if (r1 == r4) goto L52
            r11.minLines = r4
            r8 = r3
        L52:
            int r1 = r11.maxLines
            if (r1 == r5) goto L59
            r11.maxLines = r5
            r8 = r3
        L59:
            boolean r1 = r11.softWrap
            if (r1 == r6) goto L60
            r11.softWrap = r6
            r8 = r3
        L60:
            androidx.compose.ui.text.font.FontFamilyResolverImpl r1 = r11.fontFamilyResolver
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r1 != 0) goto L6b
            r11.fontFamilyResolver = r7
            r8 = r3
        L6b:
            int r1 = r11.overflow
            if (r1 != r10) goto L71
            r3 = r8
            goto L73
        L71:
            r11.overflow = r10
        L73:
            if (r0 != 0) goto L77
            if (r3 == 0) goto La3
        L77:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r10 = r11.getLayoutCache()
            java.lang.String r1 = r11.text
            androidx.compose.ui.text.TextStyle r4 = r11.style
            androidx.compose.ui.text.font.FontFamilyResolverImpl r5 = r11.fontFamilyResolver
            int r6 = r11.overflow
            boolean r7 = r11.softWrap
            int r8 = r11.maxLines
            int r9 = r11.minLines
            r10.text = r1
            r10.style = r4
            r10.fontFamilyResolver = r5
            r10.overflow = r6
            r10.softWrap = r7
            r10.maxLines = r8
            r10.minLines = r9
            long r4 = r10.historyFlag
            r1 = 2
            long r4 = r4 << r1
            r6 = 2
            long r4 = r4 | r6
            r10.historyFlag = r4
            r10.markDirty()
        La3:
            boolean r10 = r11.isAttached
            if (r10 != 0) goto La8
            goto Lc2
        La8:
            if (r0 != 0) goto Lb0
            if (r2 == 0) goto Lb3
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$$ExternalSyntheticLambda0 r10 = r11.semanticsTextLayoutResult
            if (r10 == 0) goto Lb3
        Lb0:
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r11)
        Lb3:
            if (r0 != 0) goto Lb7
            if (r3 == 0) goto Lbd
        Lb7:
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r11)
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r11)
        Lbd:
            if (r2 == 0) goto Lc2
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r11)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleElement.update(androidx.compose.ui.Modifier$Node):void");
    }
}
