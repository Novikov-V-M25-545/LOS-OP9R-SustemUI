package androidx.compose.material3;

import androidx.compose.ui.platform.AccessibilityManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SnackbarHostKt$SnackbarHost$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AccessibilityManager $accessibilityManager;
    final /* synthetic */ SnackbarData $currentSnackbarData;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$SnackbarHost$1$1(SnackbarData snackbarData, AccessibilityManager accessibilityManager, Continuation continuation) {
        super(2, continuation);
        this.$currentSnackbarData = snackbarData;
        this.$accessibilityManager = accessibilityManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SnackbarHostKt$SnackbarHost$1$1(this.$currentSnackbarData, this.$accessibilityManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnackbarHostKt$SnackbarHost$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r11)
            goto L73
        Le:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L16:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.material3.SnackbarData r11 = r10.$currentSnackbarData
            if (r11 == 0) goto L84
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r11 = (androidx.compose.material3.SnackbarHostState.SnackbarDataImpl) r11
            com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon r11 = r11.visuals
            androidx.compose.material3.SnackbarDuration r1 = r11.duration
            java.lang.String r11 = r11.actionLabel
            if (r11 == 0) goto L29
            r11 = r2
            goto L2a
        L29:
            r11 = 0
        L2a:
            androidx.compose.ui.platform.AccessibilityManager r3 = r10.$accessibilityManager
            int r1 = r1.ordinal()
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 == 0) goto L47
            if (r1 == r2) goto L44
            r6 = 2
            if (r1 != r6) goto L3e
            r6 = r4
            goto L49
        L3e:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L44:
            r6 = 10000(0x2710, double:4.9407E-320)
            goto L49
        L47:
            r6 = 4000(0xfa0, double:1.9763E-320)
        L49:
            if (r3 != 0) goto L4c
            goto L55
        L4c:
            androidx.compose.ui.platform.AndroidAccessibilityManager r3 = (androidx.compose.ui.platform.AndroidAccessibilityManager) r3
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 < 0) goto L57
        L55:
            r4 = r6
            goto L6a
        L57:
            if (r11 == 0) goto L5b
            r11 = 7
            goto L5c
        L5b:
            r11 = 3
        L5c:
            android.view.accessibility.AccessibilityManager r1 = r3.accessibilityManager
            int r3 = (int) r6
            int r11 = r1.getRecommendedTimeoutMillis(r3, r11)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r11 != r1) goto L69
            goto L6a
        L69:
            long r4 = (long) r11
        L6a:
            r10.label = r2
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r4, r10)
            if (r11 != r0) goto L73
            return r0
        L73:
            androidx.compose.material3.SnackbarData r10 = r10.$currentSnackbarData
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r10 = (androidx.compose.material3.SnackbarHostState.SnackbarDataImpl) r10
            kotlinx.coroutines.CancellableContinuationImpl r10 = r10.continuation
            boolean r11 = r10.isActive()
            if (r11 == 0) goto L84
            androidx.compose.material3.SnackbarResult r11 = androidx.compose.material3.SnackbarResult.Dismissed
            r10.resumeWith(r11)
        L84:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
