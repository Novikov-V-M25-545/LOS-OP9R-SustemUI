package androidx.activity.compose;

import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.LifecycleOwner;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BackHandlerKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ OnBackPressedDispatcher f$0;
    public /* synthetic */ LifecycleOwner f$1;
    public /* synthetic */ BackHandlerKt$BackHandler$backCallback$1$1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnBackPressedDispatcher onBackPressedDispatcher = this.f$0;
        LifecycleOwner lifecycleOwner = this.f$1;
        BackHandlerKt$BackHandler$backCallback$1$1 backHandlerKt$BackHandler$backCallback$1$1 = this.f$2;
        onBackPressedDispatcher.addCallback(lifecycleOwner, backHandlerKt$BackHandler$backCallback$1$1);
        BackHandlerKt$BackHandler$lambda$7$lambda$6$$inlined$onDispose$1 backHandlerKt$BackHandler$lambda$7$lambda$6$$inlined$onDispose$1 = new BackHandlerKt$BackHandler$lambda$7$lambda$6$$inlined$onDispose$1();
        backHandlerKt$BackHandler$lambda$7$lambda$6$$inlined$onDispose$1.$backCallback$inlined = backHandlerKt$BackHandler$backCallback$1$1;
        VarHandle.storeStoreFence();
        return backHandlerKt$BackHandler$lambda$7$lambda$6$$inlined$onDispose$1;
    }
}
