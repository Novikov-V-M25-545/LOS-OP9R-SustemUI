package com.android.systemui.qs.composefragment;

import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class QSFragmentCompose$CollapsableQuickSettingsSTL$2$1$2$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ QSFragmentCompose this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentCompose$CollapsableQuickSettingsSTL$2$1$2$1$1(QSFragmentCompose qSFragmentCompose, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qSFragmentCompose;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QSFragmentCompose$CollapsableQuickSettingsSTL$2$1$2$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        QSFragmentCompose$CollapsableQuickSettingsSTL$2$1$2$1$1 qSFragmentCompose$CollapsableQuickSettingsSTL$2$1$2$1$1 = (QSFragmentCompose$CollapsableQuickSettingsSTL$2$1$2$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        qSFragmentCompose$CollapsableQuickSettingsSTL$2$1$2$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.uiEventLogger.log(QSEvent.QQS_PANEL_EXPANDED);
        return Unit.INSTANCE;
    }
}
