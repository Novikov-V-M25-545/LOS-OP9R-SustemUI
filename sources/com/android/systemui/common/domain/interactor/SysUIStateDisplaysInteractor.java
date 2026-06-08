package com.android.systemui.common.domain.interactor;

import android.view.Display;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.model.StateChange;
import com.android.systemui.model.SysUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SysUIStateDisplaysInteractor {
    public final DisplayRepositoryImpl displayRepository;
    public final PerDisplayRepository sysUIStateRepository;

    public SysUIStateDisplaysInteractor(PerDisplayRepository perDisplayRepository, DisplayRepositoryImpl displayRepositoryImpl) {
        this.sysUIStateRepository = perDisplayRepository;
        this.displayRepository = displayRepositoryImpl;
    }

    public final void setFlagsExclusivelyToDisplays(Set set, StateChange stateChange) {
        Iterable iterable = (Iterable) this.displayRepository.displayRepositoryFromLib.getDisplays().getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            SysUiState sysUiState = (SysUiState) this.sysUIStateRepository.get(((Display) it.next()).getDisplayId());
            if (sysUiState != null) {
                arrayList.add(sysUiState);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            SysUiState sysUiState2 = (SysUiState) obj;
            if (set.contains(Integer.valueOf(sysUiState2.getDisplayId()))) {
                long j = stateChange.flagsToSet | stateChange.flagsToClear;
                while (j != 0) {
                    long j2 = (-j) & j;
                    sysUiState2.setFlag(j2, (stateChange.flagsToSet & j2) != 0);
                    j -= j2;
                }
            } else {
                long j3 = stateChange.flagsToSet | stateChange.flagsToClear;
                while (j3 != 0) {
                    long j4 = (-j3) & j3;
                    sysUiState2.setFlag(j4, false);
                    j3 -= j4;
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((SysUiState) obj2).commitUpdate();
        }
    }
}
