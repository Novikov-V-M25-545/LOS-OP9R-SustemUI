package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ResponsiveLazyHorizontalGridKt {
    /* JADX INFO: renamed from: ResponsiveLazyHorizontalGrid-hW5Ac_0, reason: not valid java name */
    public static final void m959ResponsiveLazyHorizontalGridhW5Ac_0(float f, Modifier modifier, LazyGridState lazyGridState, Function1 function1, PaddingValuesImpl paddingValuesImpl, boolean z, float f2, float f3, FlingBehavior flingBehavior, boolean z2, OverscrollEffect overscrollEffect, CommunalHubKt$$ExternalSyntheticLambda42 communalHubKt$$ExternalSyntheticLambda42, Composer composer, int i, int i2) {
        int i3;
        OverscrollEffect overscrollEffect2;
        OverscrollEffect overscrollEffectRememberOverscrollEffect;
        Composer composerStartRestartGroup = composer.startRestartGroup(1543229509);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(lazyGridState) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(paddingValuesImpl) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(f3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(flingBehavior) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
        }
        int i4 = (i2 & 6) == 0 ? i2 | 2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(communalHubKt$$ExternalSyntheticLambda42) ? 32 : 16;
        }
        int i5 = i3;
        if (composerStartRestartGroup.shouldExecute(((i5 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true, i5 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                overscrollEffectRememberOverscrollEffect = OverscrollKt.rememberOverscrollEffect(composerStartRestartGroup);
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                overscrollEffectRememberOverscrollEffect = overscrollEffect;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ResponsiveLazyHorizontalGrid (ResponsiveLazyHorizontalGrid.kt:77)");
            }
            if (f2 < 0.0f || f3 < 0.0f) {
                throw new IllegalStateException(MotionLayout$$ExternalSyntheticOutline0.m("Horizontal and vertical arrangements must be non-negative, but were ", Dp.m741toStringimpl(f2), " and ", Dp.m741toStringimpl(f3), ", respectively.").toString());
            }
            ResponsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0 responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0 = new ResponsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0();
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$0 = paddingValuesImpl;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$1 = f2;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$2 = f3;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$3 = f;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$4 = z;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$5 = lazyGridState;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$6 = flingBehavior;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$7 = z2;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$8 = overscrollEffectRememberOverscrollEffect;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$9 = communalHubKt$$ExternalSyntheticLambda42;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0.f$10 = function1;
            VarHandle.storeStoreFence();
            OverscrollEffect overscrollEffect3 = overscrollEffectRememberOverscrollEffect;
            BoxWithConstraintsKt.BoxWithConstraints(modifier, null, ComposableLambdaKt.rememberComposableLambda(948557339, true, responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 3) & 14) | 3072);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            overscrollEffect2 = overscrollEffect3;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            overscrollEffect2 = overscrollEffect;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ResponsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1 responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1 = new ResponsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1();
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$0 = f;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$1 = modifier;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$2 = lazyGridState;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$3 = function1;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$4 = paddingValuesImpl;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$5 = z;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$6 = f2;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$7 = f3;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$8 = flingBehavior;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$9 = z2;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$10 = overscrollEffect2;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$11 = communalHubKt$$ExternalSyntheticLambda42;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$12 = i;
            responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1.f$13 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(responsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1);
        }
    }
}
