package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldType;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation$Companion;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDefaults {
    public static final TextFieldDefaults INSTANCE = new TextFieldDefaults();

    static {
        Dp.m739constructorimpl(56);
        Dp.m739constructorimpl(280);
        Dp.m739constructorimpl(1);
        Dp.m739constructorimpl(2);
    }

    /* JADX INFO: renamed from: supportingTextPadding-a9UjIt4$material3$default, reason: not valid java name */
    public static PaddingValuesImpl m308supportingTextPaddinga9UjIt4$material3$default() {
        float f = TextFieldImplKt.TextFieldPadding;
        return new PaddingValuesImpl(f, TextFieldImplKt.SupportingTopPadding, f, Dp.m739constructorimpl(0));
    }

    public final void DecorationBox(String str, Function2 function2, boolean z, InteractionSource interactionSource, Function2 function22, Function2 function23, Function2 function24, Shape shape, TextFieldColors textFieldColors, PaddingValuesImpl paddingValuesImpl, Function2 function25, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1806980801);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(true) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i3 = i & 24576;
        int i4 = LineageHardwareManager.FEATURE_DISPLAY_MODES;
        if (i3 == 0) {
            i2 |= composerStartRestartGroup.changed(VisualTransformation$Companion.None) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : 8192;
        }
        int i5 = 196608 & i;
        int i6 = LineageHardwareManager.FEATURE_COLOR_BALANCE;
        if (i5 == 0) {
            i2 |= composerStartRestartGroup.changed(interactionSource) ? 131072 : 65536;
        }
        int i7 = i2 | 14155776;
        if ((100663296 & i) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function22) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function23) ? 536870912 : 268435456;
        }
        int i8 = (composerStartRestartGroup.changedInstance(function24) ? 4 : 2) | 113249712;
        if (composerStartRestartGroup.changed(shape)) {
            i4 = LineageHardwareManager.FEATURE_READING_ENHANCEMENT;
        }
        int i9 = i8 | i4;
        if (!composerStartRestartGroup.changed(textFieldColors)) {
            i6 = 65536;
        }
        int i10 = i9 | i6 | (composerStartRestartGroup.changed(paddingValuesImpl) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        if (composerStartRestartGroup.shouldExecute(((i7 & 306783379) == 306783378 && (38347923 & i10) == 38347922) ? false : true, i7 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:395)");
            }
            boolean z2 = ((i7 & 14) == 4) | ((i7 & 57344) == 16384);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TransformedText(new AnnotatedString(str), OffsetMapping.Companion.Identity);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            String str2 = ((TransformedText) objRememberedValue).text.text;
            TextFieldType textFieldType = TextFieldType.Filled;
            TextFieldLabelPosition$Attached textFieldLabelPosition$Attached = new TextFieldLabelPosition$Attached();
            composerStartRestartGroup.startReplaceGroup(-1353131191);
            composerStartRestartGroup.endReplaceGroup();
            int i11 = i7 >> 9;
            composer2 = composerStartRestartGroup;
            TextFieldImplKt.CommonDecorationBox(textFieldType, str2, function2, textFieldLabelPosition$Attached, null, function22, function23, function24, null, true, z, false, interactionSource, paddingValuesImpl, textFieldColors, function25, composer2, ((i7 << 3) & 896) | 6 | (i11 & 458752) | (i11 & 3670016) | ((i10 << 21) & 29360128) | 905969664, (i11 & 7168) | 6 | ((i7 >> 6) & 112) | (i7 & 896) | ((i7 >> 3) & 57344) | ((i10 >> 3) & 458752) | ((i10 << 3) & 3670016) | 12582912);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TextFieldDefaults$$ExternalSyntheticLambda0 textFieldDefaults$$ExternalSyntheticLambda0 = new TextFieldDefaults$$ExternalSyntheticLambda0();
            textFieldDefaults$$ExternalSyntheticLambda0.f$0 = this;
            textFieldDefaults$$ExternalSyntheticLambda0.f$1 = str;
            textFieldDefaults$$ExternalSyntheticLambda0.f$2 = function2;
            textFieldDefaults$$ExternalSyntheticLambda0.f$3 = z;
            textFieldDefaults$$ExternalSyntheticLambda0.f$6 = interactionSource;
            textFieldDefaults$$ExternalSyntheticLambda0.f$9 = function22;
            textFieldDefaults$$ExternalSyntheticLambda0.f$10 = function23;
            textFieldDefaults$$ExternalSyntheticLambda0.f$11 = function24;
            textFieldDefaults$$ExternalSyntheticLambda0.f$15 = shape;
            textFieldDefaults$$ExternalSyntheticLambda0.f$16 = textFieldColors;
            textFieldDefaults$$ExternalSyntheticLambda0.f$17 = paddingValuesImpl;
            textFieldDefaults$$ExternalSyntheticLambda0.f$18 = function25;
            textFieldDefaults$$ExternalSyntheticLambda0.f$19 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textFieldDefaults$$ExternalSyntheticLambda0);
        }
    }
}
