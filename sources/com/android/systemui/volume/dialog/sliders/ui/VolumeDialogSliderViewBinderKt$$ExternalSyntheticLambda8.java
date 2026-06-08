package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda8 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogSliderStateModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        int i = this.$r8$classId;
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (i) {
            case 0:
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlider.<anonymous>.<anonymous>.<anonymous> (VolumeDialogSliderViewBinder.kt:152)");
                    }
                    IconKt.Icon(volumeDialogSliderStateModel.icon, SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(20)), composer, 432);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlider.<anonymous>.<anonymous>.<anonymous> (VolumeDialogSliderViewBinder.kt:164)");
                    }
                    IconKt.Icon(volumeDialogSliderStateModel.icon, SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(20)), composer, 432);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
