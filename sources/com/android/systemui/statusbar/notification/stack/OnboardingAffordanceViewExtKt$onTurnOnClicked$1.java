package com.android.systemui.statusbar.notification.stack;

import android.view.View;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OnboardingAffordanceViewExtKt$onTurnOnClicked$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ OnboardingAffordanceView $this_onTurnOnClicked;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.OnboardingAffordanceViewExtKt$onTurnOnClicked$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Unit.INSTANCE);
                    break;
                default:
                    ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Unit.INSTANCE);
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingAffordanceViewExtKt$onTurnOnClicked$1(OnboardingAffordanceView onboardingAffordanceView, Continuation continuation) {
        super(2, continuation);
        this.$this_onTurnOnClicked = onboardingAffordanceView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OnboardingAffordanceViewExtKt$onTurnOnClicked$1 onboardingAffordanceViewExtKt$onTurnOnClicked$1 = new OnboardingAffordanceViewExtKt$onTurnOnClicked$1(this.$this_onTurnOnClicked, continuation);
        onboardingAffordanceViewExtKt$onTurnOnClicked$1.L$0 = obj;
        return onboardingAffordanceViewExtKt$onTurnOnClicked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((OnboardingAffordanceViewExtKt$onTurnOnClicked$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        OnboardingAffordanceView onboardingAffordanceView = this.$this_onTurnOnClicked;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$$this$conflatedCallbackFlow = producerScope;
        VarHandle.storeStoreFence();
        onboardingAffordanceView.mTurnOnClickListener = anonymousClass1;
        onboardingAffordanceView.mTurnOnButton.setOnClickListener(anonymousClass1);
        OnboardingAffordanceView onboardingAffordanceView2 = this.$this_onTurnOnClicked;
        OnboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0 onboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0 = new OnboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0(0);
        onboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0.f$0 = onboardingAffordanceView2;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.label = 1;
        BuildScopeKt.awaitClose(onboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0, this);
        return coroutineSingletons;
    }
}
