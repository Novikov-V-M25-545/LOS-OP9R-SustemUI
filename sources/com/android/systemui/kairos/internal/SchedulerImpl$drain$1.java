package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.LogIndent;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SchedulerImpl$drain$1 implements Function2 {
    public final /* synthetic */ int $maxDepth;
    public final /* synthetic */ Ref$IntRef $total;
    public final /* synthetic */ SchedulerImpl this$0;

    public SchedulerImpl$drain$1(int i, SchedulerImpl schedulerImpl, Ref$IntRef ref$IntRef) {
        this.$maxDepth = i;
        this.this$0 = schedulerImpl;
        this.$total = ref$IntRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((LogIndent) obj).getClass();
        Function2 function2 = (Function2) obj2;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            SchedulerImpl schedulerImpl = this.this$0;
            Pair pair = (Pair) schedulerImpl.scheduledQ.peek();
            if (pair == null || ((Number) pair.getFirst()).intValue() > this.$maxDepth) {
                break;
            }
            Pair pair2 = (Pair) schedulerImpl.scheduledQ.remove();
            int iIntValue = ((Number) pair2.component1()).intValue();
            MuxNode muxNode = (MuxNode) pair2.component2();
            DepthTracker depthTracker = muxNode.depthTracker;
            if (!depthTracker.dirty_depthIsDirect || iIntValue >= (i = depthTracker.dirty_directDepth)) {
                i2++;
                arrayList.add(muxNode);
            } else {
                schedulerImpl.scheduledQ.add(new Pair(Integer.valueOf(i), muxNode));
            }
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            MuxNode muxNode2 = (MuxNode) arrayList.get(i3);
            LogIndent logIndent = new LogIndent();
            VarHandle.storeStoreFence();
            function2.invoke(logIndent, muxNode2);
        }
        this.$total.element += i2;
        return Unit.INSTANCE;
    }
}
