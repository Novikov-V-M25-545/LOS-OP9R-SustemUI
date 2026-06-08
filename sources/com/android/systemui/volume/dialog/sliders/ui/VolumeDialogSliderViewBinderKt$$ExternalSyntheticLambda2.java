package com.android.systemui.volume.dialog.sliders.ui;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger$$ExternalSyntheticLambda0;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ VolumeDialogSliderViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VolumeDialogSliderViewModel volumeDialogSliderViewModel = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        VolumeDialogLogger volumeDialogLogger = volumeDialogSliderViewModel.logger;
        int iRoundToInt = MathKt.roundToInt(fFloatValue);
        int audioStream = volumeDialogSliderViewModel.sliderType.getAudioStream();
        LogBuffer logBuffer = volumeDialogLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SysUI_VolumeDialog", LogLevel.DEBUG, new VolumeDialogLogger$$ExternalSyntheticLambda0(9), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = iRoundToInt;
        logMessageImpl.int2 = audioStream;
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
