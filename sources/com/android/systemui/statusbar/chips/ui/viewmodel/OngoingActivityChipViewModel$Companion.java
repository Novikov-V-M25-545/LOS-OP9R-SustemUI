package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingActivityChipViewModel$Companion {
    public static final /* synthetic */ OngoingActivityChipViewModel$Companion $$INSTANCE = null;

    public static OngoingActivityChipModel.ClickBehavior createNotificationToggleClickBehavior(CoroutineScope coroutineScope, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, Logger logger, String str, boolean z) {
        OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4();
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$0 = logger;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$1 = coroutineScope;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$2 = str;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$3 = statusBarNotificationChipsInteractor;
        VarHandle.storeStoreFence();
        if (z) {
            OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1(0);
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1.f$0 = ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4;
            VarHandle.storeStoreFence();
            OngoingActivityChipModel.ClickBehavior.HideHeadsUpNotification hideHeadsUpNotification = new OngoingActivityChipModel.ClickBehavior.HideHeadsUpNotification();
            hideHeadsUpNotification.onClick = ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            return hideHeadsUpNotification;
        }
        OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda12 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda1(1);
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda12.f$0 = ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        OngoingActivityChipModel.ClickBehavior.ShowHeadsUpNotification showHeadsUpNotification = new OngoingActivityChipModel.ClickBehavior.ShowHeadsUpNotification();
        showHeadsUpNotification.onClick = ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda12;
        VarHandle.storeStoreFence();
        return showHeadsUpNotification;
    }
}
