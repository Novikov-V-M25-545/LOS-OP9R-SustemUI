package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.InputGestureData;
import android.hardware.input.InputSettings;
import android.util.Log;
import com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CustomInputGesturesRepository$addCustomInputGesture$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ InputGestureData $inputGesture;
    int label;
    final /* synthetic */ CustomInputGesturesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomInputGesturesRepository$addCustomInputGesture$2(CustomInputGesturesRepository customInputGesturesRepository, InputGestureData inputGestureData, Continuation continuation) {
        super(2, continuation);
        this.this$0 = customInputGesturesRepository;
        this.$inputGesture = inputGestureData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CustomInputGesturesRepository$addCustomInputGesture$2(this.this$0, this.$inputGesture, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CustomInputGesturesRepository$addCustomInputGesture$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List customInputGestures;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int iAddCustomInputGesture = this.this$0.getInputManager().addCustomInputGesture(this.$inputGesture);
        if (iAddCustomInputGesture == 1) {
            CustomInputGesturesRepository customInputGesturesRepository = this.this$0;
            customInputGesturesRepository.getClass();
            if (InputSettings.isCustomizableInputGesturesFeatureFlagEnabled()) {
                customInputGestures = customInputGesturesRepository.getInputManager().getCustomInputGestures(InputGestureData.Filter.KEY);
                customInputGestures.getClass();
            } else {
                customInputGestures = EmptyList.INSTANCE;
            }
            customInputGesturesRepository._customInputGesture.setValue(customInputGestures);
            return ShortcutCustomizationRequestResult.SUCCESS;
        }
        if (iAddCustomInputGesture == 2) {
            return ShortcutCustomizationRequestResult.ERROR_RESERVED_COMBINATION;
        }
        if (iAddCustomInputGesture == 4) {
            return ShortcutCustomizationRequestResult.ERROR_RESERVED_COMBINATION;
        }
        Log.w("CustomInputGesturesRepository", "Attempted to add inputGesture: " + this.$inputGesture + " but ran into an error with code: " + iAddCustomInputGesture);
        return ShortcutCustomizationRequestResult.ERROR_OTHER;
    }
}
