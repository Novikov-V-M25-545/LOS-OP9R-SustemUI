package com.android.wm.shell.desktopmode;

import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.SparseArray;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.common.WorkSerializer;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepository$SingleDesktopData$deskByDisplayId$1;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopUserRepositories$desktopRepoByUserId$1 extends SparseArray {
    public final /* synthetic */ DesktopConfig $desktopConfig;
    public final /* synthetic */ DesktopUserRepositories this$0;

    public DesktopUserRepositories$desktopRepoByUserId$1(DesktopUserRepositories desktopUserRepositories, DesktopConfig desktopConfig) {
        this.this$0 = desktopUserRepositories;
        this.$desktopConfig = desktopConfig;
    }

    public final DesktopRepository getOrCreate(int i) {
        DesktopRepository.MultiDesktopData multiDesktopData;
        DesktopRepository desktopRepository = (DesktopRepository) get(i);
        if (desktopRepository == null) {
            DesktopUserRepositories desktopUserRepositories = this.this$0;
            DesktopPersistentRepository desktopPersistentRepository = desktopUserRepositories.persistentRepository;
            CoroutineScope coroutineScope = desktopUserRepositories.mainCoroutineScope;
            DesktopConfig desktopConfig = this.$desktopConfig;
            desktopRepository = new DesktopRepository();
            desktopRepository.persistentRepository = desktopPersistentRepository;
            desktopRepository.mainCoroutineScope = coroutineScope;
            desktopRepository.userId = i;
            desktopRepository.desktopConfig = desktopConfig;
            desktopRepository.deskChangeListeners = new ArrayMap();
            desktopRepository.activeTasksListeners = new ArraySet();
            desktopRepository.visibleTasksListeners = new ArrayMap();
            desktopRepository.persistentUpdateQueue = new WorkSerializer(coroutineScope);
            desktopRepository.desktopExclusionRegions = new SparseArray();
            desktopRepository.boundsBeforeMaximizeByTaskId = new SparseArray();
            desktopRepository.boundsBeforeMinimizeByTaskId = new SparseArray();
            desktopRepository.boundsBeforeFullImmersiveByTaskId = new SparseArray();
            desktopRepository.preservedDisplaysByUniqueId = new ArrayMap();
            if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                multiDesktopData = new DesktopRepository.MultiDesktopData(0);
                multiDesktopData.desktopDisplays = new SparseArray();
                VarHandle.storeStoreFence();
            } else {
                multiDesktopData = new DesktopRepository.MultiDesktopData(1);
                multiDesktopData.desktopDisplays = new DesktopRepository$SingleDesktopData$deskByDisplayId$1();
                VarHandle.storeStoreFence();
            }
            desktopRepository.desktopData = multiDesktopData;
            VarHandle.storeStoreFence();
            set(i, desktopRepository);
        }
        return desktopRepository;
    }
}
