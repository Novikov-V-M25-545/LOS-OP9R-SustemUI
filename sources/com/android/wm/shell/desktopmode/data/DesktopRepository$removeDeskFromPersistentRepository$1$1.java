package com.android.wm.shell.desktopmode.data;

import androidx.tracing.Trace;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DesktopRepository$removeDeskFromPersistentRepository$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Desk $desk;
    int label;
    final /* synthetic */ DesktopRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopRepository$removeDeskFromPersistentRepository$1$1(DesktopRepository desktopRepository, Desk desk, Continuation continuation) {
        super(2, continuation);
        this.this$0 = desktopRepository;
        this.$desk = desk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DesktopRepository$removeDeskFromPersistentRepository$1$1(this.this$0, this.$desk, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DesktopRepository$removeDeskFromPersistentRepository$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DesktopRepository.logD("updatePersistentRepositoryForRemovedDesk user=%d desk=%d", new Integer(this.this$0.userId), new Integer(this.$desk.deskId));
                Trace.beginSection("DesktopRepository#removeDeskWork");
                DesktopRepository desktopRepository = this.this$0;
                DesktopPersistentRepository desktopPersistentRepository = desktopRepository.persistentRepository;
                int i2 = desktopRepository.userId;
                int i3 = this.$desk.deskId;
                this.label = 1;
                Object objRemoveDesktop = desktopPersistentRepository.removeDesktop(i2, i3, this);
                this = objRemoveDesktop;
                if (objRemoveDesktop == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } finally {
            try {
            } finally {
            }
        }
        return Unit.INSTANCE;
    }
}
