package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.content.Context;
import android.hardware.display.ColorDisplayManager;
import android.hardware.display.NightDisplayListener;
import com.android.systemui.dagger.NightDisplayListenerModule$Builder;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NightDisplayAutoAddable implements AutoAddable {
    public final AutoAddTracking autoAddTracking;
    public final String description;
    public final NightDisplayListenerModule$Builder nightDisplayListenerBuilder;
    public final TileSpec spec;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.NightDisplayAutoAddable$autoAddSignal$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = NightDisplayAutoAddable.this.new AnonymousClass1(this.$userId, continuation);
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
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NightDisplayListenerModule$Builder nightDisplayListenerModule$Builder = NightDisplayAutoAddable.this.nightDisplayListenerBuilder;
                nightDisplayListenerModule$Builder.mUserId = this.$userId;
                NightDisplayListener nightDisplayListener = new NightDisplayListener(nightDisplayListenerModule$Builder.mContext, nightDisplayListenerModule$Builder.mUserId, nightDisplayListenerModule$Builder.mBgHandler);
                NightDisplayAutoAddable nightDisplayAutoAddable = NightDisplayAutoAddable.this;
                NightDisplayAutoAddable$autoAddSignal$1$callback$1 nightDisplayAutoAddable$autoAddSignal$1$callback$1 = new NightDisplayAutoAddable$autoAddSignal$1$callback$1();
                nightDisplayAutoAddable$autoAddSignal$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                nightDisplayAutoAddable$autoAddSignal$1$callback$1.this$0 = nightDisplayAutoAddable;
                VarHandle.storeStoreFence();
                nightDisplayListener.setCallback(nightDisplayAutoAddable$autoAddSignal$1$callback$1);
                NightDisplayAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0 nightDisplayAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0 = new NightDisplayAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0();
                nightDisplayAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0.f$0 = nightDisplayListener;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, nightDisplayAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public NightDisplayAutoAddable(NightDisplayListenerModule$Builder nightDisplayListenerModule$Builder, Context context) {
        this.nightDisplayListenerBuilder = nightDisplayListenerModule$Builder;
        boolean zIsNightDisplayAvailable = ColorDisplayManager.isNightDisplayAvailable(context);
        TileSpec tileSpecCreate = TileSpec.Companion.create("night");
        this.spec = tileSpecCreate;
        AutoAddTracking ifNotAdded = zIsNightDisplayAvailable ? new AutoAddTracking.IfNotAdded(tileSpecCreate) : AutoAddTracking.Disabled.INSTANCE;
        this.autoAddTracking = ifNotAdded;
        this.description = "NightDisplayAutoAddable (" + ifNotAdded + ")";
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final Flow autoAddSignal(int i) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(i, null));
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final AutoAddTracking getAutoAddTracking() {
        return this.autoAddTracking;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final String getDescription() {
        return this.description;
    }
}
