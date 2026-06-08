package com.android.systemui.statusbar.domain.interactor;

import com.android.app.displaylib.PerDisplayInstanceProvider;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconRefreshPerDisplayInstanceProvider implements PerDisplayInstanceProvider {
    public PerDisplayRepository displayComponent;

    @Override // com.android.app.displaylib.PerDisplayInstanceProvider
    public final Object createInstance(int i) {
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displayComponent.get(i);
        if (referenceSysUIDisplaySubcomponent != null) {
            return referenceSysUIDisplaySubcomponent.getStatusBarIconRefreshInteractor();
        }
        return null;
    }
}
