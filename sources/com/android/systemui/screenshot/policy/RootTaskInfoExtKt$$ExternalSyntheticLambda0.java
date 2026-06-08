package com.android.systemui.screenshot.policy;

import android.app.ActivityTaskManager;
import android.graphics.Rect;
import com.android.systemui.screenshot.data.model.ChildTaskModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RootTaskInfoExtKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActivityTaskManager.RootTaskInfo f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ActivityTaskManager.RootTaskInfo rootTaskInfo = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        int i = rootTaskInfo.childTaskIds[iIntValue];
        String str = rootTaskInfo.childTaskNames[iIntValue];
        Rect rect = rootTaskInfo.childTaskBounds[iIntValue];
        int i2 = rootTaskInfo.childTaskUserIds[iIntValue];
        ChildTaskModel childTaskModel = new ChildTaskModel();
        childTaskModel.id = i;
        childTaskModel.name = str;
        childTaskModel.bounds = rect;
        childTaskModel.userId = i2;
        VarHandle.storeStoreFence();
        return childTaskModel;
    }
}
