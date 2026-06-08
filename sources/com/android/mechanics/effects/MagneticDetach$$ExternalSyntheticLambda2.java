package com.android.mechanics.effects;

import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.DirectionalEffectBuilderScopeImpl;
import com.android.mechanics.spring.SpringParameters;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagneticDetach$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ MagneticDetach f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ BreakpointHaptics$None f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MagneticDetach magneticDetach = this.f$0;
        List list = this.f$1;
        BreakpointHaptics$None breakpointHaptics$None = this.f$2;
        DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl = (DirectionalEffectBuilderScopeImpl) obj;
        long j = magneticDetach.detachSpring;
        SpringParameters springParameters = new SpringParameters();
        springParameters.packedValue = j;
        VarHandle.storeStoreFence();
        DirectionalEffectBuilderScopeImpl.m882after7qD2yd0$default(directionalEffectBuilderScopeImpl, springParameters, list, null, breakpointHaptics$None, 10);
        DirectionalEffectBuilderScopeImpl.m883before7qD2yd0$default(directionalEffectBuilderScopeImpl, null, Collections.singletonList(SemanticValueKt.with(magneticDetach.semanticAttachedValue, null)), null, 27);
        return Unit.INSTANCE;
    }
}
