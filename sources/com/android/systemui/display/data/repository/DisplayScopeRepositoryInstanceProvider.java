package com.android.systemui.display.data.repository;

import com.android.app.displaylib.PerDisplayInstanceProvider;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayScopeRepositoryInstanceProvider implements PerDisplayInstanceProvider {
    public final CoroutineScope backgroundApplicationScope;
    public final PerDisplayRepository displayComponentRepository;

    public DisplayScopeRepositoryInstanceProvider(CoroutineScope coroutineScope, PerDisplayRepository perDisplayRepository) {
        this.backgroundApplicationScope = coroutineScope;
        this.displayComponentRepository = perDisplayRepository;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProvider
    public final Object createInstance(int i) {
        if (i == 0) {
            return this.backgroundApplicationScope;
        }
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displayComponentRepository.get(i);
        if (referenceSysUIDisplaySubcomponent != null) {
            return referenceSysUIDisplaySubcomponent.getDisplayCoroutineScope();
        }
        return null;
    }
}
