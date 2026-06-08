package com.android.systemui.notifications.ui.viewmodel;

import com.android.systemui.scene.shared.model.Scenes;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationsShadeOverlayContentViewModel$onActivated$2$3$2$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsShadeOverlayContentViewModel$onActivated$2$3$2$1(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationsShadeOverlayContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationsShadeOverlayContentViewModel$onActivated$2$3$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationsShadeOverlayContentViewModel$onActivated$2$3$2$1 notificationsShadeOverlayContentViewModel$onActivated$2$3$2$1 = (NotificationsShadeOverlayContentViewModel$onActivated$2$3$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        notificationsShadeOverlayContentViewModel$onActivated$2$3$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.sceneInteractor.snapToScene(Scenes.Shade, "Fold or rotate while on notifications shade", true);
        return Unit.INSTANCE;
    }
}
