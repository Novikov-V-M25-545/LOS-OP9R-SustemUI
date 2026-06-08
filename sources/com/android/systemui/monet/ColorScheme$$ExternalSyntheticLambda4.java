package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.AbstractMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda4 implements Function {
    public /* synthetic */ Map f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Map map = this.f$0;
        Map.Entry entry = (Map.Entry) obj;
        Integer num = (Integer) entry.getKey();
        Hct hct = (Hct) entry.getValue();
        double dDoubleValue = ((Double) map.get(entry.getKey())).doubleValue() * 70.0d;
        double d = hct.chroma;
        return new AbstractMap.SimpleEntry(num, Double.valueOf(((d - 48.0d) * (d < 48.0d ? 0.1d : 0.3d)) + dDoubleValue));
    }
}
