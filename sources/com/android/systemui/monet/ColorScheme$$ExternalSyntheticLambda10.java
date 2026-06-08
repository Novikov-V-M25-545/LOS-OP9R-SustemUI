package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda10 implements Function {
    public /* synthetic */ Map f$0;
    public /* synthetic */ List f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Map map = this.f$0;
        List list = this.f$1;
        int iRound = (int) Math.round(((Hct) map.get(((Map.Entry) obj).getKey())).hue);
        int i = iRound - 15;
        double dDoubleValue = 0.0d;
        while (i <= iRound + 15) {
            dDoubleValue += ((Double) list.get(i < 0 ? (i % 360) + 360 : i >= 360 ? i % 360 : i)).doubleValue();
            i++;
        }
        return Double.valueOf(dDoubleValue);
    }
}
