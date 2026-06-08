package com.android.systemui.keyboard.shortcut.data.repository;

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
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperInputDeviceRepository$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ ShortcutHelperInputDeviceRepository this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ShortcutHelperInputDeviceRepository this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00a4, code lost:
        
            if (r10.emit(r8, r0) != r1) goto L27;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1$2$1 r0 = (com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1$2$1 r0 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L56
                if (r2 == r4) goto L3c
                if (r2 != r3) goto L34
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1$2$1 r8 = (com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto La7
            L34:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3c:
                int r8 = r0.I$0
                java.lang.Object r9 = r0.L$6
                com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState r9 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState) r9
                java.lang.Object r9 = r0.L$5
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r9 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r2 = r0.L$1
                com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1$2$1 r2 = (com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r10)
                goto L89
            L56:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState r9 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState) r9
                boolean r2 = r9 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState.Active
                r6 = 0
                if (r2 == 0) goto L8d
                com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository r8 = r8.this$0
                kotlin.coroutines.CoroutineContext r2 = r8.bgCoroutineContext
                com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$activeInputDevice$1$1 r7 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$activeInputDevice$1$1
                r7.<init>(r8, r9, r5)
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r10
                r0.L$5 = r5
                r0.L$6 = r5
                r0.I$0 = r6
                r0.I$1 = r6
                r0.label = r4
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r7, r0)
                if (r8 != r1) goto L86
                goto La6
            L86:
                r9 = r10
                r10 = r8
                r8 = r6
            L89:
                r6 = r8
                r8 = r10
                r10 = r9
                goto L8e
            L8d:
                r8 = r5
            L8e:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.L$6 = r5
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r8 = r10.emit(r8, r0)
                if (r8 != r1) goto La7
            La6:
                return r1
            La7:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
        ShortcutHelperInputDeviceRepository shortcutHelperInputDeviceRepository = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = shortcutHelperInputDeviceRepository;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
