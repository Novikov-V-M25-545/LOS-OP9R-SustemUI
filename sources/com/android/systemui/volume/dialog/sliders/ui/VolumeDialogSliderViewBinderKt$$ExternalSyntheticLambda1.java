package com.android.systemui.volume.dialog.sliders.ui;

import android.os.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatRange;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ VolumeDialogOverscrollViewModel f$0;
    public /* synthetic */ VolumeDialogSliderStateModel f$1;
    public /* synthetic */ VolumeDialogSliderViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel = this.f$0;
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = this.f$1;
        VolumeDialogSliderViewModel volumeDialogSliderViewModel = this.f$2;
        float fFloatValue = ((Float) obj).floatValue();
        ClosedFloatRange closedFloatRange = volumeDialogSliderStateModel.valueRange;
        float f = closedFloatRange._start;
        float f2 = closedFloatRange._endInclusive;
        StateFlowImpl stateFlowImpl = volumeDialogOverscrollViewModel.sliderValue;
        VolumeDialogOverscrollViewModel.Slider slider = new VolumeDialogOverscrollViewModel.Slider();
        slider.value = fFloatValue;
        slider.min = f;
        slider.max = f2;
        VarHandle.storeStoreFence();
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, slider);
        volumeDialogSliderViewModel.visibilityInteractor.resetDismissTimeout();
        StateFlowImpl stateFlowImpl2 = volumeDialogSliderViewModel.userVolumeUpdates;
        ((SystemClockImpl) volumeDialogSliderViewModel.systemClock).getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        VolumeDialogSliderViewModel.VolumeUpdate volumeUpdate = new VolumeDialogSliderViewModel.VolumeUpdate();
        volumeUpdate.volume = fFloatValue;
        volumeUpdate.timestampMillis = jUptimeMillis;
        VarHandle.storeStoreFence();
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, volumeUpdate);
        return Unit.INSTANCE;
    }
}
