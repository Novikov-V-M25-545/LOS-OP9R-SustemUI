package com.android.systemui.common.ui.domain.interactor;

import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConfigurationInteractorImpl implements ConfigurationInteractor {
    public final Flow configurationValues;
    public final Flow layoutDirection;
    public final Flow maxBounds;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 onAnyConfigurationChange;
    public final ConfigurationRepository repository;
    public final StateFlow scaleForResolution;

    /* JADX INFO: renamed from: com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl$dimensionPixelSize$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $resourceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$resourceId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ConfigurationInteractorImpl.this.new AnonymousClass1(this.$resourceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConfigurationRepository configurationRepository = ConfigurationInteractorImpl.this.repository;
            return new Integer(((ConfigurationRepositoryImpl) configurationRepository).context.getResources().getDimensionPixelSize(this.$resourceId));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl$dimensionPixelSize$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set $resourceIds;
        int label;
        final /* synthetic */ ConfigurationInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Set set, ConfigurationInteractorImpl configurationInteractorImpl, Continuation continuation) {
            super(2, continuation);
            this.$resourceIds = set;
            this.this$0 = configurationInteractorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$resourceIds, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Set set = this.$resourceIds;
            ConfigurationInteractorImpl configurationInteractorImpl = this.this$0;
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj2 : set) {
                linkedHashMap.put(obj2, new Integer(((ConfigurationRepositoryImpl) configurationInteractorImpl.repository).context.getResources().getDimensionPixelSize(((Number) obj2).intValue())));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl$directionalDimensionPixelSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06111 extends SuspendLambda implements Function3 {
        final /* synthetic */ int $originLayoutDirection;
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06111(int i, Continuation continuation) {
            super(3, continuation);
            this.$originLayoutDirection = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            C06111 c06111 = new C06111(this.$originLayoutDirection, (Continuation) obj3);
            c06111.I$0 = iIntValue;
            c06111.I$1 = iIntValue2;
            return c06111.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            int i2 = this.I$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$originLayoutDirection != i2) {
                i = -i;
            }
            return new Integer(i);
        }
    }

    public ConfigurationInteractorImpl(ConfigurationRepository configurationRepository) {
        this.repository = configurationRepository;
        ConfigurationRepositoryImpl configurationRepositoryImpl = (ConfigurationRepositoryImpl) configurationRepository;
        Flow flow = configurationRepositoryImpl.configurationValues;
        ConfigurationInteractorImpl$special$$inlined$map$1 configurationInteractorImpl$special$$inlined$map$1 = new ConfigurationInteractorImpl$special$$inlined$map$1(0);
        configurationInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.maxBounds = FlowKt.distinctUntilChanged(configurationInteractorImpl$special$$inlined$map$1);
        Flow flow2 = configurationRepositoryImpl.configurationValues;
        ConfigurationInteractorImpl$special$$inlined$map$2 configurationInteractorImpl$special$$inlined$map$2 = new ConfigurationInteractorImpl$special$$inlined$map$2();
        configurationInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flow2;
        configurationInteractorImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.distinctUntilChanged(configurationInteractorImpl$special$$inlined$map$2);
        Flow flow3 = configurationRepositoryImpl.configurationValues;
        ConfigurationInteractorImpl$special$$inlined$map$1 configurationInteractorImpl$special$$inlined$map$12 = new ConfigurationInteractorImpl$special$$inlined$map$1(1);
        configurationInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flow3;
        VarHandle.storeStoreFence();
        this.layoutDirection = FlowKt.distinctUntilChanged(configurationInteractorImpl$special$$inlined$map$12);
        this.onAnyConfigurationChange = FlowKt.onStart(configurationRepositoryImpl.onAnyConfigurationChange, new ConfigurationInteractorImpl$onAnyConfigurationChange$1(2, null));
        this.configurationValues = configurationRepositoryImpl.configurationValues;
        this.scaleForResolution = configurationRepositoryImpl.scaleForResolution;
    }

    public final ChannelFlowTransformLatest dimensionPixelSize(int i) {
        return FlowKt.mapLatest(this.onAnyConfigurationChange, new AnonymousClass1(i, null));
    }

    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 directionalDimensionPixelSize(int i) {
        return FlowKt.flowCombine(dimensionPixelSize(i), this.layoutDirection, new C06111(0, null));
    }

    public final ChannelFlowTransformLatest dimensionPixelSize(Set set) {
        return FlowKt.mapLatest(this.onAnyConfigurationChange, new AnonymousClass2(set, this, null));
    }
}
