package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChipTransitionHelper {
    public final SharedFlowImpl activityStoppedFromDialogEvent;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow wasActivityRecentlyStoppedFromDialog;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper$createChipFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (OngoingActivityChipModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OngoingActivityChipModel ongoingActivityChipModel = (OngoingActivityChipModel) this.L$0;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return z ? new OngoingActivityChipModel.Inactive(2) : ongoingActivityChipModel;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper$onActivityStoppedFromDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07851 extends SuspendLambda implements Function2 {
        int label;

        public C07851(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ChipTransitionHelper.this.new C07851(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07851) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            SharedFlowImpl sharedFlowImpl = ChipTransitionHelper.this.activityStoppedFromDialogEvent;
            this.label = 1;
            return sharedFlowImpl.emit(unit, this) == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    public ChipTransitionHelper(CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this.activityStoppedFromDialogEvent = sharedFlowImplMutableSharedFlow$default;
        this.wasActivityRecentlyStoppedFromDialog = FlowKt.stateIn(FlowKt.transformLatest(sharedFlowImplMutableSharedFlow$default, new ChipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1(3, null)), coroutineScope, SharingStarted.Companion.Lazily, Boolean.FALSE);
    }

    public final ReadonlyStateFlow createChipFlow(ReadonlyStateFlow readonlyStateFlow) {
        return FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow, this.wasActivityRecentlyStoppedFromDialog, new AnonymousClass1(3, null)), this.scope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new OngoingActivityChipModel.Inactive(3));
    }

    public final void onActivityStoppedFromDialog() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C07851(null), 7);
    }
}
