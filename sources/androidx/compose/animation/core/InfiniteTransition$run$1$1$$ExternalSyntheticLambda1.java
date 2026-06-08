package androidx.compose.animation.core;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InfiniteTransition$run$1$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ CoroutineScope f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Float.valueOf(SuspendAnimationKt.getDurationScale(this.f$0.getCoroutineContext()));
    }
}
