package com.android.systemui.biometrics.ui.view;

import android.R;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricPromptFallbackViewKt$$ExternalSyntheticLambda12 implements Function0 {
    public /* synthetic */ PromptFallbackViewModel f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Spaghetti.Callback f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PromptFallbackViewModel promptFallbackViewModel = this.f$0;
        Context context = this.f$1;
        Spaghetti.Callback callback = this.f$2;
        promptFallbackViewModel.getClass();
        String string = context.getString(R.string.imProtocolQq);
        if (string.length() == 0) {
            string = "android.settings.SETTINGS";
        }
        Intent intent = new Intent(string).setPackage(context.getString(R.string.imProtocolSkype));
        intent.addFlags(268435456);
        context.startActivity(intent);
        callback.onUserCanceled();
        return Unit.INSTANCE;
    }
}
