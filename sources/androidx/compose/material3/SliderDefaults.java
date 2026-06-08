package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderDefaults {
    public static final SliderDefaults INSTANCE = new SliderDefaults();
    public static final float TickSize;
    public static final float TrackStopIndicatorSize;
    public static final AndroidPath trackPath;

    static {
        float f = SliderTokens.StopIndicatorSize;
        TrackStopIndicatorSize = f;
        TickSize = f;
        trackPath = AndroidPath_androidKt.Path();
    }

    public static SliderColors colors(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.SliderDefaults.colors (Slider.kt:1131)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        SliderColors defaultSliderColors$material3 = getDefaultSliderColors$material3(colorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultSliderColors$material3;
    }

    /* JADX INFO: renamed from: colors-q0g_0yA, reason: not valid java name */
    public static SliderColors m292colorsq0g_0yA(long j, long j2, long j3, long j4, long j5, long j6, long j7, Composer composer, int i) {
        long j8 = (i & 1) != 0 ? Color.Unspecified : j;
        long j9 = (i & 2) != 0 ? Color.Unspecified : j2;
        long j10 = (i & 4) != 0 ? Color.Unspecified : j3;
        long j11 = (i & 8) != 0 ? Color.Unspecified : j4;
        long j12 = (i & 16) != 0 ? Color.Unspecified : j5;
        long j13 = Color.Unspecified;
        long j14 = (i & 128) != 0 ? j13 : j6;
        long j15 = (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? j13 : j7;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.SliderDefaults.colors (Slider.kt:1173)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        SliderColors sliderColorsM290copyK518z4 = getDefaultSliderColors$material3(colorScheme).m290copyK518z4(j8, j9, j10, j11, j12, j13, j13, j14, j15, j13);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return sliderColorsM290copyK518z4;
    }

    /* JADX INFO: renamed from: drawStopIndicator-x3O1jOs, reason: not valid java name */
    public static void m293drawStopIndicatorx3O1jOs(DrawScope drawScope, long j, float f, long j2) {
        DrawScope.m492drawCircleVaOC9Bg$default(drawScope, j2, drawScope.mo58toPx0680j_4(f) / 2.0f, j, 0.0f, null, 0, 120);
    }

    /* JADX INFO: renamed from: drawTrackPath-zXTsYAs, reason: not valid java name */
    public static void m294drawTrackPathzXTsYAs(DrawScope drawScope, Orientation orientation, long j, long j2, long j3, float f, float f2) {
        RoundRect roundRect;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        if (orientation == Orientation.Vertical) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            Rect rectM395Recttz77jQw = RectKt.m395Recttz77jQw(j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
            roundRect = new RoundRect(rectM395Recttz77jQw.left, rectM395Recttz77jQw.top, rectM395Recttz77jQw.right, rectM395Recttz77jQw.bottom, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2);
        } else {
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 >> 32));
            Rect rectM395Recttz77jQw2 = RectKt.m395Recttz77jQw(j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32));
            roundRect = new RoundRect(rectM395Recttz77jQw2.left, rectM395Recttz77jQw2.top, rectM395Recttz77jQw2.right, rectM395Recttz77jQw2.bottom, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits);
        }
        AndroidPath androidPath = trackPath;
        AndroidPath.addRoundRect$default(androidPath, roundRect);
        DrawScope.m496drawPathLG529CI$default(drawScope, androidPath, j3, null, 60);
        androidPath.internalPath.rewind();
    }

    public static SliderColors getDefaultSliderColors$material3(ColorScheme colorScheme) {
        SliderColors sliderColors = colorScheme.defaultSliderColorsCached;
        if (sliderColors != null) {
            return sliderColors;
        }
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, SliderTokens.HandleColor);
        ColorSchemeKeyTokens colorSchemeKeyTokens = SliderTokens.ActiveTrackColor;
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens);
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = SliderTokens.InactiveTrackColor;
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens2);
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens2);
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens);
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, SliderTokens.DisabledHandleColor);
        long jM443compositeOverOWjLjI = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken6), Color.m440getGreenimpl(jFromToken6), Color.m438getBlueimpl(jFromToken6), SliderTokens.DisabledHandleOpacity, Color.m439getColorSpaceimpl(jFromToken6)), colorScheme.surface);
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = SliderTokens.DisabledActiveTrackColor;
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens3);
        float f = SliderTokens.DisabledActiveTrackOpacity;
        long jColor = ColorKt.Color(Color.m441getRedimpl(jFromToken7), Color.m440getGreenimpl(jFromToken7), Color.m438getBlueimpl(jFromToken7), f, Color.m439getColorSpaceimpl(jFromToken7));
        ColorSchemeKeyTokens colorSchemeKeyTokens4 = SliderTokens.DisabledInactiveTrackColor;
        long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens4);
        float f2 = SliderTokens.DisabledInactiveTrackOpacity;
        long jColor2 = ColorKt.Color(Color.m441getRedimpl(jFromToken8), Color.m440getGreenimpl(jFromToken8), Color.m438getBlueimpl(jFromToken8), f2, Color.m439getColorSpaceimpl(jFromToken8));
        long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens4);
        long jColor3 = ColorKt.Color(Color.m441getRedimpl(jFromToken9), Color.m440getGreenimpl(jFromToken9), Color.m438getBlueimpl(jFromToken9), f2, Color.m439getColorSpaceimpl(jFromToken9));
        long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens3);
        SliderColors sliderColors2 = new SliderColors(jFromToken, jFromToken2, jFromToken3, jFromToken4, jFromToken5, jM443compositeOverOWjLjI, jColor, jColor2, jColor3, ColorKt.Color(Color.m441getRedimpl(jFromToken10), Color.m440getGreenimpl(jFromToken10), Color.m438getBlueimpl(jFromToken10), f, Color.m439getColorSpaceimpl(jFromToken10)));
        colorScheme.defaultSliderColorsCached = sliderColors2;
        return sliderColors2;
    }

    /* JADX INFO: renamed from: Thumb-9LiSoMs, reason: not valid java name */
    public final void m295Thumb9LiSoMs(MutableInteractionSource mutableInteractionSource, Modifier modifier, SliderColors sliderColors, boolean z, long j, Composer composer, int i, int i2) {
        int i3;
        long j2;
        int i4;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-290277409);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mutableInteractionSource) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48 | (composerStartRestartGroup.changed(sliderColors) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i4 = i5 | 24576;
            j2 = j;
        } else {
            j2 = j;
            i4 = i5 | (composerStartRestartGroup.changed(j2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES);
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i4) != 74898, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion;
                if (i6 != 0) {
                    j2 = SliderKt.ThumbSize;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1236)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new SnapshotStateList();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue;
            boolean z2 = (i4 & 14) == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, mutableInteractionSource, (Function2) objRememberedValue2);
            SpacerKt.Spacer(BackgroundKt.m32backgroundbw27NRU(HoverableKt.hoverable$default(SizeKt.m140size6HolHcs(modifier2, !snapshotStateList.isEmpty() ? DpSize.m744copyDwJknco$default(Dp.m739constructorimpl(DpSize.m746getWidthD9Ej5fM(j2) / 2), 0.0f, 2, j2) : j2), mutableInteractionSource), z ? sliderColors.thumbColor : sliderColors.disabledThumbColor, ShapesKt.getValue(SliderTokens.HandleShape, composerStartRestartGroup)), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SliderDefaults$$ExternalSyntheticLambda1 sliderDefaults$$ExternalSyntheticLambda1 = new SliderDefaults$$ExternalSyntheticLambda1();
            sliderDefaults$$ExternalSyntheticLambda1.f$0 = this;
            sliderDefaults$$ExternalSyntheticLambda1.f$1 = mutableInteractionSource;
            sliderDefaults$$ExternalSyntheticLambda1.f$2 = modifier2;
            sliderDefaults$$ExternalSyntheticLambda1.f$3 = sliderColors;
            sliderDefaults$$ExternalSyntheticLambda1.f$4 = z;
            sliderDefaults$$ExternalSyntheticLambda1.f$5 = j2;
            sliderDefaults$$ExternalSyntheticLambda1.f$6 = i;
            sliderDefaults$$ExternalSyntheticLambda1.f$7 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sliderDefaults$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: renamed from: Thumb-HwbPF3A, reason: not valid java name */
    public final void m296ThumbHwbPF3A(MutableInteractionSource mutableInteractionSource, SliderState sliderState, Modifier modifier, SliderColors sliderColors, boolean z, long j, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-889714565);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mutableInteractionSource) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(sliderState) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(sliderColors) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(this) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1290)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new SnapshotStateList();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue;
            boolean z2 = (i3 & 14) == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new SliderDefaults$Thumb$3$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, mutableInteractionSource, (Function2) objRememberedValue2);
            SpacerKt.Spacer(BackgroundKt.m32backgroundbw27NRU(HoverableKt.hoverable$default(SizeKt.m140size6HolHcs(modifier2, !snapshotStateList.isEmpty() ? sliderState.orientation == Orientation.Vertical ? DpSize.m744copyDwJknco$default(0.0f, Dp.m739constructorimpl(DpSize.m745getHeightD9Ej5fM(j) / 2), 1, j) : DpSize.m744copyDwJknco$default(Dp.m739constructorimpl(DpSize.m746getWidthD9Ej5fM(j) / 2), 0.0f, 2, j) : j), mutableInteractionSource), z ? sliderColors.thumbColor : sliderColors.disabledThumbColor, ShapesKt.getValue(SliderTokens.HandleShape, composerStartRestartGroup)), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SliderDefaults$$ExternalSyntheticLambda0 sliderDefaults$$ExternalSyntheticLambda0 = new SliderDefaults$$ExternalSyntheticLambda0();
            sliderDefaults$$ExternalSyntheticLambda0.f$0 = this;
            sliderDefaults$$ExternalSyntheticLambda0.f$1 = mutableInteractionSource;
            sliderDefaults$$ExternalSyntheticLambda0.f$2 = sliderState;
            sliderDefaults$$ExternalSyntheticLambda0.f$3 = modifier2;
            sliderDefaults$$ExternalSyntheticLambda0.f$4 = sliderColors;
            sliderDefaults$$ExternalSyntheticLambda0.f$5 = z;
            sliderDefaults$$ExternalSyntheticLambda0.f$6 = j;
            sliderDefaults$$ExternalSyntheticLambda0.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sliderDefaults$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Track-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m297Track4EFweAY(androidx.compose.material3.SliderState r18, androidx.compose.ui.Modifier r19, boolean r20, androidx.compose.material3.SliderColors r21, kotlin.jvm.functions.Function2 r22, kotlin.jvm.functions.Function3 r23, float r24, float r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m297Track4EFweAY(androidx.compose.material3.SliderState, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0117  */
    /* JADX INFO: renamed from: Track-mnvyFg4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m298TrackmnvyFg4(androidx.compose.material3.SliderState r22, float r23, androidx.compose.ui.Modifier r24, boolean r25, androidx.compose.material3.SliderColors r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function3 r28, float r29, float r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m298TrackmnvyFg4(androidx.compose.material3.SliderState, float, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX INFO: renamed from: TrackImpl-VvwgllI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m299TrackImplVvwgllI(androidx.compose.material3.SliderState r21, float r22, androidx.compose.ui.Modifier r23, boolean r24, androidx.compose.material3.SliderColors r25, kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function3 r27, float r28, float r29, boolean r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 629
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m299TrackImplVvwgllI(androidx.compose.material3.SliderState, float, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, boolean, androidx.compose.runtime.Composer, int, int):void");
    }
}
