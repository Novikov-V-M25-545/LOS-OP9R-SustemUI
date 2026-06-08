package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MotionSchemeKt {
    public static final FiniteAnimationSpec value(MotionSchemeKeyTokens motionSchemeKeyTokens, Composer composer) {
        SpringSpec springSpecDefaultSpatialSpec;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.value (MotionScheme.kt:298)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-motionScheme> (MaterialTheme.kt:143)");
        }
        MotionScheme motionScheme = (MotionScheme) composer.consume(MaterialThemeKt._localMotionScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        int iOrdinal = motionSchemeKeyTokens.ordinal();
        if (iOrdinal == 0) {
            springSpecDefaultSpatialSpec = motionScheme.defaultSpatialSpec();
        } else if (iOrdinal == 1) {
            springSpecDefaultSpatialSpec = motionScheme.fastSpatialSpec();
        } else if (iOrdinal == 2) {
            springSpecDefaultSpatialSpec = motionScheme.slowSpatialSpec();
        } else if (iOrdinal == 3) {
            springSpecDefaultSpatialSpec = motionScheme.defaultEffectsSpec();
        } else if (iOrdinal == 4) {
            springSpecDefaultSpatialSpec = motionScheme.fastEffectsSpec();
        } else {
            if (iOrdinal != 5) {
                throw new NoWhenBranchMatchedException();
            }
            springSpecDefaultSpatialSpec = motionScheme.slowEffectsSpec();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return springSpecDefaultSpatialSpec;
    }
}
