package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.PrimaryButtonKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0 implements Function4 {
    public /* synthetic */ DrawableLoaderViewModel f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Composer composer = (Composer) obj3;
        ((Integer) obj4).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.ToolbarPrimaryButton.<anonymous> (SmallScreenCaptureRecordContent.kt:265)");
        }
        if (zBooleanValue) {
            composer.startReplaceGroup(-997480065);
            String strStringResource = StringResources_androidKt.stringResource(composer, R.string.screenrecord_stop_label);
            Icon.Loaded loaded = (Icon.Loaded) LoadIconKt.loadIcon(drawableLoaderViewModel, R.drawable.ic_stop, null, composer, 384).getValue();
            PaddingValuesImpl paddingValuesImplM122PaddingValuesYgX7TsA$default = PaddingKt.m122PaddingValuesYgX7TsA$default(Dp.m739constructorimpl(14), 2);
            float fM739constructorimpl = Dp.m739constructorimpl(4);
            float f = ButtonDefaults.SmallStartPadding;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composer.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.error;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composer.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            PrimaryButtonKt.m2544PrimaryButton0vH8DBg(strStringResource, function0, modifier, false, loaded, paddingValuesImplM122PaddingValuesYgX7TsA$default, fM739constructorimpl, ButtonDefaults.m249buttonColorsro_MJ88(j, colorScheme2.onError, composer, 12), composer, 1769472, 8);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-996660890);
            String strStringResource2 = StringResources_androidKt.stringResource(composer, R.string.screen_capture_toolbar_record_button);
            Icon.Loaded loaded2 = (Icon.Loaded) LoadIconKt.loadIcon(drawableLoaderViewModel, R.drawable.ic_screenrecord, null, composer, 384).getValue();
            PaddingValuesImpl paddingValuesImplM122PaddingValuesYgX7TsA$default2 = PaddingKt.m122PaddingValuesYgX7TsA$default(Dp.m739constructorimpl(14), 2);
            float fM739constructorimpl2 = Dp.m739constructorimpl(4);
            float f2 = ButtonDefaults.SmallStartPadding;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme3 = (ColorScheme) composer.consume(staticProvidableCompositionLocal2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j2 = colorScheme3.primary;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme4 = (ColorScheme) composer.consume(staticProvidableCompositionLocal2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            PrimaryButtonKt.m2544PrimaryButton0vH8DBg(strStringResource2, function0, modifier, false, loaded2, paddingValuesImplM122PaddingValuesYgX7TsA$default2, fM739constructorimpl2, ButtonDefaults.m249buttonColorsro_MJ88(j2, colorScheme4.onPrimary, composer, 12), composer, 1769472, 8);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
