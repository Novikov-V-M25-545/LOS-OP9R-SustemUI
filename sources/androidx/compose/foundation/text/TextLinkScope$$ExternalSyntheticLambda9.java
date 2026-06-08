package androidx.compose.foundation.text;

import androidx.compose.ui.platform.AndroidUriHandler;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ AnnotatedString.Range f$1;
    public /* synthetic */ UriHandler f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1;
        AnnotatedString.Range range = this.f$1;
        UriHandler uriHandler = this.f$2;
        LinkAnnotation linkAnnotation = (LinkAnnotation) range.item;
        if (linkAnnotation instanceof LinkAnnotation.Url) {
            BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$12 = ((LinkAnnotation.Url) linkAnnotation).linkInteractionListener;
            if (biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$12 != null) {
                biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$12.onClick(linkAnnotation);
            } else {
                try {
                    ((AndroidUriHandler) uriHandler).openUri(((LinkAnnotation.Url) linkAnnotation).url);
                } catch (IllegalArgumentException unused) {
                }
            }
        } else if ((linkAnnotation instanceof LinkAnnotation.Clickable) && (biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 = ((LinkAnnotation.Clickable) linkAnnotation).linkInteractionListener) != null) {
            biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1.onClick(linkAnnotation);
        }
        return Unit.INSTANCE;
    }
}
