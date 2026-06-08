package androidx.compose.ui.window;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Api33Impl$$ExternalSyntheticLambda0 implements OnBackInvokedCallback {
    public /* synthetic */ Function0 f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        Function0 function0 = this.f$0;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
