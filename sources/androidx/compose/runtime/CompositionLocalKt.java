package androidx.compose.runtime;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CompositionLocalKt {
    public static final void CompositionLocalProvider(ProvidedValue[] providedValueArr, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(415205898);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:367)");
        }
        composerStartRestartGroup.startProviders(providedValueArr);
        function2.invoke(composerStartRestartGroup, Integer.valueOf((i >> 3) & 14));
        composerStartRestartGroup.endProviders();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CompositionLocalKt$$ExternalSyntheticLambda0 compositionLocalKt$$ExternalSyntheticLambda0 = new CompositionLocalKt$$ExternalSyntheticLambda0(1);
            compositionLocalKt$$ExternalSyntheticLambda0.f$0 = providedValueArr;
            compositionLocalKt$$ExternalSyntheticLambda0.f$1 = function2;
            compositionLocalKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(compositionLocalKt$$ExternalSyntheticLambda0);
        }
    }

    public static DynamicProvidableCompositionLocal compositionLocalOf$default(Function0 function0) {
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = new DynamicProvidableCompositionLocal(function0);
        dynamicProvidableCompositionLocal.policy = StructuralEqualityPolicy.INSTANCE;
        VarHandle.storeStoreFence();
        return dynamicProvidableCompositionLocal;
    }

    public static final ComputedProvidableCompositionLocal compositionLocalWithComputedDefaultOf(Function1 function1) {
        ComputedProvidableCompositionLocal computedProvidableCompositionLocal = new ComputedProvidableCompositionLocal(new ComputedProvidableCompositionLocal$$ExternalSyntheticLambda0());
        computedProvidableCompositionLocal.defaultValueHolder = new ComputedValueHolder(function1);
        VarHandle.storeStoreFence();
        return computedProvidableCompositionLocal;
    }

    public static final void CompositionLocalProvider(ProvidedValue providedValue, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-149765515);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:387)");
        }
        composerStartRestartGroup.startProvider(providedValue);
        function2.invoke(composerStartRestartGroup, Integer.valueOf((i >> 3) & 14));
        composerStartRestartGroup.endProvider();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CompositionLocalKt$$ExternalSyntheticLambda0 compositionLocalKt$$ExternalSyntheticLambda0 = new CompositionLocalKt$$ExternalSyntheticLambda0(0);
            compositionLocalKt$$ExternalSyntheticLambda0.f$0 = providedValue;
            compositionLocalKt$$ExternalSyntheticLambda0.f$1 = function2;
            compositionLocalKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(compositionLocalKt$$ExternalSyntheticLambda0);
        }
    }
}
