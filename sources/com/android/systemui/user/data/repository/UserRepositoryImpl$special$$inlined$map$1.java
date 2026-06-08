package com.android.systemui.user.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserRepositoryImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ UserRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
        
            if (r8.emit(r9, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L55
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1$2$1 r7 = (com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L9e
            L33:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3b:
                int r7 = r0.I$0
                java.lang.Object r8 = r0.L$6
                kotlin.Unit r8 = (kotlin.Unit) r8
                java.lang.Object r8 = r0.L$5
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                java.lang.Object r8 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r2 = r0.L$1
                com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1$2$1 r2 = (com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r9)
                goto L85
            L55:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                kotlin.Unit r8 = (kotlin.Unit) r8
                com.android.systemui.user.data.repository.UserRepositoryImpl r7 = r7.this$0
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r9
                r0.L$5 = r5
                r0.L$6 = r5
                r8 = 0
                r0.I$0 = r8
                r0.I$1 = r8
                r0.label = r4
                kotlinx.coroutines.CoroutineDispatcher r2 = r7.backgroundDispatcher
                com.android.systemui.user.data.repository.UserRepositoryImpl$getSettings$2 r4 = new com.android.systemui.user.data.repository.UserRepositoryImpl$getSettings$2
                r4.<init>(r7, r5)
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
                if (r7 != r1) goto L81
                goto L9d
            L81:
                r6 = r9
                r9 = r7
                r7 = r8
                r8 = r6
            L85:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.L$6 = r5
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r7 = r8.emit(r9, r0)
                if (r7 != r1) goto L9e
            L9d:
                return r1
            L9e:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ UserRepositoryImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                UserRepositoryImpl userRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = userRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$12 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                UserRepositoryImpl userRepositoryImpl2 = this.this$0;
                UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2 userRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2 = new UserRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2();
                userRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                userRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2.this$0 = userRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$12.collect(userRepositoryImpl$isPolicyManagerLogoutEnabled$1$invokeSuspend$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                ReadonlyStateFlow readonlyStateFlow = (ReadonlyStateFlow) this.$this_unsafeTransform$inlined;
                UserRepositoryImpl userRepositoryImpl3 = this.this$0;
                UserRepositoryImpl$special$$inlined$map$3$2 userRepositoryImpl$special$$inlined$map$3$2 = new UserRepositoryImpl$special$$inlined$map$3$2();
                userRepositoryImpl$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                userRepositoryImpl$special$$inlined$map$3$2.this$0 = userRepositoryImpl3;
                VarHandle.storeStoreFence();
                Object objCollect3 = readonlyStateFlow.$$delegate_0.collect(userRepositoryImpl$special$$inlined$map$3$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
