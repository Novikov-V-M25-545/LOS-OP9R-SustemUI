package com.android.systemui.shade.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDisplaysRepositoryImpl$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StatusBarTouchShadeDisplayPolicy $defaultPolicy$inlined;
    public /* synthetic */ Set $policies$inlined;
    public /* synthetic */ FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 $this_unsafeTransform$inlined;
    public /* synthetic */ ShadeDisplaysRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ StatusBarTouchShadeDisplayPolicy $defaultPolicy$inlined;
        public /* synthetic */ Set $policies$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ShadeDisplaysRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy r0 = r8.$defaultPolicy$inlined
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl r1 = r8.this$0
                com.android.systemui.util.settings.GlobalSettings r1 = r1.globalSettings
                boolean r2 = r10 instanceof com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L19
                r2 = r10
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1 r2 = (com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L19
                int r3 = r3 - r4
                r2.label = r3
                goto L1e
            L19:
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1 r2 = new com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1
                r2.<init>(r10)
            L1e:
                java.lang.Object r10 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L3d
                if (r4 != r5) goto L35
                java.lang.Object r8 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r2.L$1
                com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1$2$1 r8 = (com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L8d
            L35:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3d:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                kotlin.Unit r9 = (kotlin.Unit) r9
                r9 = r1
                com.android.systemui.util.settings.GlobalSettingsImpl r9 = (com.android.systemui.util.settings.GlobalSettingsImpl) r9
                android.content.ContentResolver r9 = r9.mContentResolver
                java.lang.String r4 = "shade_display_awareness"
                java.lang.String r9 = android.provider.Settings.Global.getString(r9, r4)
                java.util.Set r8 = r8.$policies$inlined
                java.util.Iterator r8 = r8.iterator()
            L56:
                boolean r6 = r8.hasNext()
                java.lang.String r7 = "status_bar_latest_touch"
                if (r6 == 0) goto L70
                java.lang.Object r6 = r8.next()
                com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy r6 = (com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy) r6
                r6.getClass()
                boolean r7 = r7.equals(r9)
                if (r7 == 0) goto L56
                r0 = r6
                goto L78
            L70:
                r0.getClass()
                com.android.systemui.util.settings.GlobalSettingsImpl r1 = (com.android.systemui.util.settings.GlobalSettingsImpl) r1
                r1.putString(r4, r7)
            L78:
                r8 = 0
                r2.L$0 = r8
                r2.L$1 = r8
                r2.L$2 = r8
                r2.L$3 = r8
                r8 = 0
                r2.I$0 = r8
                r2.label = r5
                java.lang.Object r8 = r10.emit(r0, r2)
                if (r8 != r3) goto L8d
                return r3
            L8d:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this.$this_unsafeTransform$inlined;
        ShadeDisplaysRepositoryImpl shadeDisplaysRepositoryImpl = this.this$0;
        Set set = this.$policies$inlined;
        StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy = this.$defaultPolicy$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = shadeDisplaysRepositoryImpl;
        anonymousClass2.$policies$inlined = set;
        anonymousClass2.$defaultPolicy$inlined = statusBarTouchShadeDisplayPolicy;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
