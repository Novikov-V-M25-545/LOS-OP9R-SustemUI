package com.android.systemui.ambient.touch.scrim;

import android.os.PowerManager;
import android.os.SystemClock;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.unfold.util.CallbackController;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerlessScrimController implements ScrimController, CallbackController {
    public HashSet mCallbacks;
    public Executor mExecutor;
    public PowerManager mPowerManager;

    @Override // com.android.systemui.ambient.touch.scrim.ScrimController
    public final void expand(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        if (shadeExpansionChangeEvent.expanded) {
            this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 4, "com.android.systemui:SwipeUp");
            Executor executor = this.mExecutor;
            BouncerlessScrimController$$ExternalSyntheticLambda0 bouncerlessScrimController$$ExternalSyntheticLambda0 = new BouncerlessScrimController$$ExternalSyntheticLambda0();
            bouncerlessScrimController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(bouncerlessScrimController$$ExternalSyntheticLambda0);
            return;
        }
        Executor executor2 = this.mExecutor;
        BouncerlessScrimController$$ExternalSyntheticLambda2 bouncerlessScrimController$$ExternalSyntheticLambda2 = new BouncerlessScrimController$$ExternalSyntheticLambda2(2);
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$0 = this;
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$1 = shadeExpansionChangeEvent;
        VarHandle.storeStoreFence();
        executor2.execute(bouncerlessScrimController$$ExternalSyntheticLambda2);
    }
}
