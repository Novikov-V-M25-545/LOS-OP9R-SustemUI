package com.android.systemui.keyboard.shortcut.ui;

import android.content.Context;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperBottomSheet;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ShortcutHelperDialogStarter$start$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ShortcutHelperDialogStarter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperDialogStarter$start$1$1(ShortcutHelperDialogStarter shortcutHelperDialogStarter, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shortcutHelperDialogStarter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutHelperDialogStarter$start$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShortcutHelperDialogStarter$start$1$1 shortcutHelperDialogStarter$start$1$1 = (ShortcutHelperDialogStarter$start$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        shortcutHelperDialogStarter$start$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ShortcutHelperDialogStarter shortcutHelperDialogStarter = this.this$0;
        SystemUIDialogFactory systemUIDialogFactory = shortcutHelperDialogStarter.dialogFactory;
        float f = ShortcutHelperBottomSheet.LargeScreenWidthLandscape;
        Context context = shortcutHelperDialogStarter.displayContext;
        ShortcutHelperDialogStarter$$ExternalSyntheticLambda0 shortcutHelperDialogStarter$$ExternalSyntheticLambda0 = new ShortcutHelperDialogStarter$$ExternalSyntheticLambda0();
        shortcutHelperDialogStarter$$ExternalSyntheticLambda0.f$0 = shortcutHelperDialogStarter;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default = SystemUIDialogFactoryExtKt.m2582createBottomSheet6ZxE2Lo$default(systemUIDialogFactory, context, ComposableLambdaKt.composableLambdaInstance(-1030814093, true, shortcutHelperDialogStarter$$ExternalSyntheticLambda0), false, f, 22);
        componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default.show();
        shortcutHelperDialogStarter.dialog = componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default;
        return Unit.INSTANCE;
    }
}
