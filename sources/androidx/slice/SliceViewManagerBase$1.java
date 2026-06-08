package androidx.slice;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceViewManagerBase$1 implements Executor {
    public /* synthetic */ Handler val$h;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.val$h.post(runnable);
    }
}
