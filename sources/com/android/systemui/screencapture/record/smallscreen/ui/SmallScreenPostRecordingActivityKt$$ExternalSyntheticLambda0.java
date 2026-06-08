package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ PostRecordingViewModel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PostRecordingViewModel postRecordingViewModel = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.PostRecordButton.<anonymous> (SmallScreenPostRecordingActivity.kt:280)");
            }
            Icon icon = (Icon) LoadIconKt.loadIcon(postRecordingViewModel, i, null, composer, 384).getValue();
            Modifier.Companion companion = Modifier.Companion;
            LoadingIconKt.m2543LoadingIconFNF3uiM(icon, SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(20)), 0L, composer, 48, 4);
            SpacerKt.Spacer(SizeKt.m144width3ABfNKs(companion, Dp.m739constructorimpl(8)), composer, 6);
            String strStringResource = StringResources_androidKt.stringResource(composer, i2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.labelLarge, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
