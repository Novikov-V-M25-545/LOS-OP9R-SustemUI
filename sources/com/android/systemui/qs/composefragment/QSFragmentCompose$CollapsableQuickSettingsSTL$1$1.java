package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.composefragment.QSFragmentCompose$QuickSettingsElement$1$1$1$1;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class QSFragmentCompose$CollapsableQuickSettingsSTL$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ QSFragmentCompose this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
        int label;
        final /* synthetic */ QSFragmentCompose this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, QSFragmentCompose qSFragmentCompose, Continuation continuation) {
            super(2, continuation);
            this.$sceneState = mutableSceneTransitionLayoutState;
            this.this$0 = qSFragmentCompose;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$sceneState, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$sceneState;
            QSFragmentCompose qSFragmentCompose = this.this$0;
            QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
            if (qSFragmentComposeViewModel == null) {
                qSFragmentComposeViewModel = null;
            }
            ReadonlyStateFlow readonlyStateFlow = qSFragmentComposeViewModel.containerViewModel.editModeViewModel.isEditing;
            QSFragmentCompose$$ExternalSyntheticLambda10 qSFragmentCompose$$ExternalSyntheticLambda10 = new QSFragmentCompose$$ExternalSyntheticLambda10(2);
            qSFragmentCompose$$ExternalSyntheticLambda10.f$0 = qSFragmentCompose;
            VarHandle.storeStoreFence();
            SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda10);
            QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1 qSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1 = new QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1();
            qSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowSnapshotFlow;
            VarHandle.storeStoreFence();
            this.label = 1;
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new QSFragmentComposeKt$synchronizeQsState$2(readonlyStateFlow, qSFragmentCompose$CollapsableQuickSettingsSTL$1$1$1$invokeSuspend$$inlined$map$1, mutableSceneTransitionLayoutState, null));
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            return objCoroutineScope == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ QSFragmentCompose this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(QSFragmentCompose qSFragmentCompose, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSFragmentCompose;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSFragmentCompose qSFragmentCompose = this.this$0;
                QSFragmentCompose$$ExternalSyntheticLambda10 qSFragmentCompose$$ExternalSyntheticLambda10 = new QSFragmentCompose$$ExternalSyntheticLambda10(3);
                qSFragmentCompose$$ExternalSyntheticLambda10.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda10);
                QSFragmentCompose qSFragmentCompose2 = this.this$0;
                QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2 anonymousClass2 = new QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2(i2);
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

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$CollapsableQuickSettingsSTL$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ QSFragmentCompose this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(QSFragmentCompose qSFragmentCompose, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSFragmentCompose;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSFragmentCompose qSFragmentCompose = this.this$0;
                QSFragmentCompose$$ExternalSyntheticLambda10 qSFragmentCompose$$ExternalSyntheticLambda10 = new QSFragmentCompose$$ExternalSyntheticLambda10(4);
                qSFragmentCompose$$ExternalSyntheticLambda10.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentCompose$$ExternalSyntheticLambda10);
                QSFragmentCompose qSFragmentCompose2 = this.this$0;
                QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2 anonymousClass2 = new QSFragmentCompose$QuickSettingsElement$1$1$1$1.AnonymousClass2(2);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentCompose$CollapsableQuickSettingsSTL$1$1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, QSFragmentCompose qSFragmentCompose, Continuation continuation) {
        super(2, continuation);
        this.$sceneState = mutableSceneTransitionLayoutState;
        this.this$0 = qSFragmentCompose;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSFragmentCompose$CollapsableQuickSettingsSTL$1$1 qSFragmentCompose$CollapsableQuickSettingsSTL$1$1 = new QSFragmentCompose$CollapsableQuickSettingsSTL$1$1(this.$sceneState, this.this$0, continuation);
        qSFragmentCompose$CollapsableQuickSettingsSTL$1$1.L$0 = obj;
        return qSFragmentCompose$CollapsableQuickSettingsSTL$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        QSFragmentCompose$CollapsableQuickSettingsSTL$1$1 qSFragmentCompose$CollapsableQuickSettingsSTL$1$1 = (QSFragmentCompose$CollapsableQuickSettingsSTL$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        qSFragmentCompose$CollapsableQuickSettingsSTL$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$sceneState, this.this$0, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3);
        return Unit.INSTANCE;
    }
}
