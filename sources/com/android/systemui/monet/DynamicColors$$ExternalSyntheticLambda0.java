package com.android.systemui.monet;

import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DynamicColors$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                return ((DynamicScheme) obj).secondaryPalette;
            case 2:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 3:
                return ((DynamicScheme) obj).neutralPalette;
            case 4:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 5:
                return (String) ((Pair) obj).first;
            default:
                Pair pair = (Pair) obj;
                String str = (String) pair.first;
                Function function = (Function) pair.second;
                Stream stream = TonalPalette.SHADE_KEYS.stream();
                DynamicColors$$ExternalSyntheticLambda9 dynamicColors$$ExternalSyntheticLambda9 = new DynamicColors$$ExternalSyntheticLambda9();
                dynamicColors$$ExternalSyntheticLambda9.f$0 = str;
                dynamicColors$$ExternalSyntheticLambda9.f$1 = function;
                VarHandle.storeStoreFence();
                return stream.map(dynamicColors$$ExternalSyntheticLambda9);
        }
    }
}
