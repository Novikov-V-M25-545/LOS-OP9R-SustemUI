package com.android.systemui.monet;

import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda8 implements Function {
    public /* synthetic */ double f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Double.valueOf(((Integer) ((Map.Entry) obj).getValue()).doubleValue() / this.f$0);
    }
}
