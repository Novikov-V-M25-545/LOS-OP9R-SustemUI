package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1 implements Flow {
    public /* synthetic */ TileGridCell $cell$inlined;
    public /* synthetic */ SafeFlow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ TileGridCell $cell$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1$2$1 r7 = (com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L9a
            L30:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r8 = (androidx.compose.foundation.lazy.grid.LazyGridMeasureResult) r8
                java.util.List r8 = r8.visibleItemsInfo
                java.util.Iterator r8 = r8.iterator()
            L45:
                boolean r2 = r8.hasNext()
                r4 = 0
                if (r2 == 0) goto L62
                java.lang.Object r2 = r8.next()
                r5 = r2
                androidx.compose.foundation.lazy.grid.LazyGridItemInfo r5 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r5
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r5 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r5
                java.lang.Object r5 = r5.key
                com.android.systemui.qs.panels.ui.model.TileGridCell r6 = r7.$cell$inlined
                java.lang.String r6 = r6.key
                boolean r5 = r5.equals(r6)
                if (r5 == 0) goto L45
                goto L63
            L62:
                r2 = r4
            L63:
                androidx.compose.foundation.lazy.grid.LazyGridItemInfo r2 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r2
                r7 = 0
                if (r2 == 0) goto L86
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r2 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r2
                int r8 = r2.span
                if (r8 != r3) goto L70
                r8 = r3
                goto L71
            L70:
                r8 = r7
            L71:
                java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
                long r5 = r2.size
                r2 = 32
                long r5 = r5 >> r2
                int r2 = (int) r5
                java.lang.Integer r5 = new java.lang.Integer
                r5.<init>(r2)
                kotlin.Pair r2 = new kotlin.Pair
                r2.<init>(r8, r5)
                goto L87
            L86:
                r2 = r4
            L87:
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r7 = r9.emit(r2, r0)
                if (r7 != r1) goto L9a
                return r1
            L9a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        SafeFlow safeFlow = this.$this_unsafeTransform$inlined;
        TileGridCell tileGridCell = this.$cell$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$cell$inlined = tileGridCell;
        VarHandle.storeStoreFence();
        Object objCollect = safeFlow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
