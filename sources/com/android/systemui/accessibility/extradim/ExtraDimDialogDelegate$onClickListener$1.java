package com.android.systemui.accessibility.extradim;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.Toast;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraDimDialogDelegate$onClickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ExtraDimDialogDelegate this$0;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.extradim.ExtraDimDialogDelegate$onClickListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DialogInterface $dialog;
        int label;
        final /* synthetic */ ExtraDimDialogDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DialogInterface dialogInterface, ExtraDimDialogDelegate extraDimDialogDelegate, Continuation continuation) {
            super(2, continuation);
            this.$dialog = dialogInterface;
            this.this$0 = extraDimDialogDelegate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$dialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$dialog.dismiss();
                ExtraDimDialogDelegate extraDimDialogDelegate = this.this$0;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(extraDimDialogDelegate.backgroundDispatcher, new ExtraDimDialogDelegate$onRemoveExtraDimShortcutButtonClicked$2(extraDimDialogDelegate, null), this);
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                if (objWithContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Context context = this.this$0.context;
            Toast.makeText(context, context.getText(R.string.accessibility_deprecate_extra_dim_dialog_toast), 1).show();
            return unit;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ExtraDimDialogDelegate extraDimDialogDelegate = this.this$0;
        CoroutineTracingKt.launchTraced$default(extraDimDialogDelegate.applicationScope, null, null, null, new AnonymousClass1(dialogInterface, extraDimDialogDelegate, null), 7);
    }
}
