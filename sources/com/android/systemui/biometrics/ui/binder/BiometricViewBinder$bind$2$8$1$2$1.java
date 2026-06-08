package com.android.systemui.biometrics.ui.binder;

import android.util.Log;
import android.view.View;
import com.android.systemui.biometrics.ui.binder.Spaghetti;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricViewBinder$bind$2$8$1$2$1 implements View.OnClickListener {
    public /* synthetic */ boolean $dismissOnClick;
    public /* synthetic */ Spaghetti.Callback $legacyCallback;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.$dismissOnClick) {
            this.$legacyCallback.onUserCanceled();
        } else {
            Log.w("BiometricViewBinder", "Ignoring background click");
        }
    }
}
