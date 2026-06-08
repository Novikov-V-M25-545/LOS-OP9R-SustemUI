package com.android.systemui.util.settings.repository;

import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.util.settings.UserSettingsProxy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UserAwareSettingsRepository {
    public final CoroutineDispatcher backgroundDispatcher;
    public final CoroutineContext bgContext;
    public final UserRepositoryImpl userRepository;
    public final UserSettingsProxy userSettings;

    /* JADX INFO: renamed from: com.android.systemui.util.settings.repository.UserAwareSettingsRepository$getInt$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $defaultValue;
        final /* synthetic */ String $name;
        int label;
        final /* synthetic */ UserAwareSettingsRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, UserAwareSettingsRepository userAwareSettingsRepository, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userAwareSettingsRepository;
            this.$name = str;
            this.$defaultValue = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$defaultValue, this.this$0, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserAwareSettingsRepository userAwareSettingsRepository = this.this$0;
            return new Integer(userAwareSettingsRepository.userSettings.getIntForUser(this.$defaultValue, this.$name, userAwareSettingsRepository.userRepository.getSelectedUserInfo().id));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.repository.UserAwareSettingsRepository$setInt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08392 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ int $value;
        int label;
        final /* synthetic */ UserAwareSettingsRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08392(int i, UserAwareSettingsRepository userAwareSettingsRepository, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userAwareSettingsRepository;
            this.$name = str;
            this.$value = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C08392(this.$value, this.this$0, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08392) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserAwareSettingsRepository userAwareSettingsRepository = this.this$0;
            return Boolean.valueOf(userAwareSettingsRepository.userSettings.putIntForUser(this.$value, this.$name, userAwareSettingsRepository.userRepository.getSelectedUserInfo().id));
        }
    }

    public UserAwareSettingsRepository(UserSettingsProxy userSettingsProxy, UserRepositoryImpl userRepositoryImpl, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        this.userSettings = userSettingsProxy;
        this.userRepository = userRepositoryImpl;
        this.backgroundDispatcher = coroutineDispatcher;
        this.bgContext = coroutineContext;
    }

    public static final UserAwareSettingsRepository$settingObserver$$inlined$map$1 access$settingObserver(UserAwareSettingsRepository userAwareSettingsRepository, String str, int i, Function0 function0) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(userAwareSettingsRepository.userSettings, i, str), new UserAwareSettingsRepository$settingObserver$1(2, null));
        UserAwareSettingsRepository$settingObserver$$inlined$map$1 userAwareSettingsRepository$settingObserver$$inlined$map$1 = new UserAwareSettingsRepository$settingObserver$$inlined$map$1();
        userAwareSettingsRepository$settingObserver$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        userAwareSettingsRepository$settingObserver$$inlined$map$1.$settingsReader$inlined = function0;
        VarHandle.storeStoreFence();
        return userAwareSettingsRepository$settingObserver$$inlined$map$1;
    }

    public final Flow boolSetting(String str, boolean z) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.userRepository.selectedUserInfo, new UserAwareSettingsRepository$boolSetting$$inlined$flatMapLatest$1(null, this, str, z))), this.backgroundDispatcher);
    }

    public final Object getInt(int i, String str, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.bgContext, new AnonymousClass2(i, this, str, null), continuationImpl);
    }

    public final Flow intSetting(int i, String str) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.userRepository.selectedUserInfo, new UserAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1(i, this, str, null))), this.backgroundDispatcher);
    }

    public final Object setInt(String str, int i, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.bgContext, new C08392(i, this, str, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
