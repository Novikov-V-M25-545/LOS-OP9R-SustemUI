package com.android.systemui.statusbar.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class KeyguardStatusBarViewModel$isVisible$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    public KeyguardStatusBarViewModel$isVisible$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        KeyguardStatusBarViewModel$isVisible$1 keyguardStatusBarViewModel$isVisible$1 = new KeyguardStatusBarViewModel$isVisible$1((Continuation) obj6);
        keyguardStatusBarViewModel$isVisible$1.Z$0 = zBooleanValue;
        keyguardStatusBarViewModel$isVisible$1.L$0 = (SceneKey) obj2;
        keyguardStatusBarViewModel$isVisible$1.L$1 = (Set) obj3;
        keyguardStatusBarViewModel$isVisible$1.Z$1 = zBooleanValue2;
        keyguardStatusBarViewModel$isVisible$1.Z$2 = zBooleanValue3;
        return keyguardStatusBarViewModel$isVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        SceneKey sceneKey = (SceneKey) this.L$0;
        Set set = (Set) this.L$1;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf((z || !Intrinsics.areEqual(sceneKey, Scenes.Lockscreen) || set.contains(Overlays.NotificationsShade) || set.contains(Overlays.QuickSettingsShade) || set.contains(Overlays.Bouncer) || z2 || z3) ? false : true);
    }
}
