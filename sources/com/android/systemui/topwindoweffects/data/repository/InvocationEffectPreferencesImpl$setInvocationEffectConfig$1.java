package com.android.systemui.topwindoweffects.data.repository;

import android.content.SharedPreferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class InvocationEffectPreferencesImpl$setInvocationEffectConfig$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InvocationEffectPreferences$Config $config;
    final /* synthetic */ boolean $saveActiveUserAndAssistant;
    int label;
    final /* synthetic */ InvocationEffectPreferencesImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvocationEffectPreferencesImpl$setInvocationEffectConfig$1(InvocationEffectPreferencesImpl invocationEffectPreferencesImpl, boolean z, InvocationEffectPreferences$Config invocationEffectPreferences$Config, Continuation continuation) {
        super(2, continuation);
        this.this$0 = invocationEffectPreferencesImpl;
        this.$saveActiveUserAndAssistant = z;
        this.$config = invocationEffectPreferences$Config;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new InvocationEffectPreferencesImpl$setInvocationEffectConfig$1(this.this$0, this.$saveActiveUserAndAssistant, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InvocationEffectPreferencesImpl$setInvocationEffectConfig$1 invocationEffectPreferencesImpl$setInvocationEffectConfig$1 = (InvocationEffectPreferencesImpl$setInvocationEffectConfig$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        invocationEffectPreferencesImpl$setInvocationEffectConfig$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SharedPreferences sharedPreferences = this.this$0.getSharedPreferences();
        boolean z = this.$saveActiveUserAndAssistant;
        InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = this.this$0;
        InvocationEffectPreferences$Config invocationEffectPreferences$Config = this.$config;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (z) {
            editorEdit.putString("persisted_for_assistant", invocationEffectPreferencesImpl.activeAssistant);
            editorEdit.putInt("persisted_for_user", invocationEffectPreferencesImpl.activeUser);
        }
        boolean z2 = invocationEffectPreferences$Config.isEnabled;
        long j = invocationEffectPreferences$Config.outwardsEffectDuration;
        long j2 = invocationEffectPreferences$Config.inwardsEffectDurationPadding;
        if (z2 != invocationEffectPreferencesImpl.isInvocationEffectEnabledInPreferences()) {
            editorEdit.putBoolean("is_invocation_effect_enabled", invocationEffectPreferences$Config.isEnabled);
        }
        if (j2 != invocationEffectPreferencesImpl.getInwardAnimationPaddingDurationMillis()) {
            if (0 > j2 || j2 >= 1001) {
                j2 = 450;
            }
            editorEdit.putLong("invocation_effect_animation_in_duration_padding_ms", j2);
        }
        if (j != invocationEffectPreferencesImpl.getOutwardAnimationDurationMillis()) {
            if (100 > j || j >= 1001) {
                j = 400;
            }
            editorEdit.putLong("invocation_effect_animation_out_duration_ms", j);
        }
        editorEdit.apply();
        return Unit.INSTANCE;
    }
}
