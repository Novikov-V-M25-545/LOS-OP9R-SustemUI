package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ StatusBarNotificationChipsInteractor $notifChipsInteractor;
    final /* synthetic */ String $notificationKey;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3(StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, String str, Continuation continuation) {
        super(2, continuation);
        this.$notifChipsInteractor = statusBarNotificationChipsInteractor;
        this.$notificationKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3(this.$notifChipsInteractor, this.$notificationKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = this.$notifChipsInteractor;
        String str = this.$notificationKey;
        this.label = 1;
        Object objEmit = statusBarNotificationChipsInteractor._promotedNotificationChipTapEvent.emit(str, this);
        if (objEmit != coroutineSingletons) {
            objEmit = unit;
        }
        return objEmit == coroutineSingletons ? coroutineSingletons : unit;
    }
}
