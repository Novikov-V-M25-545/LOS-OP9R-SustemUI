package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ShortcutHelperViewModel$shortcutsUiState$1 extends SuspendLambda implements Function4 {
    int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ShortcutHelperViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperViewModel$shortcutsUiState$1(ShortcutHelperViewModel shortcutHelperViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = shortcutHelperViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ShortcutHelperViewModel$shortcutsUiState$1 shortcutHelperViewModel$shortcutsUiState$1 = new ShortcutHelperViewModel$shortcutsUiState$1(this.this$0, (Continuation) obj4);
        shortcutHelperViewModel$shortcutsUiState$1.L$0 = (String) obj;
        shortcutHelperViewModel$shortcutsUiState$1.L$1 = (List) obj2;
        shortcutHelperViewModel$shortcutsUiState$1.Z$0 = zBooleanValue;
        return shortcutHelperViewModel$shortcutsUiState$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0308  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$shortcutsUiState$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
