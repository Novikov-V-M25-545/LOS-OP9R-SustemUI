package com.android.wm.shell.dagger;

import android.content.Context;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda1;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppToWebEducationDatastoreRepositoryFactory implements Provider {
    public static AppToWebEducationDatastoreRepository provideAppToWebEducationDatastoreRepository(Context context) {
        AppToWebEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer appToWebEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer = AppToWebEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda0());
        AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda1 appToWebEducationDatastoreRepository$$ExternalSyntheticLambda1 = new AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda1();
        appToWebEducationDatastoreRepository$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        return new AppToWebEducationDatastoreRepository(DataStoreFactory.create$default(appToWebEducationDatastoreRepository$Companion$WindowingEducationProtoSerializer, replaceFileCorruptionHandler, null, appToWebEducationDatastoreRepository$$ExternalSyntheticLambda1, 12));
    }
}
