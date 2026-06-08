package androidx.datastore.core;

import androidx.datastore.core.DataStoreImpl;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DataStoreFactory {
    public static final DataStoreFactory INSTANCE = null;

    public static DataStoreImpl create(FileStorage fileStorage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, CoroutineScope coroutineScope) {
        List listSingletonList = Collections.singletonList(new DataMigrationInitializer$Companion$getInitializer$1(list, null));
        DataStoreImpl dataStoreImpl = new DataStoreImpl();
        dataStoreImpl.storage = fileStorage;
        dataStoreImpl.corruptionHandler = replaceFileCorruptionHandler;
        dataStoreImpl.scope = coroutineScope;
        dataStoreImpl.data = FlowKt.flow(new DataStoreImpl$data$1(dataStoreImpl, null));
        dataStoreImpl.collectorMutex = MutexKt.Mutex(false);
        DataStoreInMemoryCache dataStoreInMemoryCache = new DataStoreInMemoryCache();
        dataStoreInMemoryCache.cachedValue = StateFlowKt.MutableStateFlow(UnInitialized.INSTANCE);
        VarHandle.storeStoreFence();
        dataStoreImpl.inMemoryCache = dataStoreInMemoryCache;
        DataStoreImpl.InitDataStore initDataStore = new DataStoreImpl.InitDataStore();
        initDataStore.this$0 = dataStoreImpl;
        initDataStore.runMutex = MutexKt.Mutex(false);
        initDataStore.didRun = CompletableDeferredKt.CompletableDeferred$default();
        initDataStore.initTasks = CollectionsKt.toList(listSingletonList);
        VarHandle.storeStoreFence();
        dataStoreImpl.readAndInit = initDataStore;
        DataStoreImpl$$ExternalSyntheticLambda0 dataStoreImpl$$ExternalSyntheticLambda0 = new DataStoreImpl$$ExternalSyntheticLambda0(0);
        dataStoreImpl$$ExternalSyntheticLambda0.f$0 = dataStoreImpl;
        VarHandle.storeStoreFence();
        dataStoreImpl.storageConnectionDelegate = LazyKt__LazyJVMKt.lazy(dataStoreImpl$$ExternalSyntheticLambda0);
        DataStoreImpl$$ExternalSyntheticLambda0 dataStoreImpl$$ExternalSyntheticLambda02 = new DataStoreImpl$$ExternalSyntheticLambda0(1);
        dataStoreImpl$$ExternalSyntheticLambda02.f$0 = dataStoreImpl;
        VarHandle.storeStoreFence();
        dataStoreImpl.coordinator$delegate = LazyKt__LazyJVMKt.lazy(dataStoreImpl$$ExternalSyntheticLambda02);
        DataStoreImpl$$ExternalSyntheticLambda2 dataStoreImpl$$ExternalSyntheticLambda2 = new DataStoreImpl$$ExternalSyntheticLambda2();
        dataStoreImpl$$ExternalSyntheticLambda2.f$0 = dataStoreImpl;
        VarHandle.storeStoreFence();
        DataStoreImpl$$ExternalSyntheticLambda3 dataStoreImpl$$ExternalSyntheticLambda3 = new DataStoreImpl$$ExternalSyntheticLambda3();
        DataStoreImpl$writeActor$3 dataStoreImpl$writeActor$3 = new DataStoreImpl$writeActor$3(dataStoreImpl, null);
        SimpleActor simpleActor = new SimpleActor();
        simpleActor.scope = coroutineScope;
        simpleActor.consumeMessage = dataStoreImpl$writeActor$3;
        simpleActor.messageQueue = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
        simpleActor.remainingMessages = new AtomicInt();
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key.$$INSTANCE);
        if (job != null) {
            SimpleActor$$ExternalSyntheticLambda0 simpleActor$$ExternalSyntheticLambda0 = new SimpleActor$$ExternalSyntheticLambda0();
            simpleActor$$ExternalSyntheticLambda0.f$0 = dataStoreImpl$$ExternalSyntheticLambda2;
            simpleActor$$ExternalSyntheticLambda0.f$1 = simpleActor;
            simpleActor$$ExternalSyntheticLambda0.f$2 = dataStoreImpl$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            job.invokeOnCompletion(simpleActor$$ExternalSyntheticLambda0);
        }
        VarHandle.storeStoreFence();
        dataStoreImpl.writeActor = simpleActor;
        VarHandle.storeStoreFence();
        return dataStoreImpl;
    }

    public static DataStoreImpl create$default(Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, CoroutineScope coroutineScope, Function0 function0, int i) {
        EmptyList emptyList = EmptyList.INSTANCE;
        if ((i & 8) != 0) {
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            coroutineScope = CoroutineScopeKt.CoroutineScope(CoroutineContext.DefaultImpls.plus(DefaultIoScheduler.INSTANCE, SupervisorKt.SupervisorJob$default()));
        }
        return create(new FileStorage(serializer, function0), replaceFileCorruptionHandler, emptyList, coroutineScope);
    }
}
