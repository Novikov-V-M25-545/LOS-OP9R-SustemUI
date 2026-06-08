package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatRange;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SliderKt {
    public static final VerticalAlignmentLine CornerSizeAlignmentLine;
    public static final long ThumbSize;
    public static final float ThumbTrackGapSize;
    public static final float ThumbWidth;
    public static final float TrackHeight = SliderTokens.InactiveTrackHeight;
    public static final float TrackInsideCornerSize;

    /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$Slider$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function3 {
        public /* synthetic */ SliderColors $colors;
        public /* synthetic */ boolean $enabled;
        public /* synthetic */ MutableInteractionSource $interactionSource;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Composer composer = (Composer) obj2;
            ((Number) obj3).intValue();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.Slider.<anonymous> (Slider.kt:202)");
            }
            SliderDefaults.INSTANCE.m295Thumb9LiSoMs(this.$interactionSource, null, this.$colors, this.$enabled, 0L, composer, 196608, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$Slider$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Function3 {
        public /* synthetic */ SliderColors $colors;
        public /* synthetic */ boolean $enabled;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            SliderState sliderState = (SliderState) obj;
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.Slider.<anonymous> (Slider.kt:209)");
            }
            SliderDefaults.INSTANCE.m297Track4EFweAY(sliderState, null, this.$enabled, this.$colors, null, null, 0.0f, 0.0f, composer, (iIntValue & 14) | 100663296, 242);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
    }

    static {
        float f = SliderTokens.HandleWidth;
        ThumbWidth = f;
        float f2 = SliderTokens.HandleHeight;
        ThumbSize = DpKt.m742DpSizeYgX7TsA(f, f2);
        DpKt.m742DpSizeYgX7TsA(f2, f);
        ThumbTrackGapSize = SliderTokens.ActiveHandleLeadingSpace;
        TrackInsideCornerSize = Dp.m739constructorimpl(2);
        CornerSizeAlignmentLine = new VerticalAlignmentLine(SliderKt$CornerSizeAlignmentLine$1.INSTANCE);
    }

    public static final void Slider(float f, Function1 function1, Modifier modifier, boolean z, ClosedFloatRange closedFloatRange, Function0 function0, SliderColors sliderColors, MutableInteractionSource mutableInteractionSource, Composer composer, int i) {
        boolean z2;
        MutableInteractionSource mutableInteractionSource2;
        boolean z3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-202044027);
        int i2 = i | (composerStartRestartGroup.changed(f) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function1) ? 32 : 16) | 3072 | (composerStartRestartGroup.changed(closedFloatRange) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | 196608 | (composerStartRestartGroup.changedInstance(function0) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) | (composerStartRestartGroup.changed(sliderColors) ? 8388608 : 4194304) | 100663296;
        if (composerStartRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                z3 = true;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z3 = z;
                mutableInteractionSource2 = mutableInteractionSource;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.Slider (Slider.kt:191)");
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$interactionSource = mutableInteractionSource2;
            anonymousClass2.$colors = sliderColors;
            anonymousClass2.$enabled = z3;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(308249025, true, anonymousClass2, composerStartRestartGroup, 54);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$enabled = z3;
            anonymousClass3.$colors = sliderColors;
            VarHandle.storeStoreFence();
            int i3 = i2 >> 6;
            z2 = z3;
            Slider(f, function1, modifier, z2, function0, sliderColors, mutableInteractionSource2, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-1843234110, true, anonymousClass3, composerStartRestartGroup, 54), closedFloatRange, composerStartRestartGroup, (i2 & 14) | 905969664 | (i2 & 112) | 3456 | (57344 & i3) | (i3 & 458752) | 14155776, (i2 >> 12) & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z2 = z;
            mutableInteractionSource2 = mutableInteractionSource;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SliderKt$$ExternalSyntheticLambda4 sliderKt$$ExternalSyntheticLambda4 = new SliderKt$$ExternalSyntheticLambda4();
            sliderKt$$ExternalSyntheticLambda4.f$0 = f;
            sliderKt$$ExternalSyntheticLambda4.f$1 = function1;
            sliderKt$$ExternalSyntheticLambda4.f$2 = modifier;
            sliderKt$$ExternalSyntheticLambda4.f$3 = z2;
            sliderKt$$ExternalSyntheticLambda4.f$4 = closedFloatRange;
            sliderKt$$ExternalSyntheticLambda4.f$6 = function0;
            sliderKt$$ExternalSyntheticLambda4.f$7 = sliderColors;
            sliderKt$$ExternalSyntheticLambda4.f$8 = mutableInteractionSource2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sliderKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x01e8  */
    /* JADX WARN: Type inference failed for: r21v0, types: [androidx.compose.ui.Alignment$Horizontal, androidx.compose.ui.Alignment$Vertical, java.lang.Object, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SliderImpl(androidx.compose.ui.Modifier r25, androidx.compose.material3.SliderState r26, boolean r27, androidx.compose.foundation.interaction.MutableInteractionSource r28, kotlin.jvm.functions.Function3 r29, kotlin.jvm.functions.Function3 r30, androidx.compose.runtime.Composer r31, int r32) {
        /*
            Method dump skipped, instruction units count: 907
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.SliderImpl(androidx.compose.ui.Modifier, androidx.compose.material3.SliderState, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final void VerticalSlider(SliderState sliderState, Modifier modifier, boolean z, boolean z2, SliderColors sliderColors, MutableInteractionSource mutableInteractionSource, Function3 function3, Function3 function32, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1841025790);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(sliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(sliderColors) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(mutableInteractionSource) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function32) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.VerticalSlider (Slider.kt:462)");
            }
            if (sliderState.steps < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            sliderState.orientation = Orientation.Vertical;
            sliderState.reverseVerticalDirection = z2;
            int i3 = ((i2 >> 3) & 14) | ((i2 << 3) & 112) | (i2 & 896);
            int i4 = i2 >> 6;
            SliderImpl(modifier, sliderState, z, mutableInteractionSource, function3, function32, composerStartRestartGroup, i3 | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SliderKt$$ExternalSyntheticLambda2 sliderKt$$ExternalSyntheticLambda2 = new SliderKt$$ExternalSyntheticLambda2();
            sliderKt$$ExternalSyntheticLambda2.f$0 = sliderState;
            sliderKt$$ExternalSyntheticLambda2.f$1 = modifier;
            sliderKt$$ExternalSyntheticLambda2.f$2 = z;
            sliderKt$$ExternalSyntheticLambda2.f$3 = z2;
            sliderKt$$ExternalSyntheticLambda2.f$4 = sliderColors;
            sliderKt$$ExternalSyntheticLambda2.f$5 = mutableInteractionSource;
            sliderKt$$ExternalSyntheticLambda2.f$6 = function3;
            sliderKt$$ExternalSyntheticLambda2.f$7 = function32;
            sliderKt$$ExternalSyntheticLambda2.f$8 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sliderKt$$ExternalSyntheticLambda2);
        }
    }

    public static final float access$snapValueToTick(float f, float[] fArr, float f2, float f3) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(MathHelpersKt.lerp(f2, f3, f4) - f);
                if (1 <= length) {
                    while (true) {
                        float f5 = fArr[i];
                        float fAbs2 = Math.abs(MathHelpersKt.lerp(f2, f3, f5) - f);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f4 = f5;
                            fAbs = fAbs2;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? MathHelpersKt.lerp(f2, f3, fValueOf.floatValue()) : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Slider(float r20, kotlin.jvm.functions.Function1 r21, androidx.compose.ui.Modifier r22, boolean r23, kotlin.jvm.functions.Function0 r24, androidx.compose.material3.SliderColors r25, androidx.compose.foundation.interaction.MutableInteractionSource r26, kotlin.jvm.functions.Function3 r27, kotlin.jvm.functions.Function3 r28, kotlin.ranges.ClosedFloatingPointRange r29, androidx.compose.runtime.Composer r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.Slider(float, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.ranges.ClosedFloatingPointRange, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Slider(androidx.compose.material3.SliderState r5, androidx.compose.ui.Modifier r6, boolean r7, androidx.compose.material3.SliderColors r8, androidx.compose.foundation.interaction.MutableInteractionSource r9, kotlin.jvm.functions.Function3 r10, kotlin.jvm.functions.Function3 r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.Slider(androidx.compose.material3.SliderState, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }
}
