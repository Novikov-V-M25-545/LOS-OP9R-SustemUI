package com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouterChipInteractor$special$$inlined$map$2 implements Flow {
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ MediaRouterChipInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MediaRouterChipInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor r0 = r7.this$0
                com.android.systemui.log.LogBuffer r0 = r0.logger
                boolean r1 = r9 instanceof com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L17
                r1 = r9
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2$2$1 r1 = (com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L17
                int r2 = r2 - r3
                r1.label = r2
                goto L1c
            L17:
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2$2$1 r1 = new com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2$2$1
                r1.<init>(r9)
            L1c:
                java.lang.Object r9 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L33
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2$2$1 r7 = (com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L87
            L33:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                com.android.systemui.statusbar.policy.CastDevice r8 = (com.android.systemui.statusbar.policy.CastDevice) r8
                r9 = 0
                if (r8 == 0) goto L64
                java.lang.String r8 = r8.name
                java.lang.String r3 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor.TAG
                com.android.systemui.log.core.LogLevel r5 = com.android.systemui.log.core.LogLevel.INFO
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2 r6 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2.INSTANCE
                com.android.systemui.log.core.LogMessage r3 = r0.obtain(r3, r5, r6, r9)
                r5 = r3
                com.android.systemui.log.LogMessageImpl r5 = (com.android.systemui.log.LogMessageImpl) r5
                r5.str1 = r8
                r0.commit(r3)
                com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel$Casting r0 = new com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel$Casting
                r0.<init>()
                r0.deviceName = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L73
            L64:
                java.lang.String r8 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor.TAG
                com.android.systemui.log.core.LogLevel r3 = com.android.systemui.log.core.LogLevel.INFO
                com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2 r5 = com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$mediaRouterCastingState$1$2.INSTANCE$1
                com.android.systemui.log.core.LogMessage r8 = r0.obtain(r8, r3, r5, r9)
                r0.commit(r8)
                com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel$DoingNothing r0 = com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel.DoingNothing.INSTANCE
            L73:
                r1.L$0 = r9
                r1.L$1 = r9
                r1.L$2 = r9
                r1.L$3 = r9
                r8 = 0
                r1.I$0 = r8
                r1.label = r4
                java.lang.Object r7 = r7.emit(r0, r1)
                if (r7 != r2) goto L87
                return r2
            L87:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
        MediaRouterChipInteractor mediaRouterChipInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = mediaRouterChipInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
