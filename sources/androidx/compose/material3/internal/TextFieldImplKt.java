package androidx.compose.material3.internal;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.TextFieldLabelPosition$Attached;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.material3.tokens.SmallIconButtonTokens;
import androidx.compose.material3.tokens.TypeScaleTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldImplKt {
    public static final float MinFocusedLabelLineHeight;
    public static final float MinSupportingTextLineHeight;
    public static final float MinTextLineHeight;
    public static final float PrefixSuffixTextPadding;
    public static final float SupportingTopPadding;
    public static final float TextFieldPadding;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TextFieldType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                TextFieldType textFieldType = TextFieldType.Filled;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[InputPhase.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                InputPhase inputPhase = InputPhase.Focused;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                InputPhase inputPhase2 = InputPhase.Focused;
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        float f = 16;
        TextFieldPadding = Dp.m739constructorimpl(f);
        float f2 = 4;
        Dp.m739constructorimpl(f2);
        Dp.m739constructorimpl(f2);
        SupportingTopPadding = Dp.m739constructorimpl(f2);
        PrefixSuffixTextPadding = Dp.m739constructorimpl(2);
        MinTextLineHeight = Dp.m739constructorimpl(24);
        MinFocusedLabelLineHeight = Dp.m739constructorimpl(f);
        MinSupportingTextLineHeight = Dp.m739constructorimpl(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0984  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CommonDecorationBox(androidx.compose.material3.internal.TextFieldType r44, java.lang.CharSequence r45, kotlin.jvm.functions.Function2 r46, androidx.compose.material3.TextFieldLabelPosition$Attached r47, kotlin.jvm.functions.Function3 r48, kotlin.jvm.functions.Function2 r49, kotlin.jvm.functions.Function2 r50, kotlin.jvm.functions.Function2 r51, kotlin.jvm.functions.Function2 r52, boolean r53, boolean r54, boolean r55, androidx.compose.foundation.interaction.InteractionSource r56, androidx.compose.foundation.layout.PaddingValues r57, androidx.compose.material3.TextFieldColors r58, kotlin.jvm.functions.Function2 r59, androidx.compose.runtime.Composer r60, int r61, int r62) {
        /*
            Method dump skipped, instruction units count: 2530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.TextFieldImplKt.CommonDecorationBox(androidx.compose.material3.internal.TextFieldType, java.lang.CharSequence, kotlin.jvm.functions.Function2, androidx.compose.material3.TextFieldLabelPosition$Attached, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.TextFieldColors, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: Decoration-3J-VO9M, reason: not valid java name */
    public static final void m319Decoration3JVO9M(long j, TextStyle textStyle, Function2 function2, Composer composer, int i) {
        long j2;
        TextStyle textStyle2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(396611577);
        int i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i | (composerStartRestartGroup.changed(textStyle) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:325)");
            }
            j2 = j;
            textStyle2 = textStyle;
            function22 = function2;
            ProvideContentColorTextStyleKt.m317ProvideContentColorTextStyle3JVO9M(j2, textStyle2, function22, composerStartRestartGroup, i2 & 1022);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            textStyle2 = textStyle;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TextFieldImplKt$$ExternalSyntheticLambda8 textFieldImplKt$$ExternalSyntheticLambda8 = new TextFieldImplKt$$ExternalSyntheticLambda8();
            textFieldImplKt$$ExternalSyntheticLambda8.f$0 = j2;
            textFieldImplKt$$ExternalSyntheticLambda8.f$1 = textStyle2;
            textFieldImplKt$$ExternalSyntheticLambda8.f$2 = function22;
            textFieldImplKt$$ExternalSyntheticLambda8.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textFieldImplKt$$ExternalSyntheticLambda8);
        }
    }

    /* JADX INFO: renamed from: Decoration-Iv8Zu3U, reason: not valid java name */
    public static final void m320DecorationIv8Zu3U(long j, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(590397809);
        int i2 = i | (composerStartRestartGroup.changed(j) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function2) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:330)");
            }
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.LocalContentColor.provides(Color.m434boximpl(j)), function2, composerStartRestartGroup, (i2 & 112) | 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TextFieldImplKt$$ExternalSyntheticLambda9 textFieldImplKt$$ExternalSyntheticLambda9 = new TextFieldImplKt$$ExternalSyntheticLambda9();
            textFieldImplKt$$ExternalSyntheticLambda9.f$0 = j;
            textFieldImplKt$$ExternalSyntheticLambda9.f$1 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textFieldImplKt$$ExternalSyntheticLambda9);
        }
    }

    public static final Alignment.Horizontal getMinimizedAlignment(TextFieldLabelPosition$Attached textFieldLabelPosition$Attached) {
        if (textFieldLabelPosition$Attached instanceof TextFieldLabelPosition$Attached) {
            return textFieldLabelPosition$Attached.minimizedAlignment;
        }
        throw new IllegalArgumentException("Unknown position: " + textFieldLabelPosition$Attached);
    }

    public static final float minimizedLabelHalfHeight(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.internal.minimizedLabelHalfHeight (TextFieldImpl.kt:527)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
        }
        Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        long j = typography.bodySmall.paragraphStyle.lineHeight;
        long j2 = TypeScaleTokens.BodySmallLineHeight;
        if ((1095216660480L & j) != 4294967296L) {
            j = j2;
        }
        float fM739constructorimpl = Dp.m739constructorimpl(((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo53toDpGaN1DYA(j) / 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fM739constructorimpl;
    }

    public static final float textFieldHorizontalIconPadding(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.internal.textFieldHorizontalIconPadding (TextFieldImpl.kt:520)");
        }
        float fM739constructorimpl = ((Dp) composer.consume(InteractiveComponentSizeKt.LocalMinimumInteractiveComponentSize)).value;
        if (Float.isNaN(fM739constructorimpl)) {
            fM739constructorimpl = Dp.m739constructorimpl(0);
        }
        float fM739constructorimpl2 = Dp.m739constructorimpl(Dp.m739constructorimpl(fM739constructorimpl - SmallIconButtonTokens.IconSize) / 2);
        float fM739constructorimpl3 = Dp.m739constructorimpl(0);
        if (fM739constructorimpl2 < fM739constructorimpl3) {
            fM739constructorimpl2 = fM739constructorimpl3;
        }
        float fM739constructorimpl4 = Dp.m739constructorimpl(fM739constructorimpl2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fM739constructorimpl4;
    }
}
