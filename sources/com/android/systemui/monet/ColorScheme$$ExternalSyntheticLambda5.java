package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda5 implements Predicate {
    public /* synthetic */ Map f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Map map = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        double dAbs = Math.abs(((Hct) map.get(Integer.valueOf(i))).hue - ((Hct) map.get((Integer) obj)).hue);
        if (dAbs > 180.0d) {
            dAbs = 360.0d - dAbs;
        }
        return dAbs < ((double) i2);
    }
}
