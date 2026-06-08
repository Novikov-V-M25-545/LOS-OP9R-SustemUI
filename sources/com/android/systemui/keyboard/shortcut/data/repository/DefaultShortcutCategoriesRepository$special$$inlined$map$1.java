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
public final class DefaultShortcutCategoriesRepository$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ShortcutCategoriesUtils $shortcutCategoriesUtils$inlined;
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ DefaultShortcutCategoriesRepository this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ShortcutCategoriesUtils $shortcutCategoriesUtils$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DefaultShortcutCategoriesRepository this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            int I$3;
            int I$4;
            Object L$0;
            Object L$1;
            Object L$10;
            Object L$11;
            Object L$12;
            Object L$13;
            Object L$14;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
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

        /* JADX WARN: Code restructure failed: missing block: B:66:0x0275, code lost:
        
            if (r0.emit(r1, r4) == r5) goto L67;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00da  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0141  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01db  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x022b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x011b -> B:29:0x0125). Please report as a decompilation issue!!! */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r28, kotlin.coroutines.Continuation r29) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 635
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
        DefaultShortcutCategoriesRepository defaultShortcutCategoriesRepository = this.this$0;
        ShortcutCategoriesUtils shortcutCategoriesUtils = this.$shortcutCategoriesUtils$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = defaultShortcutCategoriesRepository;
        anonymousClass2.$shortcutCategoriesUtils$inlined = shortcutCategoriesUtils;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
