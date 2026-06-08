package com.android.systemui.statusbar.chips.ui.compose;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.chips.ui.model.ColorsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerStateKt;
import com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingStateKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Pair;
import kotlin.text.StringsKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChipContentKt {
    public static final void ChipContent(OngoingActivityChipModel.Content content, OngoingActivityChipModel.ChipIcon chipIcon, ColorsModel colorsModel, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composer2;
        float fM739constructorimpl;
        float fM739constructorimpl2;
        String strStringResource;
        Composer composer3;
        Composer composerStartRestartGroup = composer.startRestartGroup(898331455);
        int i2 = i | (composerStartRestartGroup.changed(content) ? 4 : 2) | (composerStartRestartGroup.changed(chipIcon) ? 32 : 16) | (composerStartRestartGroup.changed(colorsModel) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.chips.ui.compose.ChipContent (ChipContent.kt:59)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalContext);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            Locale locale = ((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).getLocales().get(0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.labelLargeEmphasized;
            long jColor = ColorKt.Color(colorsModel.text(context));
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.ongoing_activity_chip_max_text_width, composerStartRestartGroup, 0);
            if (chipIcon == null || chipIcon.hasEmbeddedPadding) {
                composerStartRestartGroup.startReplaceGroup(252011495);
                composerStartRestartGroup.endReplaceGroup();
                fM739constructorimpl = Dp.m739constructorimpl(0);
            } else {
                composerStartRestartGroup.startReplaceGroup(251818241);
                fM739constructorimpl = PrimitiveResources_androidKt.dimensionResource(R.dimen.ongoing_activity_chip_icon_text_padding, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            float f = fM739constructorimpl;
            if (chipIcon == null || !chipIcon.hasEmbeddedPadding) {
                composerStartRestartGroup.startReplaceGroup(252442023);
                composerStartRestartGroup.endReplaceGroup();
                fM739constructorimpl2 = Dp.m739constructorimpl(0);
            } else {
                composerStartRestartGroup.startReplaceGroup(252291053);
                fM739constructorimpl2 = PrimitiveResources_androidKt.dimensionResource(R.dimen.ongoing_activity_chip_text_end_padding_for_embedded_padding_icon, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            float f2 = fM739constructorimpl2;
            TextMeasurer textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(composerStartRestartGroup);
            if (content instanceof OngoingActivityChipModel.Content.Timer) {
                composerStartRestartGroup.startReplaceGroup(252624582);
                OngoingActivityChipModel.Content.Timer timer = (OngoingActivityChipModel.Content.Timer) content;
                String str = (String) ChronometerStateKt.rememberChronometerState(timer.startTimeMs, timer.isEventInFuture, timer.timeSource, composerStartRestartGroup).currentTimeText$delegate.getValue();
                if (str == null) {
                    composerStartRestartGroup.startReplaceGroup(252920259);
                    composerStartRestartGroup.endReplaceGroup();
                    modifier2 = modifier;
                    composer3 = composerStartRestartGroup;
                } else {
                    composerStartRestartGroup.startReplaceGroup(252920260);
                    modifier2 = modifier;
                    Modifier modifierM2569hideTextIfDoesNotFit10urn00 = m2569hideTextIfDoesNotFit10urn00(modifier2, str, textStyle, textMeasurerRememberTextMeasurer, fDimensionResource, f, f2);
                    NeverDecreaseWidthElement neverDecreaseWidthElement = new NeverDecreaseWidthElement();
                    neverDecreaseWidthElement.density = density;
                    neverDecreaseWidthElement.locale = locale;
                    VarHandle.storeStoreFence();
                    TextKt.m310TextNvy7gAk(str, modifierM2569hideTextIfDoesNotFit10urn00.then(neverDecreaseWidthElement), jColor, 0L, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerStartRestartGroup, 0, 3072, 122872);
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                }
                composer3.endReplaceGroup();
                composer2 = composer3;
            } else {
                modifier2 = modifier;
                if (content instanceof OngoingActivityChipModel.Content.Countdown) {
                    composerStartRestartGroup.startReplaceGroup(253737885);
                    String str2 = NumberFormat.getIntegerInstance().format(((OngoingActivityChipModel.Content.Countdown) content).secondsUntilStarted);
                    str2.getClass();
                    NeverDecreaseWidthElement neverDecreaseWidthElement2 = new NeverDecreaseWidthElement();
                    neverDecreaseWidthElement2.density = density;
                    neverDecreaseWidthElement2.locale = locale;
                    VarHandle.storeStoreFence();
                    TextKt.m310TextNvy7gAk(str2, modifier2.then(neverDecreaseWidthElement2), jColor, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, textStyle, composerStartRestartGroup, 0, 3072, 121848);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    if (content instanceof OngoingActivityChipModel.Content.Text) {
                        composer2.startReplaceGroup(254188501);
                        String str3 = ((OngoingActivityChipModel.Content.Text) content).text;
                        if (StringsKt.isBlank(str3)) {
                            composer2.startReplaceGroup(248885827);
                        } else {
                            composer2.startReplaceGroup(254260266);
                            TextKt.m310TextNvy7gAk(str3, m2569hideTextIfDoesNotFit10urn00(modifier2, str3, textStyle, textMeasurerRememberTextMeasurer, fDimensionResource, f, f2), jColor, 0L, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composer2, 0, 3072, 122872);
                            composer2 = composer2;
                        }
                        composer2.endReplaceGroup();
                        composer2.endReplaceGroup();
                        modifier2 = modifier;
                    } else {
                        if (!(content instanceof OngoingActivityChipModel.Content.ShortTimeDelta)) {
                            if (!(content instanceof OngoingActivityChipModel.Content.IconOnly)) {
                                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer2, 8149370);
                            }
                            composer2.startReplaceGroup(255959190);
                            composer2.endReplaceGroup();
                            throw new IllegalStateException("ChipContent should only be used if the chip shows text");
                        }
                        composer2.startReplaceGroup(254971871);
                        OngoingActivityChipModel.Content.ShortTimeDelta shortTimeDelta = (OngoingActivityChipModel.Content.ShortTimeDelta) content;
                        Pair pair = (Pair) TimeRemainingStateKt.rememberTimeRemainingState(shortTimeDelta.time, shortTimeDelta.timeSource, composer2).timeRemainingData$delegate.getValue();
                        if (pair == null) {
                            composer2.startReplaceGroup(255223342);
                            composer2.endReplaceGroup();
                            modifier2 = modifier;
                        } else {
                            composer2.startReplaceGroup(255223343);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.statusbar.chips.ui.viewmodel.formatTimeRemainingData (TimeRemainingState.kt:128)");
                            }
                            composer2.startReplaceGroup(1654264167);
                            int iIntValue = ((Number) pair.component1()).intValue();
                            Long l = (Long) pair.component2();
                            if (l == null) {
                                composer2.startReplaceGroup(459327831);
                                strStringResource = StringResources_androidKt.stringResource(composer2, iIntValue);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(459329349);
                                strStringResource = StringResources_androidKt.stringResource(iIntValue, new Object[]{Integer.valueOf((int) l.longValue())}, composer2);
                                composer2.endReplaceGroup();
                            }
                            String str4 = strStringResource;
                            composer2.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier;
                            TextKt.m310TextNvy7gAk(str4, m2569hideTextIfDoesNotFit10urn00(modifier2, str4, textStyle, textMeasurerRememberTextMeasurer, fDimensionResource, f, f2), jColor, 0L, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composer2, 0, 3072, 122872);
                            composer2 = composer2;
                            composer2.endReplaceGroup();
                        }
                        composer2.endReplaceGroup();
                    }
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ChipContentKt$$ExternalSyntheticLambda0 chipContentKt$$ExternalSyntheticLambda0 = new ChipContentKt$$ExternalSyntheticLambda0();
            chipContentKt$$ExternalSyntheticLambda0.f$0 = content;
            chipContentKt$$ExternalSyntheticLambda0.f$1 = chipIcon;
            chipContentKt$$ExternalSyntheticLambda0.f$2 = colorsModel;
            chipContentKt$$ExternalSyntheticLambda0.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(chipContentKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: hideTextIfDoesNotFit-10urn00, reason: not valid java name */
    public static final Modifier m2569hideTextIfDoesNotFit10urn00(Modifier modifier, String str, TextStyle textStyle, TextMeasurer textMeasurer, float f, float f2, float f3) {
        HideTextIfDoesNotFitElement hideTextIfDoesNotFitElement = new HideTextIfDoesNotFitElement();
        hideTextIfDoesNotFitElement.text = str;
        hideTextIfDoesNotFitElement.textStyle = textStyle;
        hideTextIfDoesNotFitElement.textMeasurer = textMeasurer;
        hideTextIfDoesNotFitElement.maxTextWidth = f;
        hideTextIfDoesNotFitElement.startPadding = f2;
        hideTextIfDoesNotFitElement.endPadding = f3;
        VarHandle.storeStoreFence();
        return modifier.then(hideTextIfDoesNotFitElement);
    }
}
