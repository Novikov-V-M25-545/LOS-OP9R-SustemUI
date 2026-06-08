package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.view.View;
import androidx.compose.ui.text.LinkAnnotation;
import com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposeClickableSpan extends ClickableSpan {
    public LinkAnnotation link;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 linkInteractionListener = this.link.getLinkInteractionListener();
        if (linkInteractionListener != null) {
            linkInteractionListener.onClick(this.link);
        }
    }
}
