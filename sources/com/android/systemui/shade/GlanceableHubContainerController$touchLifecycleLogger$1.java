package com.android.systemui.shade;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GlanceableHubContainerController$touchLifecycleLogger$1 implements LifecycleEventObserver {
    public /* synthetic */ GlanceableHubContainerController this$0;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        GlanceableHubContainerController glanceableHubContainerController = this.this$0;
        Logger logger = glanceableHubContainerController.logger;
        GlanceableHubContainerController$$ExternalSyntheticLambda0 glanceableHubContainerController$$ExternalSyntheticLambda0 = new GlanceableHubContainerController$$ExternalSyntheticLambda0(5);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, glanceableHubContainerController$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(event.toString());
        logMessageObtain.setBool1(glanceableHubContainerController.hubShowing);
        logMessageObtain.setBool2(glanceableHubContainerController.shadeShowingAndConsumingTouches);
        logMessageObtain.setBool3(glanceableHubContainerController.anyBouncerShowing);
        logMessageObtain.setBool4(glanceableHubContainerController.inEditModeTransition);
        logger.getBuffer().commit(logMessageObtain);
    }
}
