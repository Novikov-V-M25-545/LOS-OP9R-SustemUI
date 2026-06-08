package com.android.wm.shell.desktopmode.data;

import android.util.ArrayMap;
import androidx.tracing.Trace;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DesktopRepository$updatePersistentRepository$1$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ List $desks;
    final /* synthetic */ int $displayId;
    int label;
    final /* synthetic */ DesktopRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopRepository$updatePersistentRepository$1$1(DesktopRepository desktopRepository, int i, List list, Continuation continuation) {
        super(1, continuation);
        this.this$0 = desktopRepository;
        this.$displayId = i;
        this.$desks = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DesktopRepository$updatePersistentRepository$1$1(this.this$0, this.$displayId, this.$desks, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DesktopRepository$updatePersistentRepository$1$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DesktopRepository$updatePersistentRepository$1$1 desktopRepository$updatePersistentRepository$1$1;
        Exception exc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Trace.beginSection("DesktopRepository#UpdateRepoWork");
                DesktopRepository.logD("updatePersistentRepository user=%d display=%d", new Integer(this.this$0.userId), new Integer(this.$displayId));
                try {
                    DesktopRepository desktopRepository = this.this$0;
                    DesktopPersistentRepository desktopPersistentRepository = desktopRepository.persistentRepository;
                    int i2 = desktopRepository.userId;
                    List list = this.$desks;
                    Integer activeDeskId = desktopRepository.getActiveDeskId(this.$displayId);
                    ArrayMap arrayMap = this.this$0.preservedDisplaysByUniqueId;
                    this.label = 1;
                    desktopRepository$updatePersistentRepository$1$1 = this;
                    try {
                        if (desktopPersistentRepository.addOrUpdateRepository(i2, list, activeDeskId, arrayMap, desktopRepository$updatePersistentRepository$1$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        DesktopRepository desktopRepository2 = desktopRepository$updatePersistentRepository$1$1.this$0;
                        Object[] objArr = {exc.getStackTrace()};
                        desktopRepository2.getClass();
                        DesktopRepository.logE("An exception occurred while updating the persistent repository \n%s", objArr);
                    }
                } catch (Exception e2) {
                    e = e2;
                    desktopRepository$updatePersistentRepository$1$1 = this;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    exc = e3;
                    desktopRepository$updatePersistentRepository$1$1 = this;
                    DesktopRepository desktopRepository22 = desktopRepository$updatePersistentRepository$1$1.this$0;
                    Object[] objArr2 = {exc.getStackTrace()};
                    desktopRepository22.getClass();
                    DesktopRepository.logE("An exception occurred while updating the persistent repository \n%s", objArr2);
                }
            }
            return Unit.INSTANCE;
        } finally {
            android.os.Trace.endSection();
        }
    }
}
