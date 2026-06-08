package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spring.SpringParameters;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DirectionalEffectBuilderScopeImpl extends DirectionalBuilderImpl implements DirectionalBuilderScope {
    public BreakpointHaptics$None afterBreakpointHaptics;
    public Mapping afterMapping;
    public List afterSemantics;
    public SpringParameters afterSpring;
    public Mapping beforeMapping;
    public List beforeSemantics;
    public SpringParameters beforeSpring;

    public DirectionalEffectBuilderScopeImpl(long j) {
        super(j, EmptyList.INSTANCE);
    }

    /* JADX INFO: renamed from: after-7qD2yd0$default, reason: not valid java name */
    public static void m882after7qD2yd0$default(DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl, SpringParameters springParameters, List list, Mapping.Fixed fixed, BreakpointHaptics$None breakpointHaptics$None, int i) {
        if ((i & 1) != 0) {
            springParameters = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            fixed = null;
        }
        if ((i & 16) != 0) {
            breakpointHaptics$None = null;
        }
        directionalEffectBuilderScopeImpl.getClass();
        directionalEffectBuilderScopeImpl.afterSpring = springParameters;
        directionalEffectBuilderScopeImpl.afterSemantics = list;
        directionalEffectBuilderScopeImpl.afterMapping = fixed;
        directionalEffectBuilderScopeImpl.afterBreakpointHaptics = breakpointHaptics$None;
    }

    /* JADX INFO: renamed from: before-7qD2yd0$default, reason: not valid java name */
    public static void m883before7qD2yd0$default(DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl, SpringParameters springParameters, List list, Mapping mapping, int i) {
        if ((i & 1) != 0) {
            springParameters = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            mapping = null;
        }
        directionalEffectBuilderScopeImpl.getClass();
        directionalEffectBuilderScopeImpl.beforeSpring = springParameters;
        directionalEffectBuilderScopeImpl.beforeSemantics = list;
        directionalEffectBuilderScopeImpl.beforeMapping = mapping;
    }
}
