package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TransitionKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Transition transition = this.f$0;
        switch (i) {
            case 0:
                TransitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1 transitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1 = new TransitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1(0);
                transitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1.$transition$inlined = transition;
                VarHandle.storeStoreFence();
                return transitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1;
            default:
                TransitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1 transitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$12 = new TransitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1(1);
                transitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$12.$transition$inlined = transition;
                VarHandle.storeStoreFence();
                return transitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$12;
        }
    }
}
