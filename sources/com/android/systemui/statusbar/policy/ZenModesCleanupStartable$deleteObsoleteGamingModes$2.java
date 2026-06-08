package com.android.systemui.statusbar.policy;

import android.app.AutomaticZenRule;
import android.content.ComponentName;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ZenModesCleanupStartable$deleteObsoleteGamingModes$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ZenModesCleanupStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZenModesCleanupStartable$deleteObsoleteGamingModes$2(ZenModesCleanupStartable zenModesCleanupStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = zenModesCleanupStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZenModesCleanupStartable$deleteObsoleteGamingModes$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ZenModesCleanupStartable$deleteObsoleteGamingModes$2 zenModesCleanupStartable$deleteObsoleteGamingModes$2 = (ZenModesCleanupStartable$deleteObsoleteGamingModes$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        zenModesCleanupStartable$deleteObsoleteGamingModes$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Set<Map.Entry<String, AutomaticZenRule>> setEntrySet = this.this$0.notificationManager.getAutomaticZenRules().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj2;
            if (!Intrinsics.areEqual(((AutomaticZenRule) entry.getValue()).getPackageName(), "com.android.systemui")) {
                ComponentName configurationActivity = ((AutomaticZenRule) entry.getValue()).getConfigurationActivity();
                if (Intrinsics.areEqual(configurationActivity != null ? configurationActivity.getPackageName() : null, "com.android.systemui")) {
                }
            }
            Set set = ArraysKt.toSet(new String[]{"android-app://com.android.systemui/game-mode-dnd-controller", "android-app://com.android.settings/game-mode-dnd-controller"});
            Uri conditionId = ((AutomaticZenRule) entry.getValue()).getConditionId();
            if (CollectionsKt.contains(set, conditionId != null ? conditionId.toString() : null)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            this.this$0.notificationManager.removeAutomaticZenRule((String) ((Map.Entry) obj3).getKey());
        }
        return Unit.INSTANCE;
    }
}
