package com.android.systemui.screencapture.record.smallscreen.ui;

import android.content.DialogInterface;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CancellableContinuation $continuation;
    final /* synthetic */ SystemUIDialog $dialog;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogInterface.OnDismissListener {
        public /* synthetic */ CancellableContinuation $continuation;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            if (this.$continuation.isActive()) {
                this.$continuation.resumeWith(Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1(SystemUIDialog systemUIDialog, CancellableContinuation cancellableContinuation, Continuation continuation) {
        super(2, continuation);
        this.$dialog = systemUIDialog;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1(this.$dialog, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1 smallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1 = (SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        smallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SystemUIDialog systemUIDialog = this.$dialog;
        CancellableContinuation cancellableContinuation = this.$continuation;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$continuation = cancellableContinuation;
        VarHandle.storeStoreFence();
        systemUIDialog.setOnDismissListener(anonymousClass1);
        return Unit.INSTANCE;
    }
}
