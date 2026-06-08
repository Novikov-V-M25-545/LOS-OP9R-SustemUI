package com.android.systemui.notetask.quickaffordance;

import android.app.role.RoleManager;
import android.os.UserHandle;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.notetask.NoteTaskInfoResolver;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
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
final class NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $executor;
    final /* synthetic */ NoteTaskController $noteTaskController;
    final /* synthetic */ NoteTaskInfoResolver $noteTaskInfoResolver;
    final /* synthetic */ RoleManager $this_createNotesRoleFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1(RoleManager roleManager, Executor executor, NoteTaskInfoResolver noteTaskInfoResolver, NoteTaskController noteTaskController, Continuation continuation) {
        super(2, continuation);
        this.$this_createNotesRoleFlow = roleManager;
        this.$executor = executor;
        this.$noteTaskInfoResolver = noteTaskInfoResolver;
        this.$noteTaskController = noteTaskController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1 noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1 = new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1(this.$this_createNotesRoleFlow, this.$executor, this.$noteTaskInfoResolver, this.$noteTaskController, continuation);
        noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1.L$0 = obj;
        return noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NoteTaskInfoResolver noteTaskInfoResolver = this.$noteTaskInfoResolver;
            NoteTaskController noteTaskController = this.$noteTaskController;
            NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.QUICK_AFFORDANCE;
            UserHandle userForHandlingNotesTaking = noteTaskController.getUserForHandlingNotesTaking(noteTaskEntryPoint);
            String str = NoteTaskInfoResolver.TAG;
            ChannelsKt.trySendBlocking(producerScope, Boolean.valueOf(noteTaskInfoResolver.resolveInfo(noteTaskEntryPoint, false, userForHandlingNotesTaking) != null));
            NoteTaskInfoResolver noteTaskInfoResolver2 = this.$noteTaskInfoResolver;
            NoteTaskController noteTaskController2 = this.$noteTaskController;
            NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1 noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1 = new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1();
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1.$$this$callbackFlow = producerScope;
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1.$noteTaskInfoResolver = noteTaskInfoResolver2;
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1.$noteTaskController = noteTaskController2;
            VarHandle.storeStoreFence();
            this.$this_createNotesRoleFlow.addOnRoleHoldersChangedListenerAsUser(this.$executor, noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1, UserHandle.ALL);
            RoleManager roleManager = this.$this_createNotesRoleFlow;
            NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0 noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0 = new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0(0);
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0.f$0 = roleManager;
            noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$$ExternalSyntheticLambda0.f$1 = noteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1;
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
