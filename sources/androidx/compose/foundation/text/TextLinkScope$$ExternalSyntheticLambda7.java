package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TextLinkScope$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLinkStyles styles;
        SpanStyle spanStyle;
        switch (this.$r8$classId) {
            case 0:
                AnnotatedString.Range range = (AnnotatedString.Range) obj;
                Object obj2 = range.item;
                if (!(obj2 instanceof LinkAnnotation) || (styles = ((LinkAnnotation) obj2).getStyles()) == null || (styles.style == null && styles.focusedStyle == null && styles.hoveredStyle == null && styles.pressedStyle == null)) {
                    return CollectionsKt__CollectionsKt.arrayListOf(range);
                }
                TextLinkStyles styles2 = ((LinkAnnotation) range.item).getStyles();
                if (styles2 == null || (spanStyle = styles2.style) == null) {
                    spanStyle = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65535);
                }
                return CollectionsKt__CollectionsKt.arrayListOf(range, new AnnotatedString.Range(range.start, range.end, spanStyle));
            default:
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.LinkTestMarker;
                Unit unit = Unit.INSTANCE;
                ((SemanticsConfiguration) obj).set(semanticsPropertyKey, unit);
                return unit;
        }
    }
}
