package com.android.systemui.touch;

import com.android.systemui.touch.TouchInsetManager;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchInsetManager.TouchInsetSession f$0;

    public /* synthetic */ TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TouchInsetManager.TouchInsetSession touchInsetSession = this.f$0;
        switch (i) {
            case 0:
                TouchInsetManager touchInsetManager = touchInsetSession.mManager;
                Executor executor = touchInsetManager.mExecutor;
                TouchInsetManager$$ExternalSyntheticLambda0 touchInsetManager$$ExternalSyntheticLambda0 = new TouchInsetManager$$ExternalSyntheticLambda0(0);
                touchInsetManager$$ExternalSyntheticLambda0.f$0 = touchInsetManager;
                touchInsetManager$$ExternalSyntheticLambda0.f$1 = touchInsetSession;
                VarHandle.storeStoreFence();
                executor.execute(touchInsetManager$$ExternalSyntheticLambda0);
                touchInsetSession.mTrackedViews.clear();
                break;
            default:
                touchInsetSession.getClass();
                HashMap map = new HashMap();
                if (!touchInsetSession.mTrackedViews.isEmpty()) {
                    Stream stream = touchInsetSession.mTrackedViews.stream();
                    TouchInsetManager$$ExternalSyntheticLambda1 touchInsetManager$$ExternalSyntheticLambda1 = new TouchInsetManager$$ExternalSyntheticLambda1(3);
                    touchInsetManager$$ExternalSyntheticLambda1.f$0 = map;
                    VarHandle.storeStoreFence();
                    stream.forEach(touchInsetManager$$ExternalSyntheticLambda1);
                    TouchInsetManager touchInsetManager2 = touchInsetSession.mManager;
                    Executor executor2 = touchInsetManager2.mExecutor;
                    TouchInsetManager$$ExternalSyntheticLambda4 touchInsetManager$$ExternalSyntheticLambda4 = new TouchInsetManager$$ExternalSyntheticLambda4();
                    touchInsetManager$$ExternalSyntheticLambda4.f$0 = touchInsetManager2;
                    touchInsetManager$$ExternalSyntheticLambda4.f$1 = touchInsetSession;
                    touchInsetManager$$ExternalSyntheticLambda4.f$2 = map;
                    VarHandle.storeStoreFence();
                    executor2.execute(touchInsetManager$$ExternalSyntheticLambda4);
                    break;
                }
                break;
        }
    }
}
