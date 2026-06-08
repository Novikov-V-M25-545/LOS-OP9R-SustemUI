package com.android.systemui.statusbar.notification.stack.domain.interactor;

import androidx.compose.ui.Alignment;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ DesktopInteractor $desktopInteractor;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1(DesktopInteractor desktopInteractor, Continuation continuation) {
        super(3, continuation);
        this.$desktopInteractor = desktopInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        NotificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1 notificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1 = new NotificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1(this.$desktopInteractor, (Continuation) obj3);
        notificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1.L$0 = (ShadeMode) obj;
        notificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1.Z$0 = zBooleanValue;
        return notificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShadeMode shadeMode = (ShadeMode) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (shadeMode instanceof ShadeMode.Single) {
            return Alignment.Companion.getCenterHorizontally();
        }
        if (shadeMode instanceof ShadeMode.Split) {
            return Alignment.Companion.getEnd();
        }
        if (!(shadeMode instanceof ShadeMode.Dual)) {
            throw new NoWhenBranchMatchedException();
        }
        if (z) {
            return Alignment.Companion.getCenterHorizontally();
        }
        this.$desktopInteractor.getClass();
        return Alignment.Companion.getStart();
    }
}
