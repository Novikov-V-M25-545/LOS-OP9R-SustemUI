package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposerKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ RememberEventDispatcher f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RememberEventDispatcher rememberEventDispatcher = this.f$0;
        ((Integer) obj).getClass();
        if (obj2 instanceof ComposeNodeLifecycleCallback) {
            ComposeNodeLifecycleCallback composeNodeLifecycleCallback = (ComposeNodeLifecycleCallback) obj2;
            MutableScatterSet mutableScatterSet = rememberEventDispatcher.releasing;
            if (mutableScatterSet == null) {
                MutableScatterSet mutableScatterSet2 = ScatterSetKt.EmptyScatterSet;
                mutableScatterSet = new MutableScatterSet();
                rememberEventDispatcher.releasing = mutableScatterSet;
            }
            mutableScatterSet.plusAssign(composeNodeLifecycleCallback);
            rememberEventDispatcher.leaving.add(composeNodeLifecycleCallback);
        }
        if (obj2 instanceof RememberObserverHolder) {
            rememberEventDispatcher.forgetting((RememberObserverHolder) obj2);
        }
        if (obj2 instanceof RecomposeScopeImpl) {
            ((RecomposeScopeImpl) obj2).release();
        }
        return Unit.INSTANCE;
    }
}
