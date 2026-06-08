package com.android.systemui.screenshot.policy;

import android.app.ActivityTaskManager;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.ranges.IntProgression;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RootTaskInfoExtKt {
    public static final TransformingSequence childTasksTopDown(ActivityTaskManager.RootTaskInfo rootTaskInfo) {
        CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(new IntProgression(rootTaskInfo.childTaskIds.length - 1, 0, -1));
        RootTaskInfoExtKt$$ExternalSyntheticLambda0 rootTaskInfoExtKt$$ExternalSyntheticLambda0 = new RootTaskInfoExtKt$$ExternalSyntheticLambda0();
        rootTaskInfoExtKt$$ExternalSyntheticLambda0.f$0 = rootTaskInfo;
        VarHandle.storeStoreFence();
        return new TransformingSequence(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, rootTaskInfoExtKt$$ExternalSyntheticLambda0);
    }
}
