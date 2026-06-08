package com.android.mechanics.spec.builder;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MotionSpecBuilderImpl$placeEffects_nnq2ods$lambda$4$$inlined$sortBy$1 implements Comparator {
    public /* synthetic */ MotionSpecBuilderImpl this$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long j = this.this$0.absoluteEffectPlacements.get(((Number) obj).intValue());
        EffectPlacement.m884constructorimpl(j);
        Float fValueOf = Float.valueOf(EffectPlacement.m888x4534d3bc(j));
        long j2 = this.this$0.absoluteEffectPlacements.get(((Number) obj2).intValue());
        EffectPlacement.m884constructorimpl(j2);
        return ComparisonsKt___ComparisonsJvmKt.compareValues(fValueOf, Float.valueOf(EffectPlacement.m888x4534d3bc(j2)));
    }
}
