package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {
    public ParagraphLayoutCache _layoutCache;
    public Map baselineCache;
    public FontFamilyResolverImpl fontFamilyResolver;
    public int maxLines;
    public int minLines;
    public int overflow;
    public ColorProducer overrideColor;
    public TextStringSimpleNode$$ExternalSyntheticLambda0 semanticsTextLayoutResult;
    public boolean softWrap;
    public TextStyle style;
    public String text;
    public TextSubstitutionValue textSubstitution;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TextSubstitutionValue {
        public boolean isShowingSubstitution;
        public ParagraphLayoutCache layoutCache;
        public String original;
        public String substitution;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) obj;
            return Intrinsics.areEqual(this.original, textSubstitutionValue.original) && Intrinsics.areEqual(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && Intrinsics.areEqual(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        public final int hashCode() {
            int iM = TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.original.hashCode() * 31, this.substitution, 31), 31, this.isShowingSubstitution);
            ParagraphLayoutCache paragraphLayoutCache = this.layoutCache;
            return iM + (paragraphLayoutCache == null ? 0 : paragraphLayoutCache.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
            sb.append(this.layoutCache);
            sb.append(", isShowingSubstitution=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isShowingSubstitution, ')');
        }
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        TextStringSimpleNode$$ExternalSyntheticLambda0 textStringSimpleNode$$ExternalSyntheticLambda0 = this.semanticsTextLayoutResult;
        if (textStringSimpleNode$$ExternalSyntheticLambda0 == null) {
            textStringSimpleNode$$ExternalSyntheticLambda0 = new TextStringSimpleNode$$ExternalSyntheticLambda0(0);
            textStringSimpleNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.semanticsTextLayoutResult = textStringSimpleNode$$ExternalSyntheticLambda0;
        }
        AnnotatedString annotatedString = new AnnotatedString(this.text);
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        semanticsConfiguration.set(SemanticsProperties.Text, Collections.singletonList(annotatedString));
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            boolean z = textSubstitutionValue.isShowingSubstitution;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.IsShowingTextSubstitution;
            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
            KProperty kProperty = kPropertyArr2[16];
            semanticsConfiguration.set(semanticsPropertyKey, Boolean.valueOf(z));
            AnnotatedString annotatedString2 = new AnnotatedString(textSubstitutionValue.substitution);
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.TextSubstitution;
            KProperty kProperty2 = kPropertyArr2[15];
            semanticsConfiguration.set(semanticsPropertyKey2, annotatedString2);
        }
        TextStringSimpleNode$$ExternalSyntheticLambda0 textStringSimpleNode$$ExternalSyntheticLambda02 = new TextStringSimpleNode$$ExternalSyntheticLambda0(1);
        textStringSimpleNode$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.SetTextSubstitution, new AccessibilityAction(null, textStringSimpleNode$$ExternalSyntheticLambda02));
        TextStringSimpleNode$$ExternalSyntheticLambda0 textStringSimpleNode$$ExternalSyntheticLambda03 = new TextStringSimpleNode$$ExternalSyntheticLambda0(2);
        textStringSimpleNode$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.ShowTextSubstitution, new AccessibilityAction(null, textStringSimpleNode$$ExternalSyntheticLambda03));
        TextStringSimpleNode$$ExternalSyntheticLambda3 textStringSimpleNode$$ExternalSyntheticLambda3 = new TextStringSimpleNode$$ExternalSyntheticLambda3();
        textStringSimpleNode$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.ClearTextSubstitution, new AccessibilityAction(null, textStringSimpleNode$$ExternalSyntheticLambda3));
        semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, textStringSimpleNode$$ExternalSyntheticLambda0));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0016  */
    @Override // androidx.compose.ui.node.DrawModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleNode.draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope):void");
    }

    public final ParagraphLayoutCache getLayoutCache() {
        if (this._layoutCache == null) {
            this._layoutCache = new ParagraphLayoutCache(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        ParagraphLayoutCache paragraphLayoutCache = this._layoutCache;
        paragraphLayoutCache.getClass();
        return paragraphLayoutCache;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int maxIntrinsicHeight(androidx.compose.ui.node.LookaheadCapablePlaceable r2, androidx.compose.ui.layout.Measurable r3, int r4) {
        /*
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r3 = r1.textSubstitution
            if (r3 == 0) goto L10
            boolean r0 = r3.isShowingSubstitution
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r3 = r3.layoutCache
            if (r3 != 0) goto L14
        L10:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r3 = r1.getLayoutCache()
        L14:
            r3.setDensity$foundation(r2)
            androidx.compose.ui.unit.LayoutDirection r1 = r2.getLayoutDirection()
            int r1 = r3.intrinsicHeight(r4, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleNode.maxIntrinsicHeight(androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.Measurable, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int maxIntrinsicWidth(androidx.compose.ui.node.LookaheadCapablePlaceable r1, androidx.compose.ui.layout.Measurable r2, int r3) {
        /*
            r0 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r2 = r0.textSubstitution
            if (r2 == 0) goto L10
            boolean r3 = r2.isShowingSubstitution
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r2.layoutCache
            if (r2 != 0) goto L14
        L10:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r0.getLayoutCache()
        L14:
            r2.setDensity$foundation(r1)
            androidx.compose.ui.unit.LayoutDirection r0 = r1.getLayoutDirection()
            androidx.compose.ui.text.ParagraphIntrinsics r0 = r2.setLayoutDirection(r0)
            float r0 = r0.getMaxIntrinsicWidth()
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleNode.maxIntrinsicWidth(androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.Measurable, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0011, B:13:0x0019, B:15:0x0028, B:16:0x002b, B:18:0x0036, B:20:0x0042, B:21:0x0049, B:22:0x0070, B:12:0x0015), top: B:28:0x0005 }] */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.layout.MeasureResult mo7measure3p2s80s(androidx.compose.ui.layout.MeasureScope r5, androidx.compose.ui.layout.Measurable r6, long r7) {
        /*
            r4 = this;
            java.lang.String r0 = "TextStringSimpleNode::measure"
            android.os.Trace.beginSection(r0)
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r0 = r4.textSubstitution     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto L15
            boolean r1 = r0.isShowingSubstitution     // Catch: java.lang.Throwable -> L9c
            if (r1 == 0) goto Le
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L15
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r0.layoutCache     // Catch: java.lang.Throwable -> L9c
            if (r0 != 0) goto L19
        L15:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r4.getLayoutCache()     // Catch: java.lang.Throwable -> L9c
        L19:
            r0.setDensity$foundation(r5)     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.unit.LayoutDirection r1 = r5.getLayoutDirection()     // Catch: java.lang.Throwable -> L9c
            boolean r7 = r0.m226layoutWithConstraintsK40F9xA(r7, r1)     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.text.ParagraphIntrinsics r8 = r0.paragraphIntrinsics     // Catch: java.lang.Throwable -> L9c
            if (r8 == 0) goto L2b
            r8.getHasStaleResolvedFonts()     // Catch: java.lang.Throwable -> L9c
        L2b:
            androidx.compose.ui.text.AndroidParagraph r8 = r0.paragraph     // Catch: java.lang.Throwable -> L9c
            r8.getClass()     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.text.android.TextLayout r8 = r8.layout     // Catch: java.lang.Throwable -> L9c
            long r0 = r0.layoutSize     // Catch: java.lang.Throwable -> L9c
            if (r7 == 0) goto L70
            r7 = 2
            androidx.compose.ui.node.NodeCoordinator r2 = androidx.compose.ui.node.DelegatableNodeKt.m576requireCoordinator64DMado(r4, r7)     // Catch: java.lang.Throwable -> L9c
            r2.invalidateLayer()     // Catch: java.lang.Throwable -> L9c
            java.util.Map r2 = r4.baselineCache     // Catch: java.lang.Throwable -> L9c
            if (r2 != 0) goto L49
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L9c
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L9c
            r4.baselineCache = r2     // Catch: java.lang.Throwable -> L9c
        L49:
            androidx.compose.ui.layout.HorizontalAlignmentLine r7 = androidx.compose.ui.layout.AlignmentLineKt.FirstBaseline     // Catch: java.lang.Throwable -> L9c
            r3 = 0
            float r3 = r8.getLineBaseline(r3)     // Catch: java.lang.Throwable -> L9c
            int r3 = java.lang.Math.round(r3)     // Catch: java.lang.Throwable -> L9c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L9c
            r2.put(r7, r3)     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.layout.HorizontalAlignmentLine r7 = androidx.compose.ui.layout.AlignmentLineKt.LastBaseline     // Catch: java.lang.Throwable -> L9c
            int r3 = r8.lineCount     // Catch: java.lang.Throwable -> L9c
            int r3 = r3 + (-1)
            float r8 = r8.getLineBaseline(r3)     // Catch: java.lang.Throwable -> L9c
            int r8 = java.lang.Math.round(r8)     // Catch: java.lang.Throwable -> L9c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L9c
            r2.put(r7, r8)     // Catch: java.lang.Throwable -> L9c
        L70:
            r7 = 32
            long r7 = r0 >> r7
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L9c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r8 = (int) r0     // Catch: java.lang.Throwable -> L9c
            long r0 = androidx.compose.ui.unit.Constraints.Companion.m731fitPrioritizingWidthZbe2FdA(r7, r7, r8, r8)     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.layout.Placeable r6 = r6.mo549measureBRTryo0(r0)     // Catch: java.lang.Throwable -> L9c
            java.util.Map r4 = r4.baselineCache     // Catch: java.lang.Throwable -> L9c
            r4.getClass()     // Catch: java.lang.Throwable -> L9c
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$$ExternalSyntheticLambda0 r0 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L9c
            r1 = 3
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L9c
            r0.f$0 = r6     // Catch: java.lang.Throwable -> L9c
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.layout.MeasureResult r4 = r5.layout(r7, r8, r4, r0)     // Catch: java.lang.Throwable -> L9c
            android.os.Trace.endSection()
            return r4
        L9c:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleNode.mo7measure3p2s80s(androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int minIntrinsicHeight(androidx.compose.ui.node.LookaheadCapablePlaceable r2, androidx.compose.ui.layout.Measurable r3, int r4) {
        /*
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r3 = r1.textSubstitution
            if (r3 == 0) goto L10
            boolean r0 = r3.isShowingSubstitution
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r3 = r3.layoutCache
            if (r3 != 0) goto L14
        L10:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r3 = r1.getLayoutCache()
        L14:
            r3.setDensity$foundation(r2)
            androidx.compose.ui.unit.LayoutDirection r1 = r2.getLayoutDirection()
            int r1 = r3.intrinsicHeight(r4, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleNode.minIntrinsicHeight(androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.Measurable, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int minIntrinsicWidth(androidx.compose.ui.node.LookaheadCapablePlaceable r1, androidx.compose.ui.layout.Measurable r2, int r3) {
        /*
            r0 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r2 = r0.textSubstitution
            if (r2 == 0) goto L10
            boolean r3 = r2.isShowingSubstitution
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r2.layoutCache
            if (r2 != 0) goto L14
        L10:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r0.getLayoutCache()
        L14:
            r2.setDensity$foundation(r1)
            androidx.compose.ui.unit.LayoutDirection r0 = r1.getLayoutDirection()
            androidx.compose.ui.text.ParagraphIntrinsics r0 = r2.setLayoutDirection(r0)
            float r0 = r0.getMinIntrinsicWidth()
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleNode.minIntrinsicWidth(androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.Measurable, int):int");
    }
}
