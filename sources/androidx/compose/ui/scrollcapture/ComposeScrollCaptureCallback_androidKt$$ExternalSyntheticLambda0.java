package androidx.compose.ui.scrollcapture;

import android.os.CancellationSignal;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposeScrollCaptureCallback_androidKt$$ExternalSyntheticLambda0 implements CancellationSignal.OnCancelListener {
    public /* synthetic */ StandaloneCoroutine f$0;

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        this.f$0.cancel(null);
    }
}
