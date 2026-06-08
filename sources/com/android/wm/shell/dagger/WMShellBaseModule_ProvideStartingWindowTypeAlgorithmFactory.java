package com.android.wm.shell.dagger;

import com.android.wm.shell.startingsurface.phone.PhoneStartingWindowTypeAlgorithm;
import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideStartingWindowTypeAlgorithmFactory implements Provider {
    public static PhoneStartingWindowTypeAlgorithm provideStartingWindowTypeAlgorithm(Optional optional) {
        PhoneStartingWindowTypeAlgorithm phoneStartingWindowTypeAlgorithm = optional.isPresent() ? (PhoneStartingWindowTypeAlgorithm) optional.get() : new PhoneStartingWindowTypeAlgorithm();
        phoneStartingWindowTypeAlgorithm.getClass();
        return phoneStartingWindowTypeAlgorithm;
    }
}
