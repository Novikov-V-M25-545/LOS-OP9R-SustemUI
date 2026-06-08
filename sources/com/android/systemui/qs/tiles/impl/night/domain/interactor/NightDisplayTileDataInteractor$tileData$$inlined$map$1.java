package com.android.systemui.qs.tiles.impl.night.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NightDisplayTileDataInteractor$tileData$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ NightDisplayTileDataInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ NightDisplayTileDataInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1 r8 = (com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9b
            L2f:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L37:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                com.android.systemui.accessibility.data.model.NightDisplayState r9 = (com.android.systemui.accessibility.data.model.NightDisplayState) r9
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor r8 = r8.this$0
                int r2 = r9.autoMode
                boolean r4 = r9.isActivated
                java.time.LocalTime r5 = r9.startTime
                java.time.LocalTime r6 = r9.endTime
                boolean r7 = r9.shouldForceAutoMode
                boolean r9 = r9.locationEnabled
                if (r2 == r3) goto L6d
                r8 = 2
                if (r2 == r8) goto L5e
                com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel$AutoModeOff r8 = new com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel$AutoModeOff
                r8.<init>()
                r8.isActivated = r4
                r8.isEnrolledInForcedNightDisplayAutoMode = r7
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L86
            L5e:
                com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel$AutoModeTwilight r8 = new com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel$AutoModeTwilight
                r8.<init>()
                r8.isActivated = r4
                r8.isEnrolledInForcedNightDisplayAutoMode = r7
                r8.isLocationEnabled = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L86
            L6d:
                com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel$AutoModeCustom r9 = new com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel$AutoModeCustom
                com.android.systemui.util.time.DateFormatUtil r8 = r8.dateFormatUtil
                boolean r8 = r8.is24HourFormat()
                r9.<init>()
                r9.isActivated = r4
                r9.isEnrolledInForcedNightDisplayAutoMode = r7
                r9.startTime = r5
                r9.endTime = r6
                r9.is24HourFormat = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                r8 = r9
            L86:
                r9 = 0
                r0.L$0 = r9
                r0.L$1 = r9
                r0.L$2 = r9
                r0.L$3 = r9
                r9 = 0
                r0.I$0 = r9
                r0.label = r3
                java.lang.Object r8 = r10.emit(r8, r0)
                if (r8 != r1) goto L9b
                return r1
            L9b:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        NightDisplayTileDataInteractor nightDisplayTileDataInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = nightDisplayTileDataInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
