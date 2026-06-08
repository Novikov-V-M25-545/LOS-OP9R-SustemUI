package androidx.compose.ui.text;

import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LinkAnnotation implements AnnotatedString.Annotation {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Clickable extends LinkAnnotation {
        public final BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 linkInteractionListener;
        public final TextLinkStyles styles;
        public final String tag;

        public Clickable(String str, TextLinkStyles textLinkStyles, BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1) {
            this.tag = str;
            this.styles = textLinkStyles;
            this.linkInteractionListener = biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Clickable)) {
                return false;
            }
            Clickable clickable = (Clickable) obj;
            return Intrinsics.areEqual(this.tag, clickable.tag) && Intrinsics.areEqual(this.styles, clickable.styles) && Intrinsics.areEqual(this.linkInteractionListener, clickable.linkInteractionListener);
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public final BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public final TextLinkStyles getStyles() {
            return this.styles;
        }

        public final int hashCode() {
            int iHashCode = this.tag.hashCode() * 31;
            TextLinkStyles textLinkStyles = this.styles;
            int iHashCode2 = (iHashCode + (textLinkStyles != null ? textLinkStyles.hashCode() : 0)) * 31;
            BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 = this.linkInteractionListener;
            return iHashCode2 + (biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 != null ? biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1.hashCode() : 0);
        }

        public final String toString() {
            return OpaqueKey$$ExternalSyntheticOutline0.m(new StringBuilder("LinkAnnotation.Clickable(tag="), this.tag, ')');
        }
    }

    public abstract BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 getLinkInteractionListener();

    public abstract TextLinkStyles getStyles();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Url extends LinkAnnotation {
        public final BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 linkInteractionListener;
        public final TextLinkStyles styles;
        public final String url;

        public Url(String str, TextLinkStyles textLinkStyles, BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1) {
            this.url = str;
            this.styles = textLinkStyles;
            this.linkInteractionListener = biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Url)) {
                return false;
            }
            Url url = (Url) obj;
            return Intrinsics.areEqual(this.url, url.url) && Intrinsics.areEqual(this.styles, url.styles) && Intrinsics.areEqual(this.linkInteractionListener, url.linkInteractionListener);
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public final BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // androidx.compose.ui.text.LinkAnnotation
        public final TextLinkStyles getStyles() {
            return this.styles;
        }

        public final int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            TextLinkStyles textLinkStyles = this.styles;
            int iHashCode2 = (iHashCode + (textLinkStyles != null ? textLinkStyles.hashCode() : 0)) * 31;
            BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 = this.linkInteractionListener;
            return iHashCode2 + (biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 != null ? biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1.hashCode() : 0);
        }

        public final String toString() {
            return OpaqueKey$$ExternalSyntheticOutline0.m(new StringBuilder("LinkAnnotation.Url(url="), this.url, ')');
        }

        public /* synthetic */ Url(String str, TextLinkStyles textLinkStyles, BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1, int i) {
            this(str, (i & 2) != 0 ? null : textLinkStyles, (i & 4) != 0 ? null : biometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1);
        }
    }
}
