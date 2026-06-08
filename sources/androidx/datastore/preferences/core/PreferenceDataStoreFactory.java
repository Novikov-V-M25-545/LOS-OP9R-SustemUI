package androidx.datastore.preferences.core;

import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.FileStorage;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDataStoreFactory {
    public static final PreferenceDataStoreFactory INSTANCE = null;

    public static PreferenceDataStore create$default(ReplaceFileCorruptionHandler replaceFileCorruptionHandler, CoroutineScope coroutineScope, Function0 function0) {
        EmptyList emptyList = EmptyList.INSTANCE;
        PreferenceDataStoreFactory$$ExternalSyntheticLambda0 preferenceDataStoreFactory$$ExternalSyntheticLambda0 = new PreferenceDataStoreFactory$$ExternalSyntheticLambda0();
        preferenceDataStoreFactory$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        return new PreferenceDataStore(new PreferenceDataStore(DataStoreFactory.create(new FileStorage(PreferencesFileSerializer.INSTANCE, preferenceDataStoreFactory$$ExternalSyntheticLambda0), replaceFileCorruptionHandler, emptyList, coroutineScope)));
    }
}
