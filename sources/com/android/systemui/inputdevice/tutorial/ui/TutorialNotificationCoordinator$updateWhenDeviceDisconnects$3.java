package com.android.systemui.inputdevice.tutorial.ui;

import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import com.android.systemui.settings.UserTrackerImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialNotificationCoordinator$updateWhenDeviceDisconnects$3 implements FlowCollector {
    public /* synthetic */ TutorialNotificationCoordinator this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        TutorialSchedulerInteractor.TutorialType tutorialType = (TutorialSchedulerInteractor.TutorialType) obj;
        TutorialNotificationCoordinator tutorialNotificationCoordinator = this.this$0;
        if (tutorialType == TutorialSchedulerInteractor.TutorialType.NONE) {
            tutorialNotificationCoordinator.notificationManager.cancelAsUser("TutorialSchedulerInteractor", 5566, ((UserTrackerImpl) tutorialNotificationCoordinator.userTracker).getUserHandle());
        } else {
            TutorialNotificationCoordinator.access$showNotification(tutorialNotificationCoordinator, tutorialType);
        }
        return Unit.INSTANCE;
    }
}
