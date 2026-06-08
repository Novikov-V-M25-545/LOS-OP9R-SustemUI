package androidx.compose.runtime;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposerKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ RememberEventDispatcher f$0;
    public /* synthetic */ SlotWriter f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RememberEventDispatcher rememberEventDispatcher = this.f$0;
        SlotWriter slotWriter = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        if (obj2 instanceof ComposeNodeLifecycleCallback) {
            rememberEventDispatcher.leaving.add((ComposeNodeLifecycleCallback) obj2);
        } else if (obj2 instanceof RememberObserverHolder) {
            RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) obj2;
            if (!(rememberObserverHolder.wrapped instanceof ComposerImpl.CompositionContextHolder)) {
                ComposerKt.removeData(slotWriter, iIntValue, obj2);
                rememberEventDispatcher.forgetting(rememberObserverHolder);
            }
        } else if (obj2 instanceof RecomposeScopeImpl) {
            ComposerKt.removeData(slotWriter, iIntValue, obj2);
            ((RecomposeScopeImpl) obj2).release();
        }
        return Unit.INSTANCE;
    }
}
