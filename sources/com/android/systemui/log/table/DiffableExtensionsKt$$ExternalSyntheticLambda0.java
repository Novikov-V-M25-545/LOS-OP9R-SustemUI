package com.android.systemui.log.table;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DiffableExtensionsKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TableLogBuffer tableLogBuffer = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        boolean z = this.f$3;
        ((TableLogBufferImpl) tableLogBuffer).logChange(str, str2, z, true);
        return Boolean.valueOf(z);
    }
}
