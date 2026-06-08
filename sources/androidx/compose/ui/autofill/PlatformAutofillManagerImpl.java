package androidx.compose.ui.autofill;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PlatformAutofillManagerImpl {
    public AutofillManager platformAndroidManager;

    public final void notifyViewVisibilityChanged(View view, int i, boolean z) {
        this.platformAndroidManager.notifyViewVisibilityChanged(view, i, z);
    }
}
