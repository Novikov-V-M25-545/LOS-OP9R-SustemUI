package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor;
import com.android.systemui.statusbar.policy.CastDevice;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class CastToOtherDeviceChipViewModel$createGenericCastToOtherDeviceDialogDelegate$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel = (CastToOtherDeviceChipViewModel) this.receiver;
        LogBuffer logBuffer = castToOtherDeviceChipViewModel.logger;
        logBuffer.commit(logBuffer.obtain(CastToOtherDeviceChipViewModel.TAG, LogLevel.INFO, new CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2(0), null));
        castToOtherDeviceChipViewModel.hideChipDuringDialogTransitionHelper.onActivityStoppedFromDialog();
        MediaRouterChipInteractor mediaRouterChipInteractor = castToOtherDeviceChipViewModel.mediaRouterChipInteractor;
        CastDevice castDevice = (CastDevice) mediaRouterChipInteractor.activeCastDevice.$$delegate_0.getValue();
        if (castDevice != null) {
            mediaRouterChipInteractor.mediaRouterRepository.castController.stopCasting(castDevice, 4);
        }
        return Unit.INSTANCE;
    }
}
