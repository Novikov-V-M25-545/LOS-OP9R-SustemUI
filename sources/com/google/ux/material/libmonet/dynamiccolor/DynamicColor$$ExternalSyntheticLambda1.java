package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DynamicColor$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ Function f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Function function = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        return Double.valueOf(function.apply(dynamicScheme) != null ? ((DynamicColor) function.apply(dynamicScheme)).getTone(dynamicScheme) : 50.0d);
    }
}
