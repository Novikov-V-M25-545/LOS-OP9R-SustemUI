package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AutoAddableSetting implements AutoAddable {
    public AutoAddTracking.IfNotAdded autoAddTracking;
    public CoroutineDispatcher bgDispatcher;
    public String description;
    public SecureSettings secureSettings;
    public String setting;
    public TileSpec spec;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.AutoAddableSetting$autoAddSignal$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final Flow autoAddSignal(int i) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(this.secureSettings, i, this.setting), new AnonymousClass1(2, null));
        AutoAddableSetting$autoAddSignal$$inlined$map$1 autoAddableSetting$autoAddSignal$$inlined$map$1 = new AutoAddableSetting$autoAddSignal$$inlined$map$1();
        autoAddableSetting$autoAddSignal$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        autoAddableSetting$autoAddSignal$$inlined$map$1.this$0 = this;
        autoAddableSetting$autoAddSignal$$inlined$map$1.$userId$inlined = i;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(autoAddableSetting$autoAddSignal$$inlined$map$1);
        AutoAddableSetting$autoAddSignal$$inlined$filter$1 autoAddableSetting$autoAddSignal$$inlined$filter$1 = new AutoAddableSetting$autoAddSignal$$inlined$filter$1();
        autoAddableSetting$autoAddSignal$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        AutoAddableSetting$autoAddSignal$$inlined$map$2 autoAddableSetting$autoAddSignal$$inlined$map$2 = new AutoAddableSetting$autoAddSignal$$inlined$map$2();
        autoAddableSetting$autoAddSignal$$inlined$map$2.$this_unsafeTransform$inlined = autoAddableSetting$autoAddSignal$$inlined$filter$1;
        autoAddableSetting$autoAddSignal$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(autoAddableSetting$autoAddSignal$$inlined$map$2, this.bgDispatcher);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AutoAddableSetting)) {
            return false;
        }
        AutoAddableSetting autoAddableSetting = (AutoAddableSetting) obj;
        return Intrinsics.areEqual(this.spec, autoAddableSetting.spec) && Intrinsics.areEqual(this.setting, autoAddableSetting.setting);
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final AutoAddTracking getAutoAddTracking() {
        return this.autoAddTracking;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final String getDescription() {
        return this.description;
    }

    public final int hashCode() {
        return Objects.hash(this.spec, this.setting);
    }

    public final String toString() {
        return this.description;
    }
}
