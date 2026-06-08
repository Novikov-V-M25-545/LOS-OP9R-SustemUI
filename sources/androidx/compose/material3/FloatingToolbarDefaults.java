package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.FabBaselineTokens;
import androidx.compose.material3.tokens.FabMediumTokens;
import androidx.compose.material3.tokens.FloatingToolbarTokens;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FloatingToolbarDefaults {
    public static final PaddingValuesImpl ContentPadding;
    public static final float ContainerSize = FloatingToolbarTokens.ContainerHeight;
    public static final float ContainerCollapsedElevation = ElevationTokens.Level0;

    static {
        float f = FloatingToolbarTokens.ContainerLeadingSpace;
        float f2 = FloatingToolbarTokens.ContainerTrailingSpace;
        ContentPadding = new PaddingValuesImpl(f, f, f2, f2);
        Dp.m739constructorimpl(40);
        Dp.m738boximpl(FabBaselineTokens.ContainerWidth);
        Dp.m738boximpl(FabMediumTokens.ContainerWidth);
        Dp.m739constructorimpl(8);
    }

    public static FiniteAnimationSpec animationSpec(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.FloatingToolbarDefaults.animationSpec (FloatingToolbar.kt:779)");
        }
        FiniteAnimationSpec finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return finiteAnimationSpecValue;
    }

    public static Shape getContainerShape(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.FloatingToolbarDefaults.<get-ContainerShape> (FloatingToolbar.kt:753)");
        }
        Shape value = ShapesKt.getValue(FloatingToolbarTokens.ContainerShape, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }
}
