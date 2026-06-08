package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OngoingActivityChipsViewModel$internalChips$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OngoingActivityChipsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingActivityChipsViewModel$internalChips$1(OngoingActivityChipsViewModel ongoingActivityChipsViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = ongoingActivityChipsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OngoingActivityChipsViewModel$internalChips$1 ongoingActivityChipsViewModel$internalChips$1 = new OngoingActivityChipsViewModel$internalChips$1(this.this$0, (Continuation) obj3);
        ongoingActivityChipsViewModel$internalChips$1.L$0 = (OngoingActivityChipsViewModel.ChipBundle) obj;
        ongoingActivityChipsViewModel$internalChips$1.Z$0 = zBooleanValue;
        return ongoingActivityChipsViewModel$internalChips$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingActivityChipsViewModel.ChipBundle chipBundle = (OngoingActivityChipsViewModel.ChipBundle) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OngoingActivityChipsViewModel.MostImportantChipResult mostImportantChipResultAccess$pickMostImportantChip = OngoingActivityChipsViewModel.access$pickMostImportantChip(this.this$0, chipBundle);
        OngoingActivityChipsViewModel.InternalChipModel internalChipModel = mostImportantChipResultAccess$pickMostImportantChip.mostImportantChip;
        if (internalChipModel instanceof OngoingActivityChipsViewModel.InternalChipModel.Inactive) {
            return new OngoingActivityChipsViewModel.InternalMultipleOngoingActivityChipsModel(internalChipModel, internalChipModel);
        }
        if (!(internalChipModel instanceof OngoingActivityChipsViewModel.InternalChipModel.Active)) {
            throw new NoWhenBranchMatchedException();
        }
        OngoingActivityChipsViewModel.InternalChipModel internalChipModel2 = OngoingActivityChipsViewModel.access$pickMostImportantChip(this.this$0, mostImportantChipResultAccess$pickMostImportantChip.remainingChips).mostImportantChip;
        if (!(internalChipModel2 instanceof OngoingActivityChipsViewModel.InternalChipModel.Active) || z) {
            return new OngoingActivityChipsViewModel.InternalMultipleOngoingActivityChipsModel(internalChipModel, internalChipModel2);
        }
        OngoingActivityChipsViewModel.InternalChipModel.Active active = (OngoingActivityChipsViewModel.InternalChipModel.Active) internalChipModel;
        this.this$0.getClass();
        OngoingActivityChipModel.Active activeCopy$default = active.model;
        boolean zShouldSquish = OngoingActivityChipsViewModel.shouldSquish(activeCopy$default);
        OngoingActivityChipModel.Content.IconOnly iconOnly = OngoingActivityChipModel.Content.IconOnly.INSTANCE;
        if (zShouldSquish) {
            OngoingActivityChipsViewModel.ChipType chipType = active.type;
            if (activeCopy$default.icon != null) {
                activeCopy$default = OngoingActivityChipModel.Active.copy$default(activeCopy$default, iconOnly);
            }
            active = new OngoingActivityChipsViewModel.InternalChipModel.Active(chipType, activeCopy$default);
        }
        OngoingActivityChipsViewModel.InternalChipModel.Active active2 = (OngoingActivityChipsViewModel.InternalChipModel.Active) internalChipModel2;
        this.this$0.getClass();
        OngoingActivityChipModel.Active activeCopy$default2 = active2.model;
        if (OngoingActivityChipsViewModel.shouldSquish(activeCopy$default2)) {
            OngoingActivityChipsViewModel.ChipType chipType2 = active2.type;
            if (activeCopy$default2.icon != null) {
                activeCopy$default2 = OngoingActivityChipModel.Active.copy$default(activeCopy$default2, iconOnly);
            }
            active2 = new OngoingActivityChipsViewModel.InternalChipModel.Active(chipType2, activeCopy$default2);
        }
        return new OngoingActivityChipsViewModel.InternalMultipleOngoingActivityChipsModel(active, active2);
    }
}
