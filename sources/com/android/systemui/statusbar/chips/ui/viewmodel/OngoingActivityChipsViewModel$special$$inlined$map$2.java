package com.android.systemui.statusbar.chips.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingActivityChipsViewModel$special$$inlined$map$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ OngoingActivityChipsViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ OngoingActivityChipsViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2$2$1 r0 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2$2$1 r0 = new com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2$2$1 r5 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto La8
            L30:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                com.android.systemui.util.kotlin.WithPrev r6 = (com.android.systemui.util.kotlin.WithPrev) r6
                java.lang.Object r7 = r6.previousValue
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel r7 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel) r7
                java.lang.Object r6 = r6.newValue
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel r6 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel) r6
                java.lang.String r2 = com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.TAG
                boolean r2 = r7 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Active
                r4 = 3
                if (r2 == 0) goto L85
                boolean r2 = r6 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Inactive
                if (r2 == 0) goto L85
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel$Active r7 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Active) r7
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$ChipType r7 = r7.type
                int r7 = r7.ordinal()
                if (r7 == 0) goto L80
                if (r7 == r3) goto L7b
                r2 = 2
                if (r7 == r2) goto L76
                if (r7 == r4) goto L71
                r2 = 4
                if (r7 != r2) goto L6b
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel$Inactive r6 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Inactive) r6
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r6 = r6.notifs
                goto L93
            L6b:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            L71:
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel$Inactive r6 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Inactive) r6
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r6 = r6.call
                goto L93
            L76:
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel$Inactive r6 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Inactive) r6
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r6 = r6.castToOtherDevice
                goto L93
            L7b:
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel$Inactive r6 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Inactive) r6
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r6 = r6.shareToApp
                goto L93
            L80:
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel$Inactive r6 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Inactive) r6
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r6 = r6.screenRecord
                goto L93
            L85:
                boolean r7 = r6 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Active
                if (r7 == 0) goto L8e
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$InternalChipModel$Active r6 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.InternalChipModel.Active) r6
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r6 = r6.model
                goto L93
            L8e:
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r6 = new com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive
                r6.<init>(r4)
            L93:
                r7 = 0
                r0.L$0 = r7
                r0.L$1 = r7
                r0.L$2 = r7
                r0.L$3 = r7
                r7 = 0
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r5 = r5.emit(r6, r0)
                if (r5 != r1) goto La8
                return r1
            La8:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ OngoingActivityChipsViewModel$special$$inlined$map$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                SafeFlow safeFlow = (SafeFlow) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = safeFlow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                OngoingActivityChipsViewModel$special$$inlined$map$7 ongoingActivityChipsViewModel$special$$inlined$map$7 = (OngoingActivityChipsViewModel$special$$inlined$map$7) this.$this_unsafeTransform$inlined;
                OngoingActivityChipsViewModel ongoingActivityChipsViewModel = this.this$0;
                OngoingActivityChipsViewModel$special$$inlined$map$10$2 ongoingActivityChipsViewModel$special$$inlined$map$10$2 = new OngoingActivityChipsViewModel$special$$inlined$map$10$2();
                ongoingActivityChipsViewModel$special$$inlined$map$10$2.$this_unsafeFlow = flowCollector;
                ongoingActivityChipsViewModel$special$$inlined$map$10$2.this$0 = ongoingActivityChipsViewModel;
                VarHandle.storeStoreFence();
                Object objCollect2 = ongoingActivityChipsViewModel$special$$inlined$map$7.collect(ongoingActivityChipsViewModel$special$$inlined$map$10$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = (FlowKt__ZipKt$combine$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                OngoingActivityChipsViewModel$special$$inlined$map$4$2 ongoingActivityChipsViewModel$special$$inlined$map$4$2 = new OngoingActivityChipsViewModel$special$$inlined$map$4$2();
                ongoingActivityChipsViewModel$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(ongoingActivityChipsViewModel$special$$inlined$map$4$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
