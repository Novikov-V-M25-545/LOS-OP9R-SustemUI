package com.android.systemui.statusbar.phone.data.repository;

import android.util.Log;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.statusbar.phone.DarkIconDispatcherImpl;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DarkIconRepositoryImpl {
    public final PerDisplayRepository displaySubComponentRepository;

    public DarkIconRepositoryImpl(PerDisplayRepository perDisplayRepository) {
        this.displaySubComponentRepository = perDisplayRepository;
    }

    public final StateFlow darkState(int i) {
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displaySubComponentRepository.get(i);
        if (referenceSysUIDisplaySubcomponent != null) {
            return new ReadonlyStateFlow(((DarkIconDispatcherImpl) referenceSysUIDisplaySubcomponent.getSysuiDarkIconDispatcher()).mDarkChangeFlow);
        }
        Log.e("DarkIconRepositoryImpl", "DarkIconDispatcher for display " + i + " is null. Returning flow of DarkChange.EMPTY");
        return StateFlowKt.MutableStateFlow(SysuiDarkIconDispatcher.DarkChange.EMPTY);
    }
}
