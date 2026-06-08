package androidx.emoji2.text;

import java.lang.invoke.VarHandle;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ConcurrencyHelpers {
    public static ThreadPoolExecutor createBackgroundPriorityExecutor(String str) {
        ConcurrencyHelpers$$ExternalSyntheticLambda1 concurrencyHelpers$$ExternalSyntheticLambda1 = new ConcurrencyHelpers$$ExternalSyntheticLambda1();
        concurrencyHelpers$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), concurrencyHelpers$$ExternalSyntheticLambda1);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
