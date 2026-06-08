package com.android.systemui.kairos.internal;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ Init f$0;
    public /* synthetic */ Init f$1;
    public /* synthetic */ Init f$2;
    public /* synthetic */ Init f$3;
    public /* synthetic */ Init f$4;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NetworkScope networkScope = (NetworkScope) obj;
        return Arrays.asList(this.f$0.connect(networkScope), this.f$1.connect(networkScope), this.f$2.connect(networkScope), this.f$3.connect(networkScope), this.f$4.connect(networkScope));
    }
}
