package com.android.systemui.biometrics.ui;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CredentialPasswordView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        int i = CredentialPasswordView.$r8$clinit;
        return (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
    }
}
