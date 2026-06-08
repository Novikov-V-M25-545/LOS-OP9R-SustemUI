package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.ComposerKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotStateObserver$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SnapshotStateObserver f$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Collection collectionPlus;
        SnapshotStateObserver snapshotStateObserver = this.f$0;
        Collection collection = (Set) obj;
        do {
            obj3 = snapshotStateObserver.pendingChanges.get();
            if (obj3 == null) {
                collectionPlus = collection;
            } else if (obj3 instanceof Set) {
                collectionPlus = Arrays.asList(obj3, collection);
            } else {
                if (!(obj3 instanceof List)) {
                    ComposerKt.composeRuntimeError("Unexpected notification");
                    throw new KotlinNothingValueException();
                }
                collectionPlus = CollectionsKt.plus((Iterable) Collections.singletonList(collection), (Collection) obj3);
            }
        } while (!snapshotStateObserver.pendingChanges.compareAndSet(obj3, collectionPlus));
        if (snapshotStateObserver.drainChanges()) {
            Function1 function1 = snapshotStateObserver.onChangedExecutor;
            SnapshotStateObserver$$ExternalSyntheticLambda2 snapshotStateObserver$$ExternalSyntheticLambda2 = new SnapshotStateObserver$$ExternalSyntheticLambda2();
            snapshotStateObserver$$ExternalSyntheticLambda2.f$0 = snapshotStateObserver;
            VarHandle.storeStoreFence();
            function1.invoke(snapshotStateObserver$$ExternalSyntheticLambda2);
        }
        return Unit.INSTANCE;
    }
}
