package com.android.systemui.qs.composefragment;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class QSFragmentCompose$QuickSettingsElement$1$1$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ QSFragmentCompose this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$QuickSettingsElement$1$1$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ QSFragmentCompose this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    if (((Boolean) obj).booleanValue()) {
                        Object objScrollBy = ScrollExtensionsKt.scrollBy(this.this$0.scrollState, 0 - r1.value$delegate.getIntValue(), continuation);
                        if (objScrollBy == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        }
                    }
                    break;
                case 1:
                    if (!((Boolean) obj).booleanValue()) {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0.viewModel;
                        if (qSFragmentComposeViewModel == null) {
                            qSFragmentComposeViewModel = null;
                        }
                        qSFragmentComposeViewModel.containerViewModel.editModeViewModel.stopEditing();
                    }
                    break;
                default:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    QSFragmentCompose qSFragmentCompose = this.this$0;
                    if (!zBooleanValue) {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose.viewModel;
                        if (qSFragmentComposeViewModel2 == null) {
                            qSFragmentComposeViewModel2 = null;
                        }
                        if (qSFragmentComposeViewModel2.isEditing()) {
                            QSFragmentComposeViewModel qSFragmentComposeViewModel3 = qSFragmentCompose.viewModel;
                            (qSFragmentComposeViewModel3 != null ? qSFragmentComposeViewModel3 : null).containerViewModel.editModeViewModel.stopEditing();
                        }
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentCompose$QuickSettingsElement$1$1$1$1(QSFragmentCompose qSFragmentCompose, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qSFragmentCompose;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QSFragmentCompose$QuickSettingsElement$1$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSFragmentCompose$QuickSettingsElement$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            QSFragmentCompose qSFragmentCompose = this.this$0;
            QSFragmentCompose$$ExternalSyntheticLambda10 qSFragmentCompose$$ExternalSyntheticLambda10 = new QSFragmentCompose$$ExternalSyntheticLambda10(5);
            qSFragmentCompose$$ExternalSyntheticLambda10.f$0 = qSFragmentCompose;
            VarHandle.storeStoreFence();
            SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda10);
            QSFragmentCompose qSFragmentCompose2 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = qSFragmentCompose2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (safeFlowSnapshotFlow.collect(anonymousClass2, this) == coroutineSingletons) {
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
