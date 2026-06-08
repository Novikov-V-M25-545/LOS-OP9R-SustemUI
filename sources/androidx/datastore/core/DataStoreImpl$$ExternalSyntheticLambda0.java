package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DataStoreImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DataStoreImpl f$0;

    public /* synthetic */ DataStoreImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        int i = this.$r8$classId;
        DataStoreImpl dataStoreImpl = this.f$0;
        switch (i) {
            case 0:
                FileStorage fileStorage = dataStoreImpl.storage;
                File canonicalFile = ((File) fileStorage.produceFile.invoke()).getCanonicalFile();
                synchronized (FileStorage.activeFilesLock) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    Set set = FileStorage.activeFiles;
                    if (set.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    set.add(absolutePath);
                }
                Serializer serializer = fileStorage.serializer;
                SingleProcessCoordinator singleProcessCoordinator = (SingleProcessCoordinator) fileStorage.coordinatorProducer.invoke(canonicalFile);
                FileStorage$$ExternalSyntheticLambda1 fileStorage$$ExternalSyntheticLambda1 = new FileStorage$$ExternalSyntheticLambda1();
                fileStorage$$ExternalSyntheticLambda1.f$0 = canonicalFile;
                VarHandle.storeStoreFence();
                FileStorageConnection fileStorageConnection = new FileStorageConnection();
                fileStorageConnection.file = canonicalFile;
                fileStorageConnection.serializer = serializer;
                fileStorageConnection.coordinator = singleProcessCoordinator;
                fileStorageConnection.onClose = fileStorage$$ExternalSyntheticLambda1;
                fileStorageConnection.closed = new AtomicBoolean(false);
                fileStorageConnection.transactionMutex = MutexKt.Mutex(false);
                VarHandle.storeStoreFence();
                return fileStorageConnection;
            default:
                return ((FileStorageConnection) dataStoreImpl.storageConnectionDelegate.getValue()).coordinator;
        }
    }
}
