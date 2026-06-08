package com.android.systemui.display;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DisplayModule_Companion_DisplayStateInteractorFactory implements Provider {
    public static DisplayStateInteractor displayStateInteractor(PerDisplayRepository perDisplayRepository) {
        Object obj = perDisplayRepository.get(0);
        obj.getClass();
        DisplayStateInteractor displayStateInteractor = ((ReferenceSysUIDisplaySubcomponent) obj).getDisplayStateInteractor();
        displayStateInteractor.getClass();
        return displayStateInteractor;
    }
}
