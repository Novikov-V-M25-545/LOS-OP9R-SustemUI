package com.android.systemui.education.domain.interactor;

import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.core.PreferenceDataStore;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.data.repository.UserContextualEducationRepository;
import com.android.systemui.education.data.repository.UserContextualEducationRepository$$ExternalSyntheticLambda0;
import com.android.systemui.education.data.repository.UserContextualEducationRepository$$ExternalSyntheticLambda1;
import com.android.systemui.education.data.repository.UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1;
import com.android.systemui.education.data.repository.UserContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.time.Clock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.properties.NotNullVar;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextualEducationInteractor implements CoreStartable {
    public final CoroutineDispatcher backgroundDispatcher;
    public final CoroutineScope backgroundScope;
    public final Clock clock;
    public final Flow eduDeviceConnectionTimeFlow;
    public final Flow keyboardShortcutTriggered;
    public final UserContextualEducationRepository repository;
    public final SelectedUserInteractor selectedUserInteractor;
    public final Flow backGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.BACK);
    public final Flow homeGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.HOME);
    public final Flow overviewGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.OVERVIEW);
    public final Flow allAppsGestureModelFlow = readEduModelsOnSignalCountChanged(GestureType.ALL_APPS);

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.ContextualEducationInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.ContextualEducationInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01291 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ ContextualEducationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01291(ContextualEducationInteractor contextualEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = contextualEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01291 c01291 = new C01291(this.this$0, continuation);
                c01291.I$0 = ((Number) obj).intValue();
                return c01291;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C01291 c01291 = (C01291) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c01291.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                UserContextualEducationRepository userContextualEducationRepository = this.this$0.repository;
                CoroutineScope coroutineScope = userContextualEducationRepository.dataStoreScope;
                if (coroutineScope != null) {
                    CoroutineScopeKt.cancel(coroutineScope, null);
                }
                CoroutineScope coroutineScope2 = (CoroutineScope) userContextualEducationRepository.dataStoreScopeProvider.get();
                NotNullVar notNullVar = userContextualEducationRepository.userId$delegate;
                KProperty kProperty = UserContextualEducationRepository.$$delegatedProperties[0];
                notNullVar.value = Integer.valueOf(i);
                StateFlowImpl stateFlowImpl = userContextualEducationRepository.datastore;
                ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new UserContextualEducationRepository$$ExternalSyntheticLambda0());
                coroutineScope2.getClass();
                UserContextualEducationRepository$$ExternalSyntheticLambda1 userContextualEducationRepository$$ExternalSyntheticLambda1 = new UserContextualEducationRepository$$ExternalSyntheticLambda1();
                userContextualEducationRepository$$ExternalSyntheticLambda1.f$0 = userContextualEducationRepository;
                userContextualEducationRepository$$ExternalSyntheticLambda1.f$1 = i;
                VarHandle.storeStoreFence();
                PreferenceDataStore preferenceDataStoreCreate$default = PreferenceDataStoreFactory.create$default(replaceFileCorruptionHandler, coroutineScope2, userContextualEducationRepository$$ExternalSyntheticLambda1);
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, preferenceDataStoreCreate$default);
                userContextualEducationRepository.dataStoreScope = coroutineScope2;
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ContextualEducationInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ContextualEducationInteractor contextualEducationInteractor = ContextualEducationInteractor.this;
                Flow flow = contextualEducationInteractor.selectedUserInteractor.selectedUser;
                C01291 c01291 = new C01291(contextualEducationInteractor, null);
                this.label = 1;
                if (FlowKt.collectLatest(flow, c01291, this) == coroutineSingletons) {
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

    public ContextualEducationInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Clock clock, SelectedUserInteractor selectedUserInteractor, UserContextualEducationRepository userContextualEducationRepository) {
        this.backgroundScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.clock = clock;
        this.selectedUserInteractor = selectedUserInteractor;
        this.repository = userContextualEducationRepository;
        ChannelFlowTransformLatest channelFlowTransformLatest = userContextualEducationRepository.prefData;
        UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1 userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1 = new UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1();
        userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatest;
        userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1.this$0 = userContextualEducationRepository;
        VarHandle.storeStoreFence();
        this.eduDeviceConnectionTimeFlow = FlowKt.distinctUntilChanged(userContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1);
        this.keyboardShortcutTriggered = userContextualEducationRepository.keyboardShortcutTriggered;
    }

    public final Flow readEduModelsOnSignalCountChanged(GestureType gestureType) {
        UserContextualEducationRepository userContextualEducationRepository = this.repository;
        ChannelFlowTransformLatest channelFlowTransformLatest = userContextualEducationRepository.prefData;
        UserContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1 userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1 = new UserContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1();
        userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatest;
        userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1.this$0 = userContextualEducationRepository;
        userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1.$gestureType$inlined = gestureType;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(userContextualEducationRepository$readGestureEduModelFlow$$inlined$map$1, new ContextualEducationInteractor$$ExternalSyntheticLambda0()), this.backgroundDispatcher);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
