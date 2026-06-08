package com.android.systemui.flashlight.ui.composable;

import androidx.compose.animation.graphics.res.AnimatedVectorPainterResources_androidKt;
import androidx.compose.animation.graphics.res.AnimatedVectorResources_androidKt;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class VerticalFlashlightSliderKt {
    /* JADX INFO: renamed from: AnimatedVectorFlashlightDrawable-3IgeMak, reason: not valid java name */
    public static final void m2289AnimatedVectorFlashlightDrawable3IgeMak(boolean z, long j, Modifier modifier, Composer composer, int i) {
        long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(754580721);
        int i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i | (composerStartRestartGroup.changed(j) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.flashlight.ui.composable.AnimatedVectorFlashlightDrawable (VerticalFlashlightSlider.kt:306)");
            }
            AnimatedImageVector animatedImageVectorAnimatedVectorResource = AnimatedVectorResources_androidKt.animatedVectorResource(R.drawable.qs_flashlight_icon_on, composerStartRestartGroup, 6);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new VerticalFlashlightSliderKt$$ExternalSyntheticLambda11();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            j2 = j;
            IconKt.m269Iconww6aTOc(AnimatedVectorPainterResources_androidKt.rememberAnimatedVectorPainter(animatedImageVectorAnimatedVectorResource, z, composerStartRestartGroup, (i2 << 3) & 112), (String) null, SemanticsModifierKt.semantics(modifier, false, (Function1) objRememberedValue), j2, composerStartRestartGroup, ((i2 << 6) & 7168) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            VerticalFlashlightSliderKt$$ExternalSyntheticLambda12 verticalFlashlightSliderKt$$ExternalSyntheticLambda12 = new VerticalFlashlightSliderKt$$ExternalSyntheticLambda12();
            verticalFlashlightSliderKt$$ExternalSyntheticLambda12.f$0 = z;
            verticalFlashlightSliderKt$$ExternalSyntheticLambda12.f$1 = j2;
            verticalFlashlightSliderKt$$ExternalSyntheticLambda12.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(verticalFlashlightSliderKt$$ExternalSyntheticLambda12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX INFO: renamed from: Thumb-_ngmBi8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2290Thumb_ngmBi8(androidx.compose.foundation.interaction.MutableInteractionSource r6, androidx.compose.material3.SliderColors r7, long r8, androidx.compose.ui.Modifier r10, boolean r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.composable.VerticalFlashlightSliderKt.m2290Thumb_ngmBi8(androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.material3.SliderColors, long, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TrapezoidTrack(androidx.compose.material3.SliderState r19, float r20, androidx.compose.ui.graphics.LinearGradient r21, float r22, androidx.compose.ui.Modifier r23, androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.composable.VerticalFlashlightSliderKt.TrapezoidTrack(androidx.compose.material3.SliderState, float, androidx.compose.ui.graphics.LinearGradient, float, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void VerticalFlashlightSlider(kotlin.ranges.IntRange r32, kotlin.jvm.functions.Function1 r33, kotlin.jvm.functions.Function1 r34, boolean r35, int r36, com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel.Factory r37, androidx.compose.material3.SliderColors r38, androidx.compose.ui.Modifier r39, androidx.compose.runtime.Composer r40, int r41) {
        /*
            Method dump skipped, instruction units count: 946
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.composable.VerticalFlashlightSliderKt.VerticalFlashlightSlider(kotlin.ranges.IntRange, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, int, com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$Factory, androidx.compose.material3.SliderColors, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
