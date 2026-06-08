package com.android.systemui.notetask.quickaffordance;

import android.os.UserManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KeyguardUpdateMonitor $monitor;
    final /* synthetic */ UserManager $this_createUserUnlockedFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1(UserManager userManager, KeyguardUpdateMonitor keyguardUpdateMonitor, Continuation continuation) {
        super(2, continuation);
        this.$this_createUserUnlockedFlow = userManager;
        this.$monitor = keyguardUpdateMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1 noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1 = new NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1(this.$this_createUserUnlockedFlow, this.$monitor, continuation);
        noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1.L$0 = obj;
        return noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChannelsKt.trySendBlocking(producerScope, Boolean.valueOf(this.$this_createUserUnlockedFlow.isUserUnlocked()));
            UserManager userManager = this.$this_createUserUnlockedFlow;
            NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1 noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1 = new NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1();
            noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1.$$this$callbackFlow = producerScope;
            noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1.$this_createUserUnlockedFlow = userManager;
            VarHandle.storeStoreFence();
            this.$monitor.registerCallback(noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1);
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.$monitor;
            NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0 noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0 = new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0(2);
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0.f$0 = keyguardUpdateMonitor;
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0.f$1 = noteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
