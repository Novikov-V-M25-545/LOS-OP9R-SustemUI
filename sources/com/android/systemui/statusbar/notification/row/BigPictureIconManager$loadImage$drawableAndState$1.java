package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Icon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BigPictureIconManager$loadImage$drawableAndState$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Icon $icon;
    int label;
    final /* synthetic */ BigPictureIconManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigPictureIconManager$loadImage$drawableAndState$1(BigPictureIconManager bigPictureIconManager, Icon icon, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bigPictureIconManager;
        this.$icon = icon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BigPictureIconManager$loadImage$drawableAndState$1(this.this$0, this.$icon, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BigPictureIconManager$loadImage$drawableAndState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.loadImageSync(this.$icon);
    }
}
