package com.android.systemui.statusbar.phone;

import android.os.SystemClock;
import android.view.KeyEvent;
import com.android.systemui.doze.DozeReceiver;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.util.time.impl.SystemClockImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DozeServiceHost$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DozeServiceHost f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DozeServiceHost dozeServiceHost = this.f$0;
        KeyguardRepositoryImpl keyguardRepositoryImpl = dozeServiceHost.mDozeInteractor.keyguardRepository;
        StateFlowImpl stateFlowImpl = keyguardRepositoryImpl._dozeTimeTick;
        ((SystemClockImpl) keyguardRepositoryImpl.systemClock).getClass();
        Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, lValueOf);
        dozeServiceHost.mAuthController.dozeTimeTick();
        KeyEvent.Callback callback = dozeServiceHost.mAmbientIndicationContainer;
        if (callback instanceof DozeReceiver) {
            ((DozeReceiver) callback).dozeTimeTick();
        }
        return Unit.INSTANCE;
    }
}
