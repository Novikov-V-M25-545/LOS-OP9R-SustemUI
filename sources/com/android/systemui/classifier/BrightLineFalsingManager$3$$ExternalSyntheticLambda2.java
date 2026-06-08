package com.android.systemui.classifier;

import android.view.MotionEvent;
import com.android.systemui.classifier.BrightLineFalsingManager;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightLineFalsingManager$3$$ExternalSyntheticLambda2 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int eventTime = (int) (motionEvent.getEventTime() - motionEvent.getDownTime());
        BrightLineFalsingManager.XYDt xYDt = new BrightLineFalsingManager.XYDt();
        xYDt.mX = x;
        xYDt.mY = y;
        xYDt.mDT = eventTime;
        VarHandle.storeStoreFence();
        return xYDt;
    }
}
