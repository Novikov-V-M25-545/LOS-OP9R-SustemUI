package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazySaveableStateHolder$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SaveableStateRegistry f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ LazySaveableStateHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) this.f$0;
                Object obj2 = this.f$1;
                lazySaveableStateHolder.previouslyComposedKeys.minusAssign(obj2);
                LazySaveableStateHolder$SaveableStateProvider$lambda$4$lambda$3$$inlined$onDispose$1 lazySaveableStateHolder$SaveableStateProvider$lambda$4$lambda$3$$inlined$onDispose$1 = new LazySaveableStateHolder$SaveableStateProvider$lambda$4$lambda$3$$inlined$onDispose$1();
                lazySaveableStateHolder$SaveableStateProvider$lambda$4$lambda$3$$inlined$onDispose$1.this$0 = lazySaveableStateHolder;
                lazySaveableStateHolder$SaveableStateProvider$lambda$4$lambda$3$$inlined$onDispose$1.$key$inlined = obj2;
                VarHandle.storeStoreFence();
                return lazySaveableStateHolder$SaveableStateProvider$lambda$4$lambda$3$$inlined$onDispose$1;
            default:
                return new LazySaveableStateHolder(this.f$0, (Map) obj, (SaveableStateHolderImpl) this.f$1);
        }
    }
}
