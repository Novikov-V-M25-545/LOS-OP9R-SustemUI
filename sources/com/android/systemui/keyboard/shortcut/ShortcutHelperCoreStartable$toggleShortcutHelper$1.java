package com.android.systemui.keyboard.shortcut;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ShortcutHelperCoreStartable$toggleShortcutHelper$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ Integer $deviceId;
    int label;
    final /* synthetic */ ShortcutHelperCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperCoreStartable$toggleShortcutHelper$1(ShortcutHelperCoreStartable shortcutHelperCoreStartable, Integer num, Continuation continuation) {
        super(1, continuation);
        this.this$0 = shortcutHelperCoreStartable;
        this.$deviceId = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ShortcutHelperCoreStartable$toggleShortcutHelper$1(this.this$0, this.$deviceId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ShortcutHelperCoreStartable$toggleShortcutHelper$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r5)
            return r2
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable r5 = r4.this$0
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository r5 = r5.stateRepository
            java.lang.Integer r1 = r4.$deviceId
            r4.label = r3
            kotlinx.coroutines.flow.StateFlowImpl r3 = r5._state
            java.lang.Object r3 = r3.getValue()
            boolean r3 = r3 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState.Inactive
            if (r3 == 0) goto L35
            java.lang.Object r4 = r5.show(r1, r4)
            if (r4 != r0) goto L33
            goto L39
        L33:
            r4 = r2
            goto L39
        L35:
            r5.hide()
            goto L33
        L39:
            if (r4 != r0) goto L3c
            return r0
        L3c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable$toggleShortcutHelper$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
