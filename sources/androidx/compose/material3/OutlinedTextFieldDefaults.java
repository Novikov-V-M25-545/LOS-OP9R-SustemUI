package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldType;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OutlinedTextFieldDefaults {
    public static final OutlinedTextFieldDefaults INSTANCE = new OutlinedTextFieldDefaults();
    public static final float MinHeight = Dp.m739constructorimpl(56);
    public static final float MinWidth = Dp.m739constructorimpl(280);
    public static final float UnfocusedBorderThickness = Dp.m739constructorimpl(1);
    public static final float FocusedBorderThickness = Dp.m739constructorimpl(2);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013c  */
    /* JADX INFO: renamed from: Container-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m278Container4EFweAY(boolean r26, boolean r27, androidx.compose.foundation.interaction.InteractionSource r28, androidx.compose.ui.Modifier r29, androidx.compose.material3.TextFieldColors r30, androidx.compose.ui.graphics.Shape r31, float r32, float r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldDefaults.m278Container4EFweAY(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.ui.Modifier, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    public final void DecorationBox(Function2 function2, boolean z, boolean z2, VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda0, InteractionSource interactionSource, boolean z3, Function2 function22, Function2 function23, Function2 function24, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function25, Composer composer, int i) {
        int i2;
        Composer composer2;
        PaddingValues paddingValues2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1732281618);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed("") ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i4 = i & 3072;
        int i5 = LineageHardwareManager.FEATURE_VIBRATOR;
        if (i4 == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        int i6 = i & 24576;
        int i7 = LineageHardwareManager.FEATURE_DISPLAY_MODES;
        if (i6 == 0) {
            i2 |= composerStartRestartGroup.changed(visualTransformation$Companion$$ExternalSyntheticLambda0) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(interactionSource) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((i & 12582912) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function22) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(null) ? 536870912 : 268435456;
        }
        int i8 = 14155776 | (composerStartRestartGroup.changedInstance(function23) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function24) ? 32 : 16) | (composerStartRestartGroup.changedInstance(null) ? 256 : 128);
        if (composerStartRestartGroup.changedInstance(null)) {
            i5 = 2048;
        }
        int i9 = i8 | i5;
        if (composerStartRestartGroup.changed(textFieldColors)) {
            i7 = LineageHardwareManager.FEATURE_READING_ENHANCEMENT;
        }
        int i10 = i9 | i7 | 65536;
        if (composerStartRestartGroup.shouldExecute(((i2 & 306783379) == 306783378 && (4793491 & i10) == 4793490) ? false : true, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                float f = TextFieldImplKt.TextFieldPadding;
                PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f, f, f, f);
                i3 = i10 & (-458753);
                paddingValues2 = paddingValuesImpl;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                i3 = i10 & (-458753);
                paddingValues2 = paddingValues;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1156)");
            }
            int i11 = i3;
            boolean z4 = ((i2 & 14) == 4) | ((i2 & 57344) == 16384);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue == Composer.Companion.getEmpty()) {
                AnnotatedString annotatedString = new AnnotatedString("");
                visualTransformation$Companion$$ExternalSyntheticLambda0.getClass();
                objRememberedValue = new TransformedText(annotatedString, OffsetMapping.Companion.Identity);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            String str = ((TransformedText) objRememberedValue).text.text;
            TextFieldType textFieldType = TextFieldType.Outlined;
            TextFieldLabelPosition$Attached textFieldLabelPosition$Attached = new TextFieldLabelPosition$Attached();
            composerStartRestartGroup.startReplaceGroup(1927058812);
            composerStartRestartGroup.endReplaceGroup();
            int i12 = i2 >> 9;
            int i13 = i11 << 21;
            composer2 = composerStartRestartGroup;
            TextFieldImplKt.CommonDecorationBox(textFieldType, str, function2, textFieldLabelPosition$Attached, null, function22, null, function23, function24, z2, z, z3, interactionSource, paddingValues2, textFieldColors, function25, composer2, ((i2 << 3) & 896) | 6 | (i12 & 458752) | (i12 & 3670016) | (i13 & 29360128) | (i13 & 234881024) | (i13 & 1879048192), (i12 & 7168) | (i2 & 896) | ((i11 >> 9) & 14) | ((i2 >> 6) & 112) | ((i2 >> 3) & 57344) | ((i11 << 6) & 3670016) | 12582912);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            paddingValues2 = paddingValues;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            OutlinedTextFieldDefaults$$ExternalSyntheticLambda1 outlinedTextFieldDefaults$$ExternalSyntheticLambda1 = new OutlinedTextFieldDefaults$$ExternalSyntheticLambda1();
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$0 = this;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$2 = function2;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$3 = z;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$4 = z2;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$5 = visualTransformation$Companion$$ExternalSyntheticLambda0;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$6 = interactionSource;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$7 = z3;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$9 = function22;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$11 = function23;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$12 = function24;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$15 = textFieldColors;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$16 = paddingValues2;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$17 = function25;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda1.f$18 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(outlinedTextFieldDefaults$$ExternalSyntheticLambda1);
        }
    }
}
