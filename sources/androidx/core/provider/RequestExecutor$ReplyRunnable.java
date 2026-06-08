package androidx.core.provider;

import android.os.Handler;
import androidx.core.provider.FontRequestWorker;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RequestExecutor$ReplyRunnable implements Runnable {
    public FontRequestWorker.AnonymousClass1 mCallable;
    public FontRequestWorker.AnonymousClass2 mConsumer;
    public Handler mHandler;

    /* JADX INFO: renamed from: androidx.core.provider.RequestExecutor$ReplyRunnable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FontRequestWorker.AnonymousClass2 val$consumer;
        public /* synthetic */ Object val$result;

        @Override // java.lang.Runnable
        public final void run() {
            this.val$consumer.accept(this.val$result);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.mCallable.call();
        } catch (Exception unused) {
            objCall = null;
        }
        FontRequestWorker.AnonymousClass2 anonymousClass2 = this.mConsumer;
        Handler handler = this.mHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$consumer = anonymousClass2;
        anonymousClass1.val$result = objCall;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
