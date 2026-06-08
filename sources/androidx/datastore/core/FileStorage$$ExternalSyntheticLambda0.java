package androidx.datastore.core;

import java.io.File;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FileStorage$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((File) obj).getCanonicalFile().getAbsolutePath();
        SingleProcessCoordinator singleProcessCoordinator = new SingleProcessCoordinator();
        singleProcessCoordinator.mutex = MutexKt.Mutex(false);
        singleProcessCoordinator.version = new AtomicInt();
        singleProcessCoordinator.updateNotifications = FlowKt.flow(new SingleProcessCoordinator$updateNotifications$1(2, null));
        VarHandle.storeStoreFence();
        return singleProcessCoordinator;
    }
}
