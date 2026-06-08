package com.android.systemui.util.animation.data.repository;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimationStatusRepositoryImpl {
    public CoroutineDispatcher backgroundDispatcher;
    public Handler backgroundHandler;
    public ContentResolver resolver;

    /* JADX INFO: renamed from: com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl$areAnimationsEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AnimationStatusRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0, types: [android.database.ContentObserver, com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl$areAnimationsEnabled$1$observer$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Float floatOrNull;
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String string = Settings.Global.getString(AnimationStatusRepositoryImpl.this.resolver, "animator_duration_scale");
                boolean z = !(((string == null || (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string)) == null) ? 1.0f : floatOrNull.floatValue()) == 0.0f);
                final ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
                producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(z));
                final Handler handler = AnimationStatusRepositoryImpl.this.backgroundHandler;
                final AnimationStatusRepositoryImpl animationStatusRepositoryImpl = AnimationStatusRepositoryImpl.this;
                ?? r6 = new ContentObserver(handler) { // from class: com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl$areAnimationsEnabled$1$observer$1
                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z2) {
                        Float floatOrNull2;
                        String string2 = Settings.Global.getString(animationStatusRepositoryImpl.resolver, "animator_duration_scale");
                        ((ProducerCoroutine) producerCoroutine).mo2676trySendJP2dKIU(Boolean.valueOf(!(((string2 == null || (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string2)) == null) ? 1.0f : floatOrNull2.floatValue()) == 0.0f)));
                    }
                };
                AnimationStatusRepositoryImpl.this.resolver.registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, r6);
                AnimationStatusRepositoryImpl animationStatusRepositoryImpl2 = AnimationStatusRepositoryImpl.this;
                AnimationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0 animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0 = new AnimationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0();
                animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0.f$0 = animationStatusRepositoryImpl2;
                animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0.f$1 = r6;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.Z$0 = z;
                this.label = 1;
                if (ProduceKt.awaitClose(producerCoroutine, animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public final Flow areAnimationsEnabled() {
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), this.backgroundDispatcher);
    }
}
