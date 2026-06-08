package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.content.pm.UserInfo;
import com.android.systemui.qs.pipeline.data.restoreprocessors.WorkTileRestoreProcessor;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $userId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WorkTileAutoAddable this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Executor {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1(WorkTileAutoAddable workTileAutoAddable, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = workTileAutoAddable;
        this.$userId = i;
    }

    public static final void invokeSuspend$maybeSend(ProducerScope producerScope, WorkTileAutoAddable workTileAutoAddable, int i, List list) {
        int i2;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((UserInfo) it.next()).id == i) {
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            UserInfo userInfo = (UserInfo) it2.next();
                            if (userInfo.isManagedProfile() && userInfo.isEnabled()) {
                                TileSpec tileSpec = workTileAutoAddable.spec;
                                WorkTileRestoreProcessor workTileRestoreProcessor = workTileAutoAddable.workTileRestoreProcessor;
                                synchronized (workTileRestoreProcessor.lastRestorePosition) {
                                    i2 = workTileRestoreProcessor.lastRestorePosition.get(i, -1);
                                    workTileRestoreProcessor.lastRestorePosition.delete(i);
                                }
                                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new AutoAddSignal.Add(tileSpec, i2));
                                return;
                            }
                        }
                    }
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new AutoAddSignal.Remove(workTileAutoAddable.spec));
                    return;
                }
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1 workTileAutoAddable$autoAddSignal$signalsFromCallback$1 = new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1(this.this$0, this.$userId, continuation);
        workTileAutoAddable$autoAddSignal$signalsFromCallback$1.L$0 = obj;
        return workTileAutoAddable$autoAddSignal$signalsFromCallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WorkTileAutoAddable workTileAutoAddable = this.this$0;
            int i2 = this.$userId;
            WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1 workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1 = new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1();
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1.this$0 = workTileAutoAddable;
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1.$userId = i2;
            VarHandle.storeStoreFence();
            ((UserTrackerImpl) workTileAutoAddable.userTracker).addCallback(workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1, AnonymousClass1.INSTANCE);
            WorkTileAutoAddable workTileAutoAddable2 = this.this$0;
            invokeSuspend$maybeSend(producerScope, workTileAutoAddable2, this.$userId, ((UserTrackerImpl) workTileAutoAddable2.userTracker).getUserProfiles());
            WorkTileAutoAddable workTileAutoAddable3 = this.this$0;
            WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0 workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0 = new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0();
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0.f$0 = workTileAutoAddable3;
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0.f$1 = workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
