package com.android.systemui.ambient.touch;

import android.view.GestureDetector;
import com.android.systemui.ambient.touch.TouchMonitor;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$4$$ExternalSyntheticLambda10 implements Function {
    public /* synthetic */ TouchMonitor.Evaluator f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(this.f$0.evaluate((GestureDetector.OnGestureListener) obj));
    }
}
