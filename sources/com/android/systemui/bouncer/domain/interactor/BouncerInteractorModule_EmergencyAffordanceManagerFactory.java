package com.android.systemui.bouncer.domain.interactor;

import android.content.Context;
import com.android.internal.util.EmergencyAffordanceManager;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BouncerInteractorModule_EmergencyAffordanceManagerFactory implements Provider {
    public static EmergencyAffordanceManager emergencyAffordanceManager(Context context) {
        return new EmergencyAffordanceManager(context);
    }
}
