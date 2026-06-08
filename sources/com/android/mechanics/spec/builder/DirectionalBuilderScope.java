package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee$None;
import com.android.mechanics.spec.Mapping;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface DirectionalBuilderScope {
    /* JADX INFO: renamed from: identity-yRiQpYE$default, reason: not valid java name */
    static void m880identityyRiQpYE$default(DirectionalBuilderScope directionalBuilderScope, float f, long j, BreakpointKey breakpointKey, List list, int i) {
        if ((i & 8) != 0) {
            j = ((DirectionalBuilderImpl) directionalBuilderScope).defaultSpring;
        }
        long j2 = j;
        if ((i & 32) != 0) {
            breakpointKey = new BreakpointKey(null, 3);
        }
        BreakpointKey breakpointKey2 = breakpointKey;
        if ((i & 64) != 0) {
            list = EmptyList.INSTANCE;
        }
        directionalBuilderScope.getClass();
        Mapping.Identity identity = Mapping.Identity.INSTANCE;
        ((DirectionalBuilderImpl) directionalBuilderScope).m879mappingC4nXjoE(f, j2, Guarantee$None.INSTANCE, breakpointKey2, list, BreakpointHaptics$None.INSTANCE, identity);
    }

    /* JADX INFO: renamed from: target-A-c4XoU$default, reason: not valid java name */
    static void m881targetAc4XoU$default(DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl, float f, float f2, float f3, long j, BreakpointKey breakpointKey, List list, int i) {
        if ((i & 16) != 0) {
            j = directionalEffectBuilderScopeImpl.defaultSpring;
        }
        if ((i & 64) != 0) {
            breakpointKey = new BreakpointKey(null, 3);
        }
        if ((i & 128) != 0) {
            list = EmptyList.INSTANCE;
        }
        DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl2 = directionalEffectBuilderScopeImpl;
        directionalEffectBuilderScopeImpl2.toBreakpointImpl(f, breakpointKey, list);
        directionalEffectBuilderScopeImpl2.m878jumpToImpl6jUyM0U(f2, j);
        if (Math.abs(directionalEffectBuilderScopeImpl2.sourceValue) > Float.MAX_VALUE) {
            throw new IllegalStateException("Check failed.");
        }
        directionalEffectBuilderScopeImpl2.targetValue = f3;
    }
}
