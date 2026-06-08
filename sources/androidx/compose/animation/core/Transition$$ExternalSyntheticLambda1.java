package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Transition$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ Transition f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildersKt.launch$default(this.f$0, null, CoroutineStart.UNDISPATCHED, new Transition$animateTo$1$1$1(this.f$1, null), 1);
        return new Transition$animateTo$lambda$17$lambda$16$$inlined$onDispose$1();
    }
}
