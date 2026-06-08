package com.android.systemui.topwindoweffects.data.repository;

import android.app.role.RoleManager;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InvocationEffectPreferencesImpl {
    public String activeAssistant;
    public int activeUser;
    public final InvocationEffectPreferencesImpl$special$$inlined$filter$1 activeUserOrAssistantChanged;
    public final CoroutineScope bgScope;
    public final CoroutineContext coroutineContext;
    public final ReadonlyStateFlow isInvocationEffectEnabledByAssistant;
    public final Lazy sharedPreferences$delegate;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = InvocationEffectPreferencesImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = InvocationEffectPreferencesImpl.this;
                InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1 invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1 = new InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1();
                invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1.this$0 = invocationEffectPreferencesImpl;
                VarHandle.storeStoreFence();
                invocationEffectPreferencesImpl.getSharedPreferences().registerOnSharedPreferenceChangeListener(invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1);
                InvocationEffectPreferencesImpl invocationEffectPreferencesImpl2 = InvocationEffectPreferencesImpl.this;
                InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0 invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0 = new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0(i2);
                invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0.f$0 = invocationEffectPreferencesImpl2;
                invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0.f$1 = invocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InvocationEffectPreferencesImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(InvocationEffectPreferencesImpl.this.isInvocationEffectEnabledByAssistant());
        }
    }

    public InvocationEffectPreferencesImpl(Context context, CoroutineScope coroutineScope, UserRepositoryImpl userRepositoryImpl, RoleManager roleManager, Executor executor, CoroutineContext coroutineContext) {
        this.bgScope = coroutineScope;
        this.userRepository = userRepositoryImpl;
        this.coroutineContext = coroutineContext;
        InvocationEffectPreferencesImpl$$ExternalSyntheticLambda0 invocationEffectPreferencesImpl$$ExternalSyntheticLambda0 = new InvocationEffectPreferencesImpl$$ExternalSyntheticLambda0();
        invocationEffectPreferencesImpl$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.sharedPreferences$delegate = LazyKt__LazyJVMKt.lazy(invocationEffectPreferencesImpl$$ExternalSyntheticLambda0);
        this.activeUser = ((SelectedUserModel) userRepositoryImpl.selectedUser.$$delegate_0.getValue()).userInfo.getUserHandle().getIdentifier();
        String str = (String) CollectionsKt.firstOrNull(roleManager.getRoleHoldersAsUser("android.app.role.ASSISTANT", ((SelectedUserModel) userRepositoryImpl.selectedUser.$$delegate_0.getValue()).userInfo.getUserHandle()));
        this.activeAssistant = str == null ? "" : str;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1(roleManager, executor, this, null)), coroutineContext), userRepositoryImpl.selectedUser, new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$2(this, roleManager, null));
        InvocationEffectPreferencesImpl$special$$inlined$filter$1 invocationEffectPreferencesImpl$special$$inlined$filter$1 = new InvocationEffectPreferencesImpl$special$$inlined$filter$1();
        invocationEffectPreferencesImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        this.activeUserOrAssistantChanged = invocationEffectPreferencesImpl$special$$inlined$filter$1;
        this.isInvocationEffectEnabledByAssistant = FlowKt.stateIn(LatestConflatedKt.mapLatestConflated(FlowKt.merge(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), coroutineContext), invocationEffectPreferencesImpl$special$$inlined$filter$1), new AnonymousClass2(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(isInvocationEffectEnabledByAssistant()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final long getInwardAnimationPaddingDurationMillis() {
        Object string = null;
        string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt("invocation_effect_animation_in_duration_padding_ms", ((Integer) 450L).intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong("invocation_effect_animation_in_duration_padding_ms", 450L));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean("invocation_effect_animation_in_duration_padding_ms", ((Boolean) 450L).booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString("invocation_effect_animation_in_duration_padding_ms", (String) 450L);
            }
        } catch (ClassCastException unused) {
        }
        if (string == null) {
            string = 450L;
        }
        ?? r2 = 450L;
        if (isCurrentUserAndAssistantPersisted()) {
            r2 = (Long) string;
        }
        return r2.longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final long getOutwardAnimationDurationMillis() {
        Object string = null;
        string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt("invocation_effect_animation_out_duration_ms", ((Integer) 400L).intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong("invocation_effect_animation_out_duration_ms", 400L));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean("invocation_effect_animation_out_duration_ms", ((Boolean) 400L).booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString("invocation_effect_animation_out_duration_ms", (String) 400L);
            }
        } catch (ClassCastException unused) {
        }
        if (string == null) {
            string = 400L;
        }
        ?? r2 = 400L;
        if (isCurrentUserAndAssistantPersisted()) {
            r2 = (Long) string;
        }
        return r2.longValue();
    }

    public final String getSavedAssistant() {
        Object string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt("persisted_for_assistant", ((Integer) "").intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong("persisted_for_assistant", ((Long) "").longValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean("persisted_for_assistant", ((Boolean) "").booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString("persisted_for_assistant", "");
            }
        } catch (ClassCastException unused) {
        }
        return (String) (string != null ? string : "");
    }

    public final int getSavedUserId() {
        Object objValueOf = Integer.valueOf(ConstraintSet.Layout.UNSET_GONE_MARGIN);
        Object string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt("persisted_for_user", ConstraintSet.Layout.UNSET_GONE_MARGIN));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong("persisted_for_user", ((Long) objValueOf).longValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean("persisted_for_user", ((Boolean) objValueOf).booleanValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString("persisted_for_user", (String) objValueOf);
            }
        } catch (ClassCastException unused) {
        }
        if (string != null) {
            objValueOf = string;
        }
        return ((Integer) objValueOf).intValue();
    }

    public final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences$delegate.getValue();
    }

    public final boolean isCurrentUserAndAssistantPersisted() {
        return this.activeUser == getSavedUserId() && Intrinsics.areEqual(this.activeAssistant, getSavedAssistant());
    }

    public final boolean isInvocationEffectEnabledByAssistant() {
        return isInvocationEffectEnabledInPreferences() && this.activeAssistant.length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isInvocationEffectEnabledInPreferences() {
        Object obj = Boolean.FALSE;
        Object string = null;
        string = null;
        try {
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                string = Integer.valueOf(getSharedPreferences().getInt("is_invocation_effect_enabled", ((Integer) obj).intValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                string = Long.valueOf(getSharedPreferences().getLong("is_invocation_effect_enabled", ((Long) obj).longValue()));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                string = Boolean.valueOf(getSharedPreferences().getBoolean("is_invocation_effect_enabled", false));
            } else if (orCreateKotlinClass.equals(Reflection.getOrCreateKotlinClass(String.class))) {
                string = getSharedPreferences().getString("is_invocation_effect_enabled", (String) obj);
            }
        } catch (ClassCastException unused) {
        }
        if (string == null) {
            string = obj;
        }
        Boolean bool = obj;
        if (isCurrentUserAndAssistantPersisted()) {
            bool = (Boolean) string;
        }
        return bool.booleanValue();
    }
}
