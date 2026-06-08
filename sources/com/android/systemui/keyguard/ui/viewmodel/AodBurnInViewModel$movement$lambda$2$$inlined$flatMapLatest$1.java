package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ BurnInParameters $params$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AodBurnInViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1(AodBurnInViewModel aodBurnInViewModel, BurnInParameters burnInParameters, Continuation continuation) {
        super(3, continuation);
        this.this$0 = aodBurnInViewModel;
        this.$params$inlined = burnInParameters;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1 aodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1 = new AodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1(this.this$0, this.$params$inlined, (Continuation) obj3);
        aodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        aodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1.L$1 = obj2;
        return aodBurnInViewModel$movement$lambda$2$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Map map = (Map) obj2;
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(this.this$0.keyguardInteractor.keyguardTranslationY, new AodBurnInViewModel$movement$1$1$1(2, null));
            AodBurnInViewModel aodBurnInViewModel = this.this$0;
            BurnInParameters burnInParameters = this.$params$inlined;
            KeyguardTransitionInteractor keyguardTransitionInteractor = aodBurnInViewModel.keyguardTransitionInteractor;
            Edge.Companion companion = Edge.Companion;
            KeyguardState keyguardState = KeyguardState.AOD;
            Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, keyguardState, 1));
            Flow flowTransition2 = keyguardTransitionInteractor.transition(Edge.Companion.create$default(keyguardState, null, 2));
            AodBurnInViewModel$burnIn$$inlined$map$1 aodBurnInViewModel$burnIn$$inlined$map$1 = new AodBurnInViewModel$burnIn$$inlined$map$1(0);
            aodBurnInViewModel$burnIn$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition2;
            VarHandle.storeStoreFence();
            Flow flowTransition3 = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, KeyguardState.LOCKSCREEN, 1));
            AodBurnInViewModel$burnIn$$inlined$map$1 aodBurnInViewModel$burnIn$$inlined$map$12 = new AodBurnInViewModel$burnIn$$inlined$map$1(1);
            aodBurnInViewModel$burnIn$$inlined$map$12.$this_unsafeTransform$inlined = flowTransition3;
            VarHandle.storeStoreFence();
            AodBurnInViewModel$burnIn$$inlined$map$2 aodBurnInViewModel$burnIn$$inlined$map$2 = new AodBurnInViewModel$burnIn$$inlined$map$2(0);
            aodBurnInViewModel$burnIn$$inlined$map$2.$this_unsafeTransform$inlined = aodBurnInViewModel$burnIn$$inlined$map$12;
            VarHandle.storeStoreFence();
            ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(flowTransition, aodBurnInViewModel$burnIn$$inlined$map$1, aodBurnInViewModel$burnIn$$inlined$map$2);
            AodBurnInViewModel$burnIn$$inlined$map$2 aodBurnInViewModel$burnIn$$inlined$map$22 = new AodBurnInViewModel$burnIn$$inlined$map$2(1);
            aodBurnInViewModel$burnIn$$inlined$map$22.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
            VarHandle.storeStoreFence();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2 = FlowKt.onStart(FlowKt.flowCombine(aodBurnInViewModel$burnIn$$inlined$map$22, aodBurnInViewModel.burnInInteractor.burnIn(R.dimen.burn_in_prevention_offset_y), new AodBurnInViewModel$burnIn$5(aodBurnInViewModel, burnInParameters, null)), new AodBurnInViewModel$movement$1$1$2(2, null));
            GoneToAodTransitionViewModel goneToAodTransitionViewModel = this.this$0.goneToAodTransitionViewModel;
            Object obj3 = map.get(new Integer(R.dimen.keyguard_enter_from_top_translation_y));
            obj3.getClass();
            int iIntValue = ((Number) obj3).intValue();
            KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = goneToAodTransitionViewModel.transitionAnimation;
            int i2 = Duration.$r8$clinit;
            DurationUnit durationUnit = DurationUnit.MILLISECONDS;
            long duration = DurationKt.toDuration(600, durationUnit);
            long duration2 = DurationKt.toDuration(500, durationUnit);
            Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
            GoneToAodTransitionViewModel$$ExternalSyntheticLambda0 goneToAodTransitionViewModel$$ExternalSyntheticLambda0 = new GoneToAodTransitionViewModel$$ExternalSyntheticLambda0(1);
            goneToAodTransitionViewModel$$ExternalSyntheticLambda0.f$0 = iIntValue;
            VarHandle.storeStoreFence();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart3 = FlowKt.onStart(FlowKt.flow(new GoneToAodTransitionViewModel$enterFromTopTranslationY$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m2323sharedFlowWithState74qcysc$default(flowBuilder, duration2, goneToAodTransitionViewModel$$ExternalSyntheticLambda0, duration, null, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, null, 152), null, goneToAodTransitionViewModel)), new AodBurnInViewModel$movement$1$1$3(2, null));
            GoneToAodTransitionViewModel goneToAodTransitionViewModel2 = this.this$0.goneToAodTransitionViewModel;
            Object obj4 = map.get(new Integer(R.dimen.keyguard_enter_from_side_translation_x));
            obj4.getClass();
            int iIntValue2 = ((Number) obj4).intValue();
            KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder2 = goneToAodTransitionViewModel2.transitionAnimation;
            long duration3 = DurationKt.toDuration(500, durationUnit);
            long duration4 = DurationKt.toDuration(600, durationUnit);
            GoneToAodTransitionViewModel$$ExternalSyntheticLambda0 goneToAodTransitionViewModel$$ExternalSyntheticLambda02 = new GoneToAodTransitionViewModel$$ExternalSyntheticLambda0(0);
            goneToAodTransitionViewModel$$ExternalSyntheticLambda02.f$0 = iIntValue2;
            VarHandle.storeStoreFence();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart4 = FlowKt.onStart(FlowKt.flow(new GoneToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m2323sharedFlowWithState74qcysc$default(flowBuilder2, duration4, goneToAodTransitionViewModel$$ExternalSyntheticLambda02, duration3, null, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, null, 152), null, goneToAodTransitionViewModel2)), new AodBurnInViewModel$movement$1$1$4(2, null));
            LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel = this.this$0.lockscreenToAodTransitionViewModel;
            Object obj5 = map.get(new Integer(R.dimen.keyguard_enter_from_side_translation_x));
            obj5.getClass();
            int iIntValue3 = ((Number) obj5).intValue();
            KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder3 = lockscreenToAodTransitionViewModel.transitionAnimationOnFold;
            long duration5 = DurationKt.toDuration(600, durationUnit);
            long duration6 = DurationKt.toDuration(500, durationUnit);
            LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0 lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0 = new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0();
            lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0.f$0 = iIntValue3;
            VarHandle.storeStoreFence();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart5 = FlowKt.onStart(FlowKt.flow(new LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m2323sharedFlowWithState74qcysc$default(flowBuilder3, duration6, lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0, duration5, null, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, null, 152), null, lockscreenToAodTransitionViewModel)), new AodBurnInViewModel$movement$1$1$5(2, null));
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart6 = FlowKt.onStart(this.this$0.occludedToLockscreenTransitionViewModel.lockscreenTranslationY, new AodBurnInViewModel$movement$1$1$6(2, null));
            AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel = this.this$0.aodToLockscreenTransitionViewModel;
            Function0 function0 = this.$params$inlined.translationX;
            aodToLockscreenTransitionViewModel.getClass();
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder4 = aodToLockscreenTransitionViewModel.transitionAnimation;
            long duration7 = DurationKt.toDuration(500, durationUnit);
            AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(2);
            aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
            VarHandle.storeStoreFence();
            AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1(1);
            aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
            aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$1 = function0;
            VarHandle.storeStoreFence();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart7 = FlowKt.onStart(KeyguardTransitionAnimationFlow.FlowBuilder.m2323sharedFlowWithState74qcysc$default(flowBuilder4, duration7, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, null, 244), new AodBurnInViewModel$movement$1$1$7(2, null));
            AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel2 = this.this$0.aodToLockscreenTransitionViewModel;
            Function0 function02 = this.$params$inlined.translationY;
            aodToLockscreenTransitionViewModel2.getClass();
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder5 = aodToLockscreenTransitionViewModel2.transitionAnimation;
            long duration8 = DurationKt.toDuration(500, durationUnit);
            AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda02 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(0);
            aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda02.f$0 = ref$FloatRef2;
            VarHandle.storeStoreFence();
            AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda12 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1(0);
            aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda12.f$0 = ref$FloatRef2;
            aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda12.f$1 = function02;
            VarHandle.storeStoreFence();
            Flow[] flowArr = {flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart3, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart4, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart5, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart6, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart7, FlowKt.onStart(KeyguardTransitionAnimationFlow.FlowBuilder.m2323sharedFlowWithState74qcysc$default(flowBuilder5, duration8, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda02, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda12, null, null, null, null, 244), new AodBurnInViewModel$movement$1$1$8(2, null))};
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            FlowKt.ensureActive(flowCollector);
            AodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$2 aodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$2 = new AodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$2();
            aodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$2.$flows = flowArr;
            VarHandle.storeStoreFence();
            Object objCombineInternal = CombineKt.combineInternal(this, aodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$2, new AodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3(3, null), flowCollector, flowArr);
            if (objCombineInternal != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCombineInternal = unit;
            }
            if (objCombineInternal != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCombineInternal = unit;
            }
            if (objCombineInternal == coroutineSingletons) {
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
