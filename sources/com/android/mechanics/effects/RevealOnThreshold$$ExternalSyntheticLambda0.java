package com.android.mechanics.effects;

import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.builder.DirectionalBuilderScope;
import com.android.mechanics.spec.builder.DirectionalEffectBuilderScopeImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RevealOnThreshold$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        float f3 = this.f$2;
        DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl = (DirectionalEffectBuilderScopeImpl) obj;
        Mapping.Companion.getClass();
        DirectionalEffectBuilderScopeImpl.m883before7qD2yd0$default(directionalEffectBuilderScopeImpl, null, null, Mapping.Companion.Zero, 23);
        DirectionalBuilderScope.m881targetAc4XoU$default(directionalEffectBuilderScopeImpl, f + f2, f2, f3, 0L, null, null, 248);
        DirectionalEffectBuilderScopeImpl.m882after7qD2yd0$default(directionalEffectBuilderScopeImpl, null, null, new Mapping.Fixed(f3), null, 23);
        return Unit.INSTANCE;
    }
}
