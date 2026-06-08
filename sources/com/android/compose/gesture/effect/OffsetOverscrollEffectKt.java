package com.android.compose.gesture.effect;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.MotionScheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OffsetOverscrollEffectKt {
    public static final OffsetOverscrollEffect rememberOffsetOverscrollEffect(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-motionScheme> (MaterialTheme.kt:143)");
        }
        MotionScheme motionScheme = (MotionScheme) composer.consume(MaterialThemeKt._localMotionScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        SpringSpec springSpecSlowSpatialSpec = motionScheme.slowSpatialSpec();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.compose.gesture.effect.rememberOffsetOverscrollEffect (OffsetOverscrollEffect.kt:43)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        boolean zChanged = composer.changed(coroutineScope) | composer.changed(springSpecSlowSpatialSpec);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new OffsetOverscrollEffect(coroutineScope, springSpecSlowSpatialSpec);
            composer.updateRememberedValue(objRememberedValue2);
        }
        OffsetOverscrollEffect offsetOverscrollEffect = (OffsetOverscrollEffect) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return offsetOverscrollEffect;
    }
}
