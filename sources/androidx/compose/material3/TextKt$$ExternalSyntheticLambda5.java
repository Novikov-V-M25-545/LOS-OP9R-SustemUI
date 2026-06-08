package androidx.compose.material3;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.TextLinkStyles;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ TextLinkStyles f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLinkStyles textLinkStyles = this.f$0;
        AnnotatedString.Range range = (AnnotatedString.Range) obj;
        AnnotatedString.Annotation annotation = (AnnotatedString.Annotation) range.item;
        if (annotation instanceof LinkAnnotation.Url) {
            LinkAnnotation.Url url = (LinkAnnotation.Url) annotation;
            if (url.styles == null) {
                return AnnotatedString.Range.copy$default(range, new LinkAnnotation.Url(url.url, textLinkStyles, url.linkInteractionListener), 0, 0, 14);
            }
        }
        if (annotation instanceof LinkAnnotation.Clickable) {
            LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) annotation;
            if (clickable.styles == null) {
                return AnnotatedString.Range.copy$default(range, new LinkAnnotation.Clickable(clickable.tag, textLinkStyles, clickable.linkInteractionListener), 0, 0, 14);
            }
        }
        return range;
    }
}
