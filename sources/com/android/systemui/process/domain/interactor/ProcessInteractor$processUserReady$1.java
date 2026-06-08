package com.android.systemui.process.domain.interactor;

import android.content.pm.UserInfo;
import android.os.Process;
import android.os.UserHandle;
import com.android.systemui.process.ProcessWrapper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ProcessInteractor$processUserReady$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ProcessInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessInteractor$processUserReady$1(ProcessInteractor processInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = processInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ProcessInteractor$processUserReady$1 processInteractor$processUserReady$1 = new ProcessInteractor$processUserReady$1(this.this$0, continuation);
        processInteractor$processUserReady$1.L$0 = obj;
        return processInteractor$processUserReady$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ProcessInteractor$processUserReady$1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        List<UserInfo> list = (List) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ProcessInteractor processInteractor = this.this$0;
        if (list == null || !list.isEmpty()) {
            i = 0;
            for (UserInfo userInfo : list) {
                if (!userInfo.partial) {
                    UserHandle userHandle = userInfo.getUserHandle();
                    ProcessWrapper processWrapper = processInteractor.processWrapper;
                    if (Intrinsics.areEqual(userHandle, Process.myUserHandle()) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
        } else {
            i = 0;
        }
        return FlowKt.flowOf(Boolean.valueOf(i > 0));
    }
}
