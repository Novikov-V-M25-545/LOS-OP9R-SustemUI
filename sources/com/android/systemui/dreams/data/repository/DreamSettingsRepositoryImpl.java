package com.android.systemui.dreams.data.repository;

import android.content.res.Resources;
import com.android.systemui.dreams.shared.model.WhenToDream;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamSettingsRepositoryImpl {
    public final CoroutineDispatcher bgDispatcher;
    public final Lazy dreamsActivatedOnDockByDefault$delegate;
    public final Lazy dreamsActivatedOnPosturedByDefault$delegate;
    public final Lazy dreamsActivatedOnSleepByDefault$delegate;
    public final Lazy dreamsEnabledByDefault$delegate;
    public final Resources resources;
    public final UserAwareSecureSettingsRepository secureSettingsRepository;

    /* JADX INFO: renamed from: com.android.systemui.dreams.data.repository.DreamSettingsRepositoryImpl$getWhenToDreamState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DreamSettingsRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return FlowKt.flowOf(WhenToDream.NEVER);
            }
            DreamSettingsRepositoryImpl dreamSettingsRepositoryImpl = DreamSettingsRepositoryImpl.this;
            UserAwareSecureSettingsRepository userAwareSecureSettingsRepository = dreamSettingsRepositoryImpl.secureSettingsRepository;
            return FlowKt.flowOn(FlowKt.combine(userAwareSecureSettingsRepository.boolSetting("screensaver_activate_on_sleep", ((Boolean) dreamSettingsRepositoryImpl.dreamsActivatedOnSleepByDefault$delegate.getValue()).booleanValue()), userAwareSecureSettingsRepository.boolSetting("screensaver_activate_on_dock", ((Boolean) dreamSettingsRepositoryImpl.dreamsActivatedOnDockByDefault$delegate.getValue()).booleanValue()), userAwareSecureSettingsRepository.boolSetting("screensaver_activate_on_postured", ((Boolean) dreamSettingsRepositoryImpl.dreamsActivatedOnPosturedByDefault$delegate.getValue()).booleanValue()), new DreamSettingsRepositoryImpl$getWhenToDreamSetting$1(4, null)), dreamSettingsRepositoryImpl.bgDispatcher);
        }
    }

    public DreamSettingsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, Resources resources, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository) {
        this.bgDispatcher = coroutineDispatcher;
        this.resources = resources;
        this.secureSettingsRepository = userAwareSecureSettingsRepository;
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(0);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsEnabledByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda0);
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda02 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(1);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsActivatedOnSleepByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda02);
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda03 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(2);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsActivatedOnDockByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda03);
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda04 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(3);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsActivatedOnPosturedByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda04);
    }

    public final Flow getWhenToDreamState() {
        Flow flowBoolSetting = this.secureSettingsRepository.boolSetting("screensaver_enabled", ((Boolean) this.dreamsEnabledByDefault$delegate.getValue()).booleanValue());
        CoroutineDispatcher coroutineDispatcher = this.bgDispatcher;
        return FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(FlowKt.flowOn(flowBoolSetting, coroutineDispatcher), new AnonymousClass1(null)), coroutineDispatcher);
    }
}
