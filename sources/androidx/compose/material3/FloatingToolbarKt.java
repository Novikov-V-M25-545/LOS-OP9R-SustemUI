package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FloatingToolbarKt {
    public static final DynamicProvidableCompositionLocal LocalHorizontalFloatingToolbarOverride;

    static {
        final int i = 0;
        LocalHorizontalFloatingToolbarOverride = CompositionLocalKt.compositionLocalOf$default(new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal2 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal3 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal4 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
        final int i2 = 1;
        CompositionLocalKt.compositionLocalOf$default(new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal2 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal3 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal4 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
        final int i3 = 2;
        CompositionLocalKt.compositionLocalOf$default(new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal2 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal3 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal4 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
        final int i4 = 3;
        CompositionLocalKt.compositionLocalOf$default(new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal2 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal3 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal4 = FloatingToolbarKt.LocalHorizontalFloatingToolbarOverride;
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
    }

    /* JADX INFO: renamed from: HorizontalFloatingToolbar-LJWHXA8, reason: not valid java name */
    public static final void m262HorizontalFloatingToolbarLJWHXA8(Modifier modifier, FloatingToolbarColors floatingToolbarColors, PaddingValues paddingValues, Shape shape, Function3 function3, float f, float f2, Function3 function32, Composer composer, int i, int i2) {
        int i3;
        int i4;
        PaddingValues paddingValues2;
        float f3;
        Composer composerStartRestartGroup = composer.startRestartGroup(711446191);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(true) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(floatingToolbarColors) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i5 = i3 | 27648;
        if ((196608 & i) == 0) {
            i5 |= composerStartRestartGroup.changed(shape) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        int i6 = i5 | 12582912;
        if ((100663296 & i) == 0) {
            i6 |= composerStartRestartGroup.changed(f) ? 67108864 : 33554432;
        }
        int i7 = i6 | 805306368;
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(function32) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if (composerStartRestartGroup.shouldExecute(((306783379 & i7) == 306783378 && (i4 & 3) == 2) ? false : true, i7 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                paddingValues2 = FloatingToolbarDefaults.ContentPadding;
                f3 = FloatingToolbarDefaults.ContainerCollapsedElevation;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                paddingValues2 = paddingValues;
                f3 = f2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.HorizontalFloatingToolbar (FloatingToolbar.kt:181)");
            }
            HorizontalFloatingToolbarOverrideScope horizontalFloatingToolbarOverrideScope = new HorizontalFloatingToolbarOverrideScope();
            horizontalFloatingToolbarOverrideScope.modifier = modifier;
            horizontalFloatingToolbarOverrideScope.colors = floatingToolbarColors;
            horizontalFloatingToolbarOverrideScope.contentPadding = paddingValues2;
            horizontalFloatingToolbarOverrideScope.shape = shape;
            horizontalFloatingToolbarOverrideScope.leadingContent = function3;
            horizontalFloatingToolbarOverrideScope.expandedShadowElevation = f;
            horizontalFloatingToolbarOverrideScope.collapsedShadowElevation = f3;
            horizontalFloatingToolbarOverrideScope.content = function32;
            VarHandle.storeStoreFence();
            ((DefaultHorizontalFloatingToolbarOverride) composerStartRestartGroup.consume(LocalHorizontalFloatingToolbarOverride)).HorizontalFloatingToolbar(horizontalFloatingToolbarOverrideScope, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            paddingValues2 = paddingValues;
            f3 = f2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            FloatingToolbarKt$$ExternalSyntheticLambda4 floatingToolbarKt$$ExternalSyntheticLambda4 = new FloatingToolbarKt$$ExternalSyntheticLambda4();
            floatingToolbarKt$$ExternalSyntheticLambda4.f$1 = modifier;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$2 = floatingToolbarColors;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$3 = paddingValues2;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$5 = shape;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$6 = function3;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$8 = f;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$9 = f3;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$10 = function32;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$11 = i;
            floatingToolbarKt$$ExternalSyntheticLambda4.f$12 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(floatingToolbarKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0205  */
    /* JADX INFO: renamed from: HorizontalFloatingToolbarLayout-yndP2WQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m263HorizontalFloatingToolbarLayoutyndP2WQ(androidx.compose.ui.Modifier r24, boolean r25, kotlin.jvm.functions.Function1 r26, androidx.compose.material3.FloatingToolbarColors r27, androidx.compose.foundation.layout.PaddingValues r28, androidx.compose.ui.graphics.Shape r29, kotlin.jvm.functions.Function3 r30, float r31, float r32, kotlin.jvm.functions.Function3 r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m263HorizontalFloatingToolbarLayoutyndP2WQ(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.material3.FloatingToolbarColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function3, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }
}
