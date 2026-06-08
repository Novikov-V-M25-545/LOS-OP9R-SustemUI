package com.android.systemui.accessibility.data.repository;

import android.content.ComponentName;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $targetName;
    int label;
    final /* synthetic */ AccessibilityShortcutsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1(AccessibilityShortcutsRepositoryImpl accessibilityShortcutsRepositoryImpl, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = accessibilityShortcutsRepositoryImpl;
        this.$targetName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1(this.this$0, this.$targetName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.accessibilityManager.getInstalledServiceInfoWithComponentName(ComponentName.unflattenFromString(this.$targetName));
    }
}
