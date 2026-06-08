package com.android.systemui.authentication;

import com.android.keyguard.KeyguardSecurityModel;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationModule$getSecurityMode$1 implements Function {
    public /* synthetic */ KeyguardSecurityModel $model;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.$model.getSecurityMode(((Integer) obj).intValue());
    }
}
