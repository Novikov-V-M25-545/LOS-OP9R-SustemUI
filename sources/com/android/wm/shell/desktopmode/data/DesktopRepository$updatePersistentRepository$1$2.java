package com.android.wm.shell.desktopmode.data;

import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DesktopRepository$updatePersistentRepository$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List $desks;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ DesktopRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopRepository$updatePersistentRepository$1$2(List list, DesktopRepository desktopRepository, Continuation continuation) {
        super(2, continuation);
        this.$desks = list;
        this.this$0 = desktopRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DesktopRepository$updatePersistentRepository$1$2(this.$desks, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DesktopRepository$updatePersistentRepository$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        DesktopRepository desktopRepository;
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List list = this.$desks;
            DesktopRepository desktopRepository2 = this.this$0;
            it = list.iterator();
            desktopRepository = desktopRepository2;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            it = (Iterator) this.L$2;
            desktopRepository = (DesktopRepository) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Desk desk = (Desk) it.next();
            this.L$0 = null;
            this.L$1 = desktopRepository;
            this.L$2 = it;
            this.L$3 = null;
            this.L$4 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 1;
            if (DesktopRepository.access$updatePersistentRepositoryForDesk(desktopRepository, desk, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }
}
