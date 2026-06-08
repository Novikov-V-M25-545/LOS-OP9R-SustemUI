package com.android.systemui.ambient.touch;

import com.android.systemui.ambient.touch.TouchMonitor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$4$$ExternalSyntheticLambda6 implements Function {
    public /* synthetic */ TouchMonitor.Evaluator f$0;
    public /* synthetic */ Set f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        TouchMonitor.Evaluator evaluator = this.f$0;
        Set set = this.f$1;
        TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) obj;
        Stream stream = touchSessionImpl.mGestureListeners.stream();
        TouchMonitor$4$$ExternalSyntheticLambda10 touchMonitor$4$$ExternalSyntheticLambda10 = new TouchMonitor$4$$ExternalSyntheticLambda10();
        touchMonitor$4$$ExternalSyntheticLambda10.f$0 = evaluator;
        VarHandle.storeStoreFence();
        boolean zAnyMatch = stream.map(touchMonitor$4$$ExternalSyntheticLambda10).anyMatch(new TouchMonitor$4$$ExternalSyntheticLambda7(1));
        if (zAnyMatch) {
            set.add(touchSessionImpl);
        }
        return Boolean.valueOf(zAnyMatch);
    }
}
