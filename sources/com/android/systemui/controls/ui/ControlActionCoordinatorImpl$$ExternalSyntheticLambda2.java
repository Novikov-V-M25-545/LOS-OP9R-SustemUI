package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.service.controls.Control;
import android.service.controls.actions.CommandAction;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlActionCoordinatorImpl$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ ControlActionCoordinatorImpl f$1;
    public /* synthetic */ Control f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlViewHolder controlViewHolder = this.f$0;
        ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.f$1;
        Control control = this.f$2;
        String str = this.f$3;
        controlViewHolder.layout.performHapticFeedback(6);
        if (controlViewHolder.usePanel()) {
            PendingIntent appIntent = control.getAppIntent();
            DelayableExecutor delayableExecutor = controlActionCoordinatorImpl.bgExecutor;
            ControlActionCoordinatorImpl$showDetail$1 controlActionCoordinatorImpl$showDetail$1 = new ControlActionCoordinatorImpl$showDetail$1();
            controlActionCoordinatorImpl$showDetail$1.this$0 = controlActionCoordinatorImpl;
            controlActionCoordinatorImpl$showDetail$1.$pendingIntent = appIntent;
            controlActionCoordinatorImpl$showDetail$1.$cvh = controlViewHolder;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlActionCoordinatorImpl$showDetail$1);
        } else {
            controlViewHolder.action(new CommandAction(str));
        }
        return Unit.INSTANCE;
    }
}
