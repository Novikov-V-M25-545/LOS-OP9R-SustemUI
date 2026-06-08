package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.graphics.Bitmap;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HandleMenu$createHandleMenu$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ HandleMenu.HandleMenuView $handleMenuView;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HandleMenu this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandleMenu$createHandleMenu$1(HandleMenu handleMenu, HandleMenu.HandleMenuView handleMenuView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = handleMenu;
        this.$handleMenuView = handleMenuView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HandleMenu$createHandleMenu$1 handleMenu$createHandleMenu$1 = new HandleMenu$createHandleMenu$1(this.this$0, this.$handleMenuView, continuation);
        handleMenu$createHandleMenu$1.L$0 = obj;
        return handleMenu$createHandleMenu$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HandleMenu$createHandleMenu$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                return unit;
            }
            HandleMenu handleMenu = this.this$0;
            WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = handleMenu.taskResourceLoader;
            ActivityManager.RunningTaskInfo runningTaskInfo = handleMenu.taskInfo;
            this.L$0 = null;
            this.label = 1;
            obj = ((WindowDecorTaskResourceLoaderImpl) windowDecorTaskResourceLoader).getNameAndHeaderIcon(runningTaskInfo, (SuspendLambda) this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        CharSequence charSequence = (CharSequence) pair.component1();
        Bitmap bitmap = (Bitmap) pair.component2();
        this.$handleMenuView.appNameView.setText(charSequence);
        this.$handleMenuView.appIconView.setImageBitmap(bitmap);
        return unit;
    }
}
