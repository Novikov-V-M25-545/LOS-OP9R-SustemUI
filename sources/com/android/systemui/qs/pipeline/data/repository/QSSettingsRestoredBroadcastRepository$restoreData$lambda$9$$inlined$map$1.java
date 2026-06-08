package com.android.systemui.qs.pipeline.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 implements Flow {
    public /* synthetic */ Map $firstIntent$inlined;
    public /* synthetic */ MutexImpl $mutex$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSSettingsRestoredBroadcastRepository $this_run$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Map $firstIntent$inlined;
        public /* synthetic */ MutexImpl $mutex$inlined;
        public /* synthetic */ QSSettingsRestoredBroadcastRepository $this_run$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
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

        /* JADX WARN: Code restructure failed: missing block: B:38:0x013f, code lost:
        
            if (r5.emit(r11, r1) == r2) goto L39;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            /*
                Method dump skipped, instruction units count: 329
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                MutexImpl mutexImpl = this.$mutex$inlined;
                Map map = this.$firstIntent$inlined;
                QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository = this.$this_run$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$mutex$inlined = mutexImpl;
                anonymousClass2.$firstIntent$inlined = map;
                anonymousClass2.$this_run$inlined = qSSettingsRestoredBroadcastRepository;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 = (QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                MutexImpl mutexImpl2 = this.$mutex$inlined;
                Map map2 = this.$firstIntent$inlined;
                QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository2 = this.$this_run$inlined;
                QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2();
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$mutex$inlined = mutexImpl2;
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$firstIntent$inlined = map2;
                qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2.$this_run$inlined = qSSettingsRestoredBroadcastRepository2;
                VarHandle.storeStoreFence();
                Object objCollect2 = qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1.collect(qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$mapNotNull$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
