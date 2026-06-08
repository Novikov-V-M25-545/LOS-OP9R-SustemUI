package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                DialogCuj dialogCuj = CastToOtherDeviceChipViewModel.DIALOG_CUJ;
                return "Stop casting requested from dialog (router)";
            case 1:
                DialogCuj dialogCuj2 = CastToOtherDeviceChipViewModel.DIALOG_CUJ;
                return "Stop casting requested from dialog (projection)";
            default:
                return TraceContextElement$$ExternalSyntheticOutline0.m("projectionChip=", logMessage.getStr1(), " > routerChip=", logMessage.getStr2());
        }
    }
}
