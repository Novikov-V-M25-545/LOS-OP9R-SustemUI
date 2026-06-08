package com.android.wm.shell.desktopmode.education.data;

import androidx.datastore.core.DataStore;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleEducationDatastoreRepository {
    public final DataStore dataStore;
    public final FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 dataStoreFlow;

    public AppHandleEducationDatastoreRepository(DataStore dataStore) {
        this.dataStore = dataStore;
        this.dataStoreFlow = FlowKt.m2681catch(dataStore.getData(), new AppHandleEducationDatastoreRepository$dataStoreFlow$1(3, null));
    }
}
