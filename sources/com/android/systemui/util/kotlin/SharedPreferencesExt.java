package com.android.systemui.util.kotlin;

import android.content.SharedPreferences;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SharedPreferencesExt {

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.SharedPreferencesExt$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SharedPreferences $this_observe;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SharedPreferences sharedPreferences, Continuation continuation) {
            super(2, continuation);
            this.$this_observe = sharedPreferences;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_observe, continuation);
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
                SharedPreferencesExt$observe$1$listener$1 sharedPreferencesExt$observe$1$listener$1 = new SharedPreferencesExt$observe$1$listener$1();
                sharedPreferencesExt$observe$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$this_observe.registerOnSharedPreferenceChangeListener(sharedPreferencesExt$observe$1$listener$1);
                SharedPreferences sharedPreferences = this.$this_observe;
                SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 = new SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0(0);
                sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$0 = sharedPreferences;
                sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$1 = sharedPreferencesExt$observe$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.SharedPreferencesExt$observeBoolean$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08351 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $defValue;
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferences $this_observeBoolean;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08351(SharedPreferences sharedPreferences, String str, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$this_observeBoolean = sharedPreferences;
            this.$key = str;
            this.$defValue = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08351 c08351 = new C08351(this.$this_observeBoolean, this.$key, this.$defValue, continuation);
            c08351.L$0 = obj;
            return c08351;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08351) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$key;
                SharedPreferences sharedPreferences = this.$this_observeBoolean;
                boolean z = this.$defValue;
                SharedPreferencesExt$observeBoolean$1$listener$1 sharedPreferencesExt$observeBoolean$1$listener$1 = new SharedPreferencesExt$observeBoolean$1$listener$1();
                sharedPreferencesExt$observeBoolean$1$listener$1.$key = str;
                sharedPreferencesExt$observeBoolean$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                sharedPreferencesExt$observeBoolean$1$listener$1.$this_observeBoolean = sharedPreferences;
                sharedPreferencesExt$observeBoolean$1$listener$1.$defValue = z;
                VarHandle.storeStoreFence();
                ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
                producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(sharedPreferences.getBoolean(str, z)));
                this.$this_observeBoolean.registerOnSharedPreferenceChangeListener(sharedPreferencesExt$observeBoolean$1$listener$1);
                SharedPreferences sharedPreferences2 = this.$this_observeBoolean;
                SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 = new SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0(1);
                sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$0 = sharedPreferences2;
                sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0.f$1 = sharedPreferencesExt$observeBoolean$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerCoroutine, sharedPreferencesExt$observe$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public static Flow observe(SharedPreferences sharedPreferences) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(sharedPreferences, null));
    }

    public static Flow observeBoolean(SharedPreferences sharedPreferences, String str) {
        return FlowConflatedKt.conflatedCallbackFlow(new C08351(sharedPreferences, str, true, null));
    }
}
