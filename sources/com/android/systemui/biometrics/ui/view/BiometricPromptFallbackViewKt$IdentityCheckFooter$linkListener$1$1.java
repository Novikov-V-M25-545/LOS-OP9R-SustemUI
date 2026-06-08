package com.android.systemui.biometrics.ui.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.ui.text.LinkAnnotation;
import com.android.systemui.biometrics.ui.binder.Spaghetti;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricPromptFallbackViewKt$IdentityCheckFooter$linkListener$1$1 {
    public /* synthetic */ Spaghetti.Callback $callback;
    public /* synthetic */ Context $context;

    public final void onClick(LinkAnnotation linkAnnotation) {
        if (linkAnnotation instanceof LinkAnnotation.Url) {
            this.$callback.onUserCanceled();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(((LinkAnnotation.Url) linkAnnotation).url));
            intent.addFlags(268435456);
            this.$context.startActivity(intent);
        }
    }
}
