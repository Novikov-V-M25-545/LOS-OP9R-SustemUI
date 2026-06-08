package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardQuickAffordancesCombinedViewModel$button$1$1 extends SuspendLambda implements Function6 {
    final /* synthetic */ KeyguardQuickAffordancePosition $position;
    final /* synthetic */ KeyguardQuickAffordancesCombinedViewModel.PreviewMode $previewMode;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ KeyguardQuickAffordancesCombinedViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordancesCombinedViewModel$button$1$1(KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, KeyguardQuickAffordancesCombinedViewModel.PreviewMode previewMode, Continuation continuation) {
        super(6, continuation);
        this.$position = keyguardQuickAffordancePosition;
        this.this$0 = keyguardQuickAffordancesCombinedViewModel;
        this.$previewMode = previewMode;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        KeyguardQuickAffordancesCombinedViewModel$button$1$1 keyguardQuickAffordancesCombinedViewModel$button$1$1 = new KeyguardQuickAffordancesCombinedViewModel$button$1$1(this.$position, this.this$0, this.$previewMode, (Continuation) obj6);
        keyguardQuickAffordancesCombinedViewModel$button$1$1.L$0 = (KeyguardQuickAffordanceModel) obj;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.Z$0 = zBooleanValue;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.Z$1 = zBooleanValue2;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.L$1 = (String) obj4;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.Z$2 = zBooleanValue3;
        return keyguardQuickAffordancesCombinedViewModel$button$1$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        KeyguardQuickAffordanceModel keyguardQuickAffordanceModel = (KeyguardQuickAffordanceModel) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        String str = (String) this.L$1;
        boolean z3 = this.Z$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String slotId = this.$position.toSlotId();
        boolean zAreEqual = Intrinsics.areEqual(str, slotId);
        KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel = this.this$0;
        KeyguardQuickAffordancesCombinedViewModel.PreviewMode previewMode = this.$previewMode;
        boolean z4 = previewMode.isInPreviewMode;
        boolean z5 = previewMode.shouldHighlightSelectedAffordance;
        boolean z6 = false;
        if (z4 || !z) {
            i = 0;
        } else {
            i = 0;
            z6 = true;
        }
        boolean z7 = (!z2 || z4) ? i : 1;
        boolean z8 = (z4 && z5 && zAreEqual) ? 1 : i;
        boolean z9 = (z4 && z5 && !zAreEqual) ? 1 : i;
        keyguardQuickAffordancesCombinedViewModel.getClass();
        if (!(keyguardQuickAffordanceModel instanceof KeyguardQuickAffordanceModel.Visible)) {
            if (keyguardQuickAffordanceModel instanceof KeyguardQuickAffordanceModel.Hidden) {
                return new KeyguardQuickAffordanceViewModel(null, false, false, new Icon.Resource(i, null), new KeyguardQuickAffordanceViewModel$$ExternalSyntheticLambda0(), false, false, false, false, false, slotId);
            }
            throw new NoWhenBranchMatchedException();
        }
        KeyguardQuickAffordanceModel.Visible visible = (KeyguardQuickAffordanceModel.Visible) keyguardQuickAffordanceModel;
        String str2 = visible.configKey;
        Icon iconNonTintedIcon = keyguardQuickAffordancesCombinedViewModel.nonTintedIcon(visible.icon);
        KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1 keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1 = new KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1();
        keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1.f$0 = keyguardQuickAffordancesCombinedViewModel;
        VarHandle.storeStoreFence();
        return new KeyguardQuickAffordanceViewModel(str2, true, z6, iconNonTintedIcon, keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1, z7, (z4 || !(visible.activationState instanceof ActivationState.Active)) ? i : 1, z8, z3, z9, slotId);
    }
}
