package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import dagger.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeInteractor {
    public final KeyguardRepositoryImpl keyguardRepository;
    public final PowerRepositoryImpl powerRepository;

    public DozeInteractor(KeyguardRepositoryImpl keyguardRepositoryImpl, PowerRepositoryImpl powerRepositoryImpl, Lazy lazy) {
        this.keyguardRepository = keyguardRepositoryImpl;
        this.powerRepository = powerRepositoryImpl;
    }
}
