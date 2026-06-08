package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda11 implements Predicate {
    public /* synthetic */ Map f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        return ((Hct) entry.getValue()).chroma >= 5.0d && ((Double) this.f$0.get(entry.getKey())).doubleValue() > 0.01d;
    }
}
