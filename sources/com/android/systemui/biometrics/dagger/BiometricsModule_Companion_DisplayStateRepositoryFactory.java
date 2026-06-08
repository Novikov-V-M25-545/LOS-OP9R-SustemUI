package com.android.systemui.biometrics.dagger;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayStateRepository;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricsModule_Companion_DisplayStateRepositoryFactory implements Provider {
    public static DisplayStateRepository displayStateRepository(PerDisplayRepository perDisplayRepository) {
        Object obj = perDisplayRepository.get(0);
        obj.getClass();
        DisplayStateRepository displayStateRepository = ((ReferenceSysUIDisplaySubcomponent) obj).getDisplayStateRepository();
        displayStateRepository.getClass();
        return displayStateRepository;
    }
}
