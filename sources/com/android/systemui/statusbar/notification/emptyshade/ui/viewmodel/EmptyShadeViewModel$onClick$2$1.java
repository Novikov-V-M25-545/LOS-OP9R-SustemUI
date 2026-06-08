package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import android.content.Intent;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.policy.domain.model.ActiveZenModes;
import com.android.systemui.statusbar.policy.domain.model.ZenModeInfo;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EmptyShadeViewModel$onClick$2$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        EmptyShadeViewModel$onClick$2$1 emptyShadeViewModel$onClick$2$1 = new EmptyShadeViewModel$onClick$2$1(3, (Continuation) obj3);
        emptyShadeViewModel$onClick$2$1.L$0 = (ActiveZenModes) obj;
        emptyShadeViewModel$onClick$2$1.Z$0 = zBooleanValue;
        return emptyShadeViewModel$onClick$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveZenModes activeZenModes = (ActiveZenModes) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ZenModeInfo zenModeInfo = activeZenModes.main;
        if (zenModeInfo == null) {
            return z ? new NotificationActivityStarter.SettingsIntent(new Intent("android.settings.NOTIFICATION_HISTORY"), Collections.singletonList(new Intent("android.settings.NOTIFICATION_SETTINGS")), (Integer) null) : new NotificationActivityStarter.SettingsIntent(new Intent("android.settings.NOTIFICATION_SETTINGS"), (Integer) null, 2);
        }
        if (activeZenModes.count == 1) {
            return new NotificationActivityStarter.SettingsIntent(new Intent("android.settings.AUTOMATIC_ZEN_RULE_SETTINGS").putExtra("android.provider.extra.AUTOMATIC_ZEN_RULE_ID", zenModeInfo.id), Collections.singletonList(new Intent("android.settings.ZEN_MODE_SETTINGS")), (Integer) null);
        }
        return new NotificationActivityStarter.SettingsIntent(new Intent("android.settings.ZEN_MODE_SETTINGS"), (Integer) null, 2);
    }
}
