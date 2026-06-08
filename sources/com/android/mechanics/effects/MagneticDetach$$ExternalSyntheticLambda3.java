package com.android.mechanics.effects;

import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee$None;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.DirectionalEffectBuilderScopeImpl;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagneticDetach$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ MagneticDetach f$0;
    public /* synthetic */ MotionSpecBuilderImpl f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ BreakpointKey f$3;
    public /* synthetic */ List f$4;
    public /* synthetic */ BreakpointHaptics$None f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MagneticDetach magneticDetach = this.f$0;
        MotionSpecBuilderImpl motionSpecBuilderImpl = this.f$1;
        float f = this.f$2;
        BreakpointKey breakpointKey = this.f$3;
        List list = this.f$4;
        BreakpointHaptics$None breakpointHaptics$None = this.f$5;
        DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl = (DirectionalEffectBuilderScopeImpl) obj;
        DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl2 = directionalEffectBuilderScopeImpl;
        directionalEffectBuilderScopeImpl2.m879mappingC4nXjoE(f, magneticDetach.attachSpring, Guarantee$None.INSTANCE, breakpointKey, list, breakpointHaptics$None, motionSpecBuilderImpl.baseMapping);
        SemanticKey semanticKey = magneticDetach.semanticAttachedValue;
        DirectionalEffectBuilderScopeImpl.m883before7qD2yd0$default(directionalEffectBuilderScopeImpl, null, Collections.singletonList(SemanticValueKt.with(semanticKey, null)), null, 27);
        DirectionalEffectBuilderScopeImpl.m882after7qD2yd0$default(directionalEffectBuilderScopeImpl, null, Collections.singletonList(SemanticValueKt.with(semanticKey, null)), null, null, 27);
        return Unit.INSTANCE;
    }
}
