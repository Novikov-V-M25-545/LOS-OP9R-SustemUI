package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1 implements Runnable {
    public /* synthetic */ KeyguardBlueprintRepository this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.f35assert.getClass();
        Assert.isMainThread();
        KeyguardBlueprintRepository keyguardBlueprintRepository = this.this$0;
        IntraBlueprintTransition.Config config = keyguardBlueprintRepository.targetTransitionConfig;
        if (config != null && !keyguardBlueprintRepository.refreshTransition.tryEmit(config)) {
            Logger logger = keyguardBlueprintRepository.logger;
            KeyguardBlueprintRepository$$ExternalSyntheticLambda0 keyguardBlueprintRepository$$ExternalSyntheticLambda0 = new KeyguardBlueprintRepository$$ExternalSyntheticLambda0(2);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, keyguardBlueprintRepository$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(String.valueOf(config));
            logger.getBuffer().commit(logMessageObtain);
        }
        this.this$0.targetTransitionConfig = null;
    }
}
