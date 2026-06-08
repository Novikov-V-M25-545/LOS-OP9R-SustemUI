package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpNotificationInteractor$topPinnedState$lambda$19$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HeadsUpNotificationInteractor$topPinnedState$lambda$19$$inlined$combine$1$3 headsUpNotificationInteractor$topPinnedState$lambda$19$$inlined$combine$1$3 = new HeadsUpNotificationInteractor$topPinnedState$lambda$19$$inlined$combine$1$3(3, (Continuation) obj3);
        headsUpNotificationInteractor$topPinnedState$lambda$19$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        headsUpNotificationInteractor$topPinnedState$lambda$19$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return headsUpNotificationInteractor$topPinnedState$lambda$19$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        Object obj2;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Pair[] pairArr = (Pair[]) objArr;
            int length = pairArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    pair = null;
                    break;
                }
                pair = pairArr[i2];
                if (((PinnedStatus) pair.getSecond()).isPinned()) {
                    break;
                }
                i2++;
            }
            if (pair != null) {
                String str = (String) pair.getFirst();
                PinnedStatus pinnedStatus = (PinnedStatus) pair.getSecond();
                TopPinnedState.Pinned pinned = new TopPinnedState.Pinned();
                pinned.key = str;
                pinned.status = pinnedStatus;
                if (!pinnedStatus.isPinned()) {
                    throw new IllegalStateException("Check failed.");
                }
                VarHandle.storeStoreFence();
                obj2 = pinned;
            } else {
                obj2 = TopPinnedState.NothingPinned.INSTANCE;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(obj2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
