package com.android.systemui.monet;

import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DynamicColors$$ExternalSyntheticLambda9 implements Function {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String str = this.f$0;
        Function function = this.f$1;
        Integer num = (Integer) obj;
        String str2 = str + "_" + num;
        DynamicColors$$ExternalSyntheticLambda10 dynamicColors$$ExternalSyntheticLambda10 = new DynamicColors$$ExternalSyntheticLambda10();
        dynamicColors$$ExternalSyntheticLambda10.f$0 = num;
        VarHandle.storeStoreFence();
        DynamicColor$$ExternalSyntheticLambda0 dynamicColor$$ExternalSyntheticLambda0 = new DynamicColor$$ExternalSyntheticLambda0(1);
        VarHandle.storeStoreFence();
        return new Pair(str2, new DynamicColor(str2, function, dynamicColors$$ExternalSyntheticLambda10, true, null, null, null, dynamicColor$$ExternalSyntheticLambda0, null, null));
    }
}
