package com.android.mechanics.effects;

import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.DirectionalBuilderScope;
import com.android.mechanics.spec.builder.DirectionalEffectBuilderScopeImpl;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagneticDetach$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MagneticDetach f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ BreakpointKey f$4;
    public /* synthetic */ List f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MagneticDetach magneticDetach = this.f$0;
        DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl = (DirectionalEffectBuilderScopeImpl) obj;
        DirectionalBuilderScope.m881targetAc4XoU$default(directionalEffectBuilderScopeImpl, this.f$1, this.f$2, this.f$3, magneticDetach.attachSpring, this.f$4, this.f$5, 40);
        DirectionalEffectBuilderScopeImpl.m882after7qD2yd0$default(directionalEffectBuilderScopeImpl, null, Collections.singletonList(SemanticValueKt.with(magneticDetach.semanticAttachedValue, null)), null, null, 27);
        return Unit.INSTANCE;
    }
}
