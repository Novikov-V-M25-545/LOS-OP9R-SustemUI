package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $block;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$block = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(this.$block, continuation);
        snapshotStateKt__SnapshotFlowKt$snapshotFlow$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Path cross not found for [B:41:0x010e, B:62:0x0172], limit reached: 113 */
    /* JADX WARN: Path cross not found for [B:62:0x0172, B:41:0x010e], limit reached: 113 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0180 A[EDGE_INSN: B:112:0x0180->B:65:0x0180 BREAK  A[LOOP:0: B:40:0x010c->B:87:0x01da], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010e A[Catch: all -> 0x0059, TryCatch #4 {all -> 0x0059, blocks: (B:39:0x010a, B:41:0x010e, B:44:0x0117, B:46:0x012c, B:48:0x013a, B:50:0x0144, B:54:0x0155, B:60:0x016a, B:63:0x0173, B:66:0x0182, B:70:0x019a, B:72:0x01a3, B:84:0x01ce, B:85:0x01d1, B:15:0x0051, B:67:0x018f, B:69:0x0197, B:82:0x01ca, B:83:0x01cd, B:68:0x0193), top: B:107:0x0051, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0182 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #4 {all -> 0x0059, blocks: (B:39:0x010a, B:41:0x010e, B:44:0x0117, B:46:0x012c, B:48:0x013a, B:50:0x0144, B:54:0x0155, B:60:0x016a, B:63:0x0173, B:66:0x0182, B:70:0x019a, B:72:0x01a3, B:84:0x01ce, B:85:0x01d1, B:15:0x0051, B:67:0x018f, B:69:0x0197, B:82:0x01ca, B:83:0x01cd, B:68:0x0193), top: B:107:0x0051, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da A[LOOP:0: B:40:0x010c->B:87:0x01da, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01b9 -> B:76:0x01bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01d2 -> B:77:0x01c0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
