package com.android.systemui.notetask;

import com.android.internal.infra.AndroidFuture;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NoteTaskBubblesController$areBubblesAvailable$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NoteTaskBubblesController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskBubblesController$areBubblesAvailable$2(NoteTaskBubblesController noteTaskBubblesController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = noteTaskBubblesController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NoteTaskBubblesController$areBubblesAvailable$2 noteTaskBubblesController$areBubblesAvailable$2 = new NoteTaskBubblesController$areBubblesAvailable$2(this.this$0, continuation);
        noteTaskBubblesController$areBubblesAvailable$2.L$0 = obj;
        return noteTaskBubblesController$areBubblesAvailable$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NoteTaskBubblesController$areBubblesAvailable$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        NoteTaskBubblesController noteTaskBubblesController = this.this$0;
        this.L$0 = coroutineScope;
        this.L$1 = noteTaskBubblesController;
        this.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        AndroidFuture androidFuturePostForResult = noteTaskBubblesController.serviceConnector.postForResult(NoteTaskBubblesController$areBubblesAvailable$2$1$1.INSTANCE);
        NoteTaskBubblesController$areBubblesAvailable$2$1$2 noteTaskBubblesController$areBubblesAvailable$2$1$2 = new NoteTaskBubblesController$areBubblesAvailable$2$1$2();
        noteTaskBubblesController$areBubblesAvailable$2$1$2.$$this$withContext = coroutineScope;
        noteTaskBubblesController$areBubblesAvailable$2$1$2.$continuation = safeContinuation;
        VarHandle.storeStoreFence();
        androidFuturePostForResult.whenComplete(noteTaskBubblesController$areBubblesAvailable$2$1$2);
        Object orThrow = safeContinuation.getOrThrow();
        return orThrow == coroutineSingletons ? coroutineSingletons : orThrow;
    }
}
