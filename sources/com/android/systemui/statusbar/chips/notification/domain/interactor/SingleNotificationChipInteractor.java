package com.android.systemui.statusbar.chips.notification.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl;
import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleNotificationChipInteractor {
    public final StateFlowImpl _notificationModel;
    public final long creationTime;
    public final String extraLogTag;
    public final String key;
    public final Logger logger;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 notificationChip;
    public final int uid;

    public SingleNotificationChipInteractor(ActiveNotificationModel activeNotificationModel, long j, ActivityManagerRepositoryImpl activityManagerRepositoryImpl, LogBuffer logBuffer) {
        this.creationTime = j;
        String str = activeNotificationModel.key;
        this.key = str;
        int i = activeNotificationModel.uid;
        this.uid = i;
        Logger logger = new Logger(logBuffer, StringsKt.padEnd$default(20, "Notif"));
        this.logger = logger;
        String strM = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(hashCode(), "SingleNotifChipInteractor[key=", str, "][id=", "]");
        this.extraLogTag = strM;
        if (activeNotificationModel.promotedContent == null) {
            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda0 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(0);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, singleNotificationChipInteractor$$ExternalSyntheticLambda0, null);
            ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain, strM, logger, logMessageObtain);
        }
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(activeNotificationModel);
        this._notificationModel = stateFlowImplMutableStateFlow;
        this.notificationChip = FlowKt.flowCombine(stateFlowImplMutableStateFlow, activityManagerRepositoryImpl.createAppVisibilityFlow(i, logger, strM), new SingleNotificationChipInteractor$notificationChip$1(this, null));
    }
}
