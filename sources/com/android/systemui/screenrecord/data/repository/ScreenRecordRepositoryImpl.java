package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordRepositoryImpl {
    public final CoroutineContext bgCoroutineContext;
    public final Flow screenRecordState;
    public final ScreenRecordUxController screenRecordUxController;

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.data.repository.ScreenRecordRepositoryImpl$stopRecording$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $stopReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$stopReason = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenRecordRepositoryImpl.this.new AnonymousClass2(this.$stopReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScreenRecordRepositoryImpl.this.screenRecordUxController.stopRecording(this.$stopReason);
            return Unit.INSTANCE;
        }
    }

    public ScreenRecordRepositoryImpl(CoroutineContext coroutineContext, ScreenRecordUxController screenRecordUxController) {
        this.bgCoroutineContext = coroutineContext;
        this.screenRecordUxController = screenRecordUxController;
        this.screenRecordState = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ScreenRecordRepositoryImpl$screenRecordState$1(this, null)), new ScreenRecordRepositoryImpl$screenRecordState$2(this, null))), coroutineContext);
    }

    public final Object stopRecording(int i, SuspendLambda suspendLambda) {
        Object objWithContext = BuildersKt.withContext(this.bgCoroutineContext, new AnonymousClass2(i, null), suspendLambda);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
