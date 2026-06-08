package com.android.systemui.accessibility.data.repository;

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
public final class UserA11yQsShortcutsRepository$special$$inlined$map$1 implements Flow {
    public /* synthetic */ FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 $this_unsafeTransform$inlined;
    public /* synthetic */ UserA11yQsShortcutsRepository this$0;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ UserA11yQsShortcutsRepository this$0;

        /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r7 instanceof com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1$2$1 r0 = (com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1$2$1 r0 = new com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1$2$1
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
                com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1$2$1 r5 = (com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L95
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                kotlin.Unit r6 = (kotlin.Unit) r6
                com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository r5 = r5.this$0
                int r6 = r5.userId
                com.android.systemui.util.settings.SecureSettings r5 = r5.secureSettings
                java.lang.String r2 = "accessibility_qs_targets"
                com.android.systemui.util.settings.SecureSettingsImpl r5 = (com.android.systemui.util.settings.SecureSettingsImpl) r5
                java.lang.String r5 = r5.getStringForUser(r6, r2)
                if (r5 != 0) goto L50
                java.lang.String r5 = ""
            L50:
                java.lang.String r6 = ":"
                java.lang.String[] r6 = new java.lang.String[]{r6}
                r2 = 6
                java.util.List r5 = kotlin.text.StringsKt.split$default(r5, r6, r2)
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r5 = r5.iterator()
            L64:
                boolean r2 = r5.hasNext()
                if (r2 == 0) goto L7c
                java.lang.Object r2 = r5.next()
                r4 = r2
                java.lang.String r4 = (java.lang.String) r4
                int r4 = r4.length()
                if (r4 != 0) goto L78
                goto L64
            L78:
                r6.add(r2)
                goto L64
            L7c:
                java.util.Set r5 = kotlin.collections.CollectionsKt.toSet(r6)
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r5 = r7.emit(r5, r0)
                if (r5 != r1) goto L95
                return r1
            L95:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this.$this_unsafeTransform$inlined;
        UserA11yQsShortcutsRepository userA11yQsShortcutsRepository = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = userA11yQsShortcutsRepository;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
