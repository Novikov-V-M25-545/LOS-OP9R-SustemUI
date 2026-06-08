package androidx.compose.material3;

import androidx.compose.animation.core.SnapSpec;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SwitchKt {
    public static final SnapSpec SnapSpec;
    public static final float SwitchHeight;
    public static final float SwitchWidth;
    public static final float ThumbDiameter;
    public static final float ThumbPadding;
    public static final float UncheckedThumbDiameter;

    static {
        float f = SwitchTokens.SelectedHandleWidth;
        ThumbDiameter = f;
        UncheckedThumbDiameter = SwitchTokens.UnselectedHandleWidth;
        SwitchWidth = SwitchTokens.TrackWidth;
        float f2 = SwitchTokens.TrackHeight;
        SwitchHeight = f2;
        ThumbPadding = Dp.m739constructorimpl(Dp.m739constructorimpl(f2 - f) / 2);
        SnapSpec = new SnapSpec(0);
    }

    public static final void Switch(boolean z, Function1 function1, Modifier modifier, Function2 function2, boolean z2, SwitchColors switchColors, Composer composer, int i, int i2) {
        Function2 function22;
        int i3;
        boolean z3;
        int i4;
        Function1 function12;
        Modifier modifier2;
        SwitchColors switchColors2;
        boolean z4;
        int i5;
        Function2 function23;
        int i6;
        Composer composer2;
        Modifier.Companion companion;
        int i7;
        boolean z5;
        Function2 function24;
        int i8;
        SwitchColors switchColors3;
        boolean z6;
        boolean z7;
        MutableInteractionSource mutableInteractionSource;
        Modifier modifierM178toggleableO2vRcR0;
        boolean z8 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-263339167);
        int i9 = i | (composerStartRestartGroup.changed(z8) ? 4 : 2);
        if ((i & 48) == 0) {
            i9 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i10 = i9 | 384;
        int i11 = i2 & 8;
        if (i11 != 0) {
            i3 = i9 | 3456;
            function22 = function2;
        } else {
            function22 = function2;
            i3 = i10 | (composerStartRestartGroup.changedInstance(function22) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        }
        int i12 = i2 & 16;
        if (i12 != 0) {
            i4 = i3 | 24576;
            z3 = z2;
        } else {
            z3 = z2;
            i4 = i3 | (composerStartRestartGroup.changed(z3) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES);
        }
        int i13 = i4 | 1638400;
        if (composerStartRestartGroup.shouldExecute((599187 & i13) != 599186, i13 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                Modifier.Companion companion2 = Modifier.Companion;
                if (i11 != 0) {
                    function22 = null;
                }
                boolean z9 = i12 == 0 ? z3 : true;
                float f = SwitchDefaults.IconSize;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.SwitchDefaults.colors (Switch.kt:306)");
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                SwitchColors switchColors4 = colorScheme.defaultSwitchColorsCached;
                i5 = 2;
                long j = colorScheme.surface;
                if (switchColors4 == null) {
                    i7 = -458753;
                    long jFromToken = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.SelectedHandleColor);
                    function23 = function22;
                    long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.SelectedTrackColor);
                    long j2 = Color.Transparent;
                    z5 = z9;
                    long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.SelectedIconColor);
                    i6 = i13;
                    companion = companion2;
                    long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.UnselectedHandleColor);
                    long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.UnselectedTrackColor);
                    long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.UnselectedFocusTrackOutlineColor);
                    long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.UnselectedIconColor);
                    long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.DisabledSelectedHandleColor);
                    long jM443compositeOverOWjLjI = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken8), Color.m440getGreenimpl(jFromToken8), Color.m438getBlueimpl(jFromToken8), SwitchTokens.DisabledSelectedHandleOpacity, Color.m439getColorSpaceimpl(jFromToken8)), j);
                    long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.DisabledSelectedTrackColor);
                    float f2 = SwitchTokens.DisabledTrackOpacity;
                    long jM443compositeOverOWjLjI2 = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken9), Color.m440getGreenimpl(jFromToken9), Color.m438getBlueimpl(jFromToken9), f2, Color.m439getColorSpaceimpl(jFromToken9)), j);
                    composer2 = composerStartRestartGroup;
                    long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.DisabledSelectedIconColor);
                    long jM443compositeOverOWjLjI3 = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken10), Color.m440getGreenimpl(jFromToken10), Color.m438getBlueimpl(jFromToken10), SwitchTokens.DisabledSelectedIconOpacity, Color.m439getColorSpaceimpl(jFromToken10)), j);
                    long jFromToken11 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.DisabledUnselectedHandleColor);
                    long jM443compositeOverOWjLjI4 = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken11), Color.m440getGreenimpl(jFromToken11), Color.m438getBlueimpl(jFromToken11), SwitchTokens.DisabledUnselectedHandleOpacity, Color.m439getColorSpaceimpl(jFromToken11)), j);
                    long jFromToken12 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.DisabledUnselectedTrackColor);
                    long jM443compositeOverOWjLjI5 = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken12), Color.m440getGreenimpl(jFromToken12), Color.m438getBlueimpl(jFromToken12), f2, Color.m439getColorSpaceimpl(jFromToken12)), j);
                    long jFromToken13 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.DisabledUnselectedTrackOutlineColor);
                    long jM443compositeOverOWjLjI6 = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken13), Color.m440getGreenimpl(jFromToken13), Color.m438getBlueimpl(jFromToken13), f2, Color.m439getColorSpaceimpl(jFromToken13)), j);
                    long jFromToken14 = ColorSchemeKt.fromToken(colorScheme, SwitchTokens.DisabledUnselectedIconColor);
                    long jM443compositeOverOWjLjI7 = ColorKt.m443compositeOverOWjLjI(ColorKt.Color(Color.m441getRedimpl(jFromToken14), Color.m440getGreenimpl(jFromToken14), Color.m438getBlueimpl(jFromToken14), SwitchTokens.DisabledUnselectedIconOpacity, Color.m439getColorSpaceimpl(jFromToken14)), j);
                    switchColors4 = new SwitchColors();
                    switchColors4.checkedThumbColor = jFromToken;
                    switchColors4.checkedTrackColor = jFromToken2;
                    switchColors4.checkedBorderColor = j2;
                    switchColors4.checkedIconColor = jFromToken3;
                    switchColors4.uncheckedThumbColor = jFromToken4;
                    switchColors4.uncheckedTrackColor = jFromToken5;
                    switchColors4.uncheckedBorderColor = jFromToken6;
                    switchColors4.uncheckedIconColor = jFromToken7;
                    switchColors4.disabledCheckedThumbColor = jM443compositeOverOWjLjI;
                    switchColors4.disabledCheckedTrackColor = jM443compositeOverOWjLjI2;
                    switchColors4.disabledCheckedBorderColor = j2;
                    switchColors4.disabledCheckedIconColor = jM443compositeOverOWjLjI3;
                    switchColors4.disabledUncheckedThumbColor = jM443compositeOverOWjLjI4;
                    switchColors4.disabledUncheckedTrackColor = jM443compositeOverOWjLjI5;
                    switchColors4.disabledUncheckedBorderColor = jM443compositeOverOWjLjI6;
                    switchColors4.disabledUncheckedIconColor = jM443compositeOverOWjLjI7;
                    VarHandle.storeStoreFence();
                    colorScheme.defaultSwitchColorsCached = switchColors4;
                } else {
                    function23 = function22;
                    i6 = i13;
                    composer2 = composerStartRestartGroup;
                    companion = companion2;
                    i7 = -458753;
                    z5 = z9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function24 = function23;
                modifier2 = companion;
                i8 = i6 & i7;
                switchColors3 = switchColors4;
                z6 = z5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
                switchColors3 = switchColors;
                i8 = i13 & (-458753);
                z6 = z3;
                composer2 = composerStartRestartGroup;
                i5 = 2;
                function24 = function22;
            }
            composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.Switch (Switch.kt:98)");
            }
            Composer composer3 = composer2;
            composer3.startReplaceGroup(1768604058);
            Object objRememberedValue = composer3.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer3.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
            composer3.endReplaceGroup();
            if (function1 != null) {
                Modifier.Companion companion3 = Modifier.Companion;
                HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
                MinimumInteractiveModifier minimumInteractiveModifier = MinimumInteractiveModifier.INSTANCE;
                companion3.getClass();
                z7 = z6;
                mutableInteractionSource = mutableInteractionSource2;
                modifierM178toggleableO2vRcR0 = ToggleableKt.m178toggleableO2vRcR0(minimumInteractiveModifier, z, mutableInteractionSource, null, z7, Role.m643boximpl(i5), function1);
                function12 = function1;
            } else {
                function12 = function1;
                z7 = z6;
                mutableInteractionSource = mutableInteractionSource2;
                modifierM178toggleableO2vRcR0 = Modifier.Companion;
            }
            Modifier modifierThen = modifier2.then(modifierM178toggleableO2vRcR0);
            Alignment.Companion.getClass();
            int i14 = i8 << 3;
            int i15 = (i14 & 57344) | (i14 & 112) | ((i8 >> 6) & 896);
            MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource;
            boolean z10 = z7;
            Function2 function25 = function24;
            switchColors2 = switchColors3;
            composerStartRestartGroup = composer3;
            z8 = z;
            SwitchImpl(SizeKt.m136requiredSizeVpY3zN4(SizeKt.wrapContentSize$default(modifierThen, Alignment.Companion.Center, false, i5, null), SwitchWidth, SwitchHeight), z8, z10, switchColors2, function25, mutableInteractionSource3, ShapesKt.getValue(SwitchTokens.HandleShape, composer3), composerStartRestartGroup, i15);
            function22 = function25;
            z4 = z10;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            switchColors2 = switchColors;
            z4 = z3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SwitchKt$$ExternalSyntheticLambda1 switchKt$$ExternalSyntheticLambda1 = new SwitchKt$$ExternalSyntheticLambda1();
            switchKt$$ExternalSyntheticLambda1.f$0 = z8;
            switchKt$$ExternalSyntheticLambda1.f$1 = function12;
            switchKt$$ExternalSyntheticLambda1.f$2 = modifier2;
            switchKt$$ExternalSyntheticLambda1.f$3 = function22;
            switchKt$$ExternalSyntheticLambda1.f$4 = z4;
            switchKt$$ExternalSyntheticLambda1.f$5 = switchColors2;
            switchKt$$ExternalSyntheticLambda1.f$7 = i;
            switchKt$$ExternalSyntheticLambda1.f$8 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(switchKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SwitchImpl(androidx.compose.ui.Modifier r18, boolean r19, boolean r20, androidx.compose.material3.SwitchColors r21, kotlin.jvm.functions.Function2 r22, androidx.compose.foundation.interaction.InteractionSource r23, androidx.compose.ui.graphics.Shape r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instruction units count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SwitchKt.SwitchImpl(androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.material3.SwitchColors, kotlin.jvm.functions.Function2, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.ui.graphics.Shape, androidx.compose.runtime.Composer, int):void");
    }
}
