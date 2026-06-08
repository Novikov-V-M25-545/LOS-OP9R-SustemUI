package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthRippleController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthRippleController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AuthRippleController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AuthRippleController authRippleController = this.f$0;
        AuthRippleController.AuthRippleCommand authRippleCommand = new AuthRippleController.AuthRippleCommand();
        authRippleCommand.this$0 = authRippleController;
        VarHandle.storeStoreFence();
        return authRippleCommand;
    }
}
