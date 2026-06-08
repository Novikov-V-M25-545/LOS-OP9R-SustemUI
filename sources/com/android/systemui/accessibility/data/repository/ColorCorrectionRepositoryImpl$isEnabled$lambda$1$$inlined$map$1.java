package com.android.systemui.accessibility.data.repository;

import android.os.UserHandle;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1 implements Flow {
    public /* synthetic */ FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 $this_unsafeTransform$inlined;
    public /* synthetic */ UserHandle $userHandle$inlined;
    public /* synthetic */ ColorCorrectionRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ UserHandle $userHandle$inlined;
        public /* synthetic */ ColorCorrectionRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r7 instanceof com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1$2$1 r0 = (com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1$2$1 r0 = new com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1$2$1 r5 = (com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6c
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                kotlin.Unit r6 = (kotlin.Unit) r6
                com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl r6 = r5.this$0
                com.android.systemui.util.settings.SecureSettings r6 = r6.secureSettings
                android.os.UserHandle r5 = r5.$userHandle$inlined
                int r5 = r5.getIdentifier()
                r2 = 0
                java.lang.String r4 = "accessibility_display_daltonizer_enabled"
                int r5 = r6.getIntForUser(r2, r4, r5)
                if (r5 != r3) goto L53
                r5 = r3
                goto L54
            L53:
                r5 = r2
            L54:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r5 = r7.emit(r5, r0)
                if (r5 != r1) goto L6c
                return r1
            L6c:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.ColorCorrectionRepositoryImpl$isEnabled$lambda$1$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this.$this_unsafeTransform$inlined;
        ColorCorrectionRepositoryImpl colorCorrectionRepositoryImpl = this.this$0;
        UserHandle userHandle = this.$userHandle$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = colorCorrectionRepositoryImpl;
        anonymousClass2.$userHandle$inlined = userHandle;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
