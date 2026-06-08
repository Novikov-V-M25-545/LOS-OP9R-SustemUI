package com.android.wm.shell.dagger;

import android.content.Context;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda1;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppHandleEducationDatastoreRepositoryFactory implements Provider {
    public static AppHandleEducationDatastoreRepository provideAppHandleEducationDatastoreRepository(Context context) {
        AppHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer appHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer = AppHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda0());
        AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda1 appHandleEducationDatastoreRepository$$ExternalSyntheticLambda1 = new AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda1();
        appHandleEducationDatastoreRepository$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        return new AppHandleEducationDatastoreRepository(DataStoreFactory.create$default(appHandleEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer, replaceFileCorruptionHandler, null, appHandleEducationDatastoreRepository$$ExternalSyntheticLambda1, 12));
    }
}
