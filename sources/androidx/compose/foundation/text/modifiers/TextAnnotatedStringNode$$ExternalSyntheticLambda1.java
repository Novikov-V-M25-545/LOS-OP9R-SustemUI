package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.AutoSizeStepBased;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextAnnotatedStringNode$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ TextAnnotatedStringNode$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        int i = this.$r8$classId;
        TextLayoutResult textLayoutResult = null;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                TextAnnotatedStringNode textAnnotatedStringNode = (TextAnnotatedStringNode) obj2;
                List list = (List) obj;
                TextLayoutResult textLayoutResult2 = textAnnotatedStringNode.getLayoutCache().layoutCache;
                if (textLayoutResult2 != null) {
                    TextLayoutInput textLayoutInput = textLayoutResult2.layoutInput;
                    AnnotatedString annotatedString = textLayoutInput.text;
                    TextStyle textStyle = textAnnotatedStringNode.style;
                    ColorProducer colorProducer = textAnnotatedStringNode.overrideColor;
                    TextLayoutResult textLayoutResult3 = new TextLayoutResult(new TextLayoutInput(annotatedString, TextStyle.m684mergedA7vx0o$default(textStyle, colorProducer != null ? colorProducer.mo260invoke0d7_KjU() : Color.Unspecified, 0L, null, 0L, 0, 0L, 16777214), textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, textLayoutInput.constraints), textLayoutResult2.multiParagraph, textLayoutResult2.size);
                    list.add(textLayoutResult3);
                    textLayoutResult = textLayoutResult3;
                }
                return Boolean.valueOf(textLayoutResult != null);
            case 1:
                TextAnnotatedStringNode textAnnotatedStringNode2 = (TextAnnotatedStringNode) obj2;
                AnnotatedString annotatedString2 = (AnnotatedString) obj;
                TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue = textAnnotatedStringNode2.textSubstitution;
                if (textSubstitutionValue == null) {
                    AnnotatedString annotatedString3 = textAnnotatedStringNode2.text;
                    TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue2 = new TextAnnotatedStringNode.TextSubstitutionValue();
                    textSubstitutionValue2.original = annotatedString3;
                    textSubstitutionValue2.substitution = annotatedString2;
                    textSubstitutionValue2.isShowingSubstitution = false;
                    textSubstitutionValue2.layoutCache = null;
                    VarHandle.storeStoreFence();
                    MultiParagraphLayoutCache multiParagraphLayoutCache = new MultiParagraphLayoutCache(annotatedString2, textAnnotatedStringNode2.style, textAnnotatedStringNode2.fontFamilyResolver, textAnnotatedStringNode2.overflow, textAnnotatedStringNode2.softWrap, textAnnotatedStringNode2.maxLines, textAnnotatedStringNode2.minLines, EmptyList.INSTANCE, textAnnotatedStringNode2.autoSize);
                    multiParagraphLayoutCache.setDensity$foundation(textAnnotatedStringNode2.getLayoutCache().density);
                    textSubstitutionValue2.layoutCache = multiParagraphLayoutCache;
                    textAnnotatedStringNode2.textSubstitution = textSubstitutionValue2;
                } else if (!Intrinsics.areEqual(annotatedString2, textSubstitutionValue.substitution)) {
                    textSubstitutionValue.substitution = annotatedString2;
                    MultiParagraphLayoutCache multiParagraphLayoutCache2 = textSubstitutionValue.layoutCache;
                    if (multiParagraphLayoutCache2 != null) {
                        TextStyle textStyle2 = textAnnotatedStringNode2.style;
                        FontFamilyResolverImpl fontFamilyResolverImpl = textAnnotatedStringNode2.fontFamilyResolver;
                        int i2 = textAnnotatedStringNode2.overflow;
                        boolean z2 = textAnnotatedStringNode2.softWrap;
                        int i3 = textAnnotatedStringNode2.maxLines;
                        int i4 = textAnnotatedStringNode2.minLines;
                        EmptyList emptyList = EmptyList.INSTANCE;
                        AutoSizeStepBased autoSizeStepBased = textAnnotatedStringNode2.autoSize;
                        multiParagraphLayoutCache2.text = annotatedString2;
                        multiParagraphLayoutCache2.setStyle(textStyle2);
                        multiParagraphLayoutCache2.fontFamilyResolver = fontFamilyResolverImpl;
                        multiParagraphLayoutCache2.overflow = i2;
                        multiParagraphLayoutCache2.softWrap = z2;
                        multiParagraphLayoutCache2.maxLines = i3;
                        multiParagraphLayoutCache2.minLines = i4;
                        multiParagraphLayoutCache2.placeholders = emptyList;
                        multiParagraphLayoutCache2.autoSize = autoSizeStepBased;
                        multiParagraphLayoutCache2.historyFlag = (multiParagraphLayoutCache2.historyFlag << 2) | 2;
                        multiParagraphLayoutCache2.paragraphIntrinsics = null;
                        multiParagraphLayoutCache2.layoutCache = null;
                        multiParagraphLayoutCache2.cachedIntrinsicHeight = -1;
                        multiParagraphLayoutCache2.cachedIntrinsicHeightInputWidth = -1;
                        multiParagraphLayoutCache2._textAutoSizeLayoutScope = null;
                    }
                }
                SemanticsModifierNodeKt.invalidateSemantics(textAnnotatedStringNode2);
                LayoutModifierNodeKt.invalidateMeasurement(textAnnotatedStringNode2);
                DrawModifierNodeKt.invalidateDraw(textAnnotatedStringNode2);
                return Boolean.TRUE;
            case 2:
                TextAnnotatedStringNode textAnnotatedStringNode3 = (TextAnnotatedStringNode) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue3 = textAnnotatedStringNode3.textSubstitution;
                if (textSubstitutionValue3 == null) {
                    z = false;
                } else {
                    Function1 function1 = textAnnotatedStringNode3.onShowTranslation;
                    if (function1 != null) {
                        function1.invoke(textSubstitutionValue3);
                    }
                    TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue4 = textAnnotatedStringNode3.textSubstitution;
                    if (textSubstitutionValue4 != null) {
                        textSubstitutionValue4.isShowingSubstitution = zBooleanValue;
                    }
                    SemanticsModifierNodeKt.invalidateSemantics(textAnnotatedStringNode3);
                    LayoutModifierNodeKt.invalidateMeasurement(textAnnotatedStringNode3);
                    DrawModifierNodeKt.invalidateDraw(textAnnotatedStringNode3);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                return Unit.INSTANCE;
        }
    }
}
