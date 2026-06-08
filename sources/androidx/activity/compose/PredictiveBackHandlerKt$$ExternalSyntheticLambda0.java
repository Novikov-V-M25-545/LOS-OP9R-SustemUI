package androidx.activity.compose;

import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.LifecycleOwner;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PredictiveBackHandlerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OnBackPressedDispatcher f$0;
    public /* synthetic */ LifecycleOwner f$1;
    public /* synthetic */ PredictiveBackHandlerCallback f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnBackPressedDispatcher onBackPressedDispatcher = this.f$0;
        LifecycleOwner lifecycleOwner = this.f$1;
        PredictiveBackHandlerCallback predictiveBackHandlerCallback = this.f$2;
        onBackPressedDispatcher.addCallback(lifecycleOwner, predictiveBackHandlerCallback);
        PredictiveBackHandlerKt$PredictiveBackHandler$lambda$7$lambda$6$$inlined$onDispose$1 predictiveBackHandlerKt$PredictiveBackHandler$lambda$7$lambda$6$$inlined$onDispose$1 = new PredictiveBackHandlerKt$PredictiveBackHandler$lambda$7$lambda$6$$inlined$onDispose$1();
        predictiveBackHandlerKt$PredictiveBackHandler$lambda$7$lambda$6$$inlined$onDispose$1.$backCallBack$inlined = predictiveBackHandlerCallback;
        VarHandle.storeStoreFence();
        return predictiveBackHandlerKt$PredictiveBackHandler$lambda$7$lambda$6$$inlined$onDispose$1;
    }
}
