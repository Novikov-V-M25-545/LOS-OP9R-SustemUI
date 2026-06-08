package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TileListenerKt$TileListener$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $listeningEnabled;
    final /* synthetic */ List $tiles;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ List $tiles;
        public /* synthetic */ Object $token;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            List<TileViewModel> list = this.$tiles;
            Object obj2 = this.$token;
            for (TileViewModel tileViewModel : list) {
                if (zBooleanValue) {
                    tileViewModel.tile.setListening(obj2, true);
                } else {
                    tileViewModel.tile.setListening(obj2, false);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileListenerKt$TileListener$1$1(List list, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$tiles = list;
        this.$listeningEnabled = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileListenerKt$TileListener$1$1(this.$tiles, this.$listeningEnabled, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileListenerKt$TileListener$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[LOOP:0: B:18:0x0052->B:20:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[LOOP:1: B:26:0x0071->B:28:0x0077, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L12
            java.lang.Object r0 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L10
            goto L4c
        L10:
            r8 = move-exception
            goto L6b
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = new java.lang.Object
            r8.<init>()
            kotlin.jvm.functions.Function0 r1 = r7.$listeningEnabled     // Catch: java.lang.Throwable -> L67
            com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L67
            r4.<init>()     // Catch: java.lang.Throwable -> L67
            r4.f$0 = r1     // Catch: java.lang.Throwable -> L67
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L67
            kotlinx.coroutines.flow.SafeFlow r1 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r4)     // Catch: java.lang.Throwable -> L67
            com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$2 r4 = new com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$2     // Catch: java.lang.Throwable -> L67
            java.util.List r5 = r7.$tiles     // Catch: java.lang.Throwable -> L67
            r4.<init>()     // Catch: java.lang.Throwable -> L67
            r4.$tiles = r5     // Catch: java.lang.Throwable -> L67
            r4.$token = r8     // Catch: java.lang.Throwable -> L67
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L67
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L67
            r7.label = r3     // Catch: java.lang.Throwable -> L67
            java.lang.Object r1 = r1.collect(r4, r7)     // Catch: java.lang.Throwable -> L67
            if (r1 != r0) goto L4b
            return r0
        L4b:
            r0 = r8
        L4c:
            java.util.List r7 = r7.$tiles
            java.util.Iterator r7 = r7.iterator()
        L52:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L64
            java.lang.Object r8 = r7.next()
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r8 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r8
            com.android.systemui.plugins.qs.QSTile r8 = r8.tile
            r8.setListening(r0, r2)
            goto L52
        L64:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L67:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L6b:
            java.util.List r7 = r7.$tiles
            java.util.Iterator r7 = r7.iterator()
        L71:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L83
            java.lang.Object r1 = r7.next()
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r1 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r1
            com.android.systemui.plugins.qs.QSTile r1 = r1.tile
            r1.setListening(r0, r2)
            goto L71
        L83:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
