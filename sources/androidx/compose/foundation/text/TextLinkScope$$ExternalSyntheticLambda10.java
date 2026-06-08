package androidx.compose.foundation.text;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ AnnotatedString.Range f$1;
    public /* synthetic */ LinkStateInteractionSourceObserver f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLinkStyles styles;
        TextLinkStyles styles2;
        TextLinkStyles styles3;
        AnnotatedString.Range range = this.f$1;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.f$2.interactionState;
        TextAnnotatorScope textAnnotatorScope = (TextAnnotatorScope) obj;
        LinkAnnotation linkAnnotation = (LinkAnnotation) range.item;
        TextLinkStyles styles4 = linkAnnotation.getStyles();
        SpanStyle spanStyleMerge = null;
        SpanStyle spanStyle = styles4 != null ? styles4.style : null;
        SpanStyle spanStyleMerge2 = ((parcelableSnapshotMutableIntState.getIntValue() & 1) == 0 || (styles3 = linkAnnotation.getStyles()) == null) ? null : styles3.focusedStyle;
        if (spanStyle != null) {
            spanStyleMerge2 = spanStyle.merge(spanStyleMerge2);
        }
        SpanStyle spanStyleMerge3 = ((parcelableSnapshotMutableIntState.getIntValue() & 2) == 0 || (styles2 = linkAnnotation.getStyles()) == null) ? null : styles2.hoveredStyle;
        if (spanStyleMerge2 != null) {
            spanStyleMerge3 = spanStyleMerge2.merge(spanStyleMerge3);
        }
        if ((parcelableSnapshotMutableIntState.getIntValue() & 4) != 0 && (styles = linkAnnotation.getStyles()) != null) {
            spanStyleMerge = styles.pressedStyle;
        }
        if (spanStyleMerge3 != null) {
            spanStyleMerge = spanStyleMerge3.merge(spanStyleMerge);
        }
        textAnnotatorScope.getClass();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        AnnotatedString annotatedString = textAnnotatorScope.initialText;
        TextAnnotatorScope$$ExternalSyntheticLambda0 textAnnotatorScope$$ExternalSyntheticLambda0 = new TextAnnotatorScope$$ExternalSyntheticLambda0();
        textAnnotatorScope$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        textAnnotatorScope$$ExternalSyntheticLambda0.f$1 = range;
        textAnnotatorScope$$ExternalSyntheticLambda0.f$2 = spanStyleMerge;
        VarHandle.storeStoreFence();
        textAnnotatorScope.styledText = annotatedString.mapAnnotations(textAnnotatorScope$$ExternalSyntheticLambda0);
        return Unit.INSTANCE;
    }
}
