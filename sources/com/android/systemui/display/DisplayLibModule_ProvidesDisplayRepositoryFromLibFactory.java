package com.android.systemui.display;

import com.android.app.displaylib.DaggerDisplayLibComponent$DisplayLibComponentImpl;
import com.android.app.displaylib.DisplayRepository;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DisplayLibModule_ProvidesDisplayRepositoryFromLibFactory implements Provider {
    public static DisplayRepository providesDisplayRepositoryFromLib(DaggerDisplayLibComponent$DisplayLibComponentImpl daggerDisplayLibComponent$DisplayLibComponentImpl) {
        DisplayRepository displayRepository = (DisplayRepository) daggerDisplayLibComponent$DisplayLibComponentImpl.displayRepositoryImplProvider.get();
        displayRepository.getClass();
        return displayRepository;
    }
}
