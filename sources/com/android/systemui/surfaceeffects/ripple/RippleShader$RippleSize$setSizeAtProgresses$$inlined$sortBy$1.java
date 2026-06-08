package com.android.systemui.surfaceeffects.ripple;

import com.android.systemui.surfaceeffects.ripple.RippleShader;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RippleShader$RippleSize$setSizeAtProgresses$$inlined$sortBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Float.valueOf(((RippleShader.SizeAtProgress) obj).t), Float.valueOf(((RippleShader.SizeAtProgress) obj2).t));
    }
}
