package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridState$prefetchScope$1 {
    public /* synthetic */ LazyGridState this$0;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List scheduleLinePrefetch(int i) {
        ArrayList arrayList = new ArrayList();
        LazyGridState lazyGridState = this.this$0;
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            LazyGridMeasureResult lazyGridMeasureResult = lazyGridState.hasLookaheadOccurred ? lazyGridState.approachLayoutInfo : (LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue();
            if (lazyGridMeasureResult != null) {
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = 1;
                List list = (List) lazyGridMeasureResult.prefetchInfoRetriever.invoke(Integer.valueOf(i));
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Pair pair = (Pair) list.get(i2);
                    LazyLayoutPrefetchState lazyLayoutPrefetchState = lazyGridState.prefetchState;
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    long j = ((Constraints) pair.getSecond()).value;
                    SaverKt.AnonymousClass1 anonymousClass1 = LazyGridState.Saver;
                    LazyGridState$prefetchScope$1$$ExternalSyntheticLambda0 lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0 = new LazyGridState$prefetchScope$1$$ExternalSyntheticLambda0();
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$0 = null;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$1 = ref$IntRef;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$2 = list;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$5 = lazyGridMeasureResult;
                    VarHandle.storeStoreFence();
                    arrayList.add(lazyLayoutPrefetchState.m167schedulePrecompositionAndPremeasure_EkL_Y$foundation(iIntValue, j, false, lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0));
                }
            }
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            return arrayList;
        } catch (Throwable th) {
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
