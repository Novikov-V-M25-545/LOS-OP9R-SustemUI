package androidx.compose.ui.text.input;

import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0 implements Executor {
    public /* synthetic */ Choreographer f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Choreographer choreographer = this.f$0;
        TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1 textInputServiceAndroid_androidKt$$ExternalSyntheticLambda1 = new TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1();
        textInputServiceAndroid_androidKt$$ExternalSyntheticLambda1.f$0 = runnable;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(textInputServiceAndroid_androidKt$$ExternalSyntheticLambda1);
    }
}
