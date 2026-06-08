package com.android.systemui.inputdevice.tutorial.domain.interactor;

import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TutorialSchedulerInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TutorialSchedulerInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TutorialSchedulerInteractor tutorialSchedulerInteractor = this.f$0;
        TutorialSchedulerInteractor.TutorialCommand tutorialCommand = new TutorialSchedulerInteractor.TutorialCommand();
        tutorialCommand.this$0 = tutorialSchedulerInteractor;
        VarHandle.storeStoreFence();
        return tutorialCommand;
    }
}
