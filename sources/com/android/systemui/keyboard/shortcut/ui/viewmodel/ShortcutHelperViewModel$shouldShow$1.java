package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ShortcutHelperViewModel$shouldShow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ShortcutHelperViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperViewModel$shouldShow$1(ShortcutHelperViewModel shortcutHelperViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = shortcutHelperViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShortcutHelperViewModel$shouldShow$1 shortcutHelperViewModel$shouldShow$1 = new ShortcutHelperViewModel$shouldShow$1(this.this$0, (Continuation) obj3);
        shortcutHelperViewModel$shouldShow$1.L$0 = (List) obj;
        shortcutHelperViewModel$shouldShow$1.L$1 = (ShortcutHelperState) obj2;
        return shortcutHelperViewModel$shouldShow$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.L$0
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r3.L$1
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState r1 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r3.label
            if (r2 != 0) goto L31
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L2b
            boolean r4 = r1 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState.Active
            if (r4 == 0) goto L1e
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState$Active r1 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState.Active) r1
            goto L1f
        L1e:
            r1 = 0
        L1f:
            if (r1 == 0) goto L2b
            int r4 = r1.displayId
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel r3 = r3.this$0
            int r3 = r3.displayId
            if (r4 != r3) goto L2b
            r3 = 1
            goto L2c
        L2b:
            r3 = 0
        L2c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L31:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$shouldShow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
