package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OngoingActivityChipsViewModel$unrefinedChips$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OngoingActivityChipsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingActivityChipsViewModel$unrefinedChips$2(OngoingActivityChipsViewModel ongoingActivityChipsViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = ongoingActivityChipsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OngoingActivityChipsViewModel$unrefinedChips$2 ongoingActivityChipsViewModel$unrefinedChips$2 = new OngoingActivityChipsViewModel$unrefinedChips$2(this.this$0, (Continuation) obj3);
        ongoingActivityChipsViewModel$unrefinedChips$2.L$0 = (MultipleOngoingActivityChipsModel) obj;
        ongoingActivityChipsViewModel$unrefinedChips$2.Z$0 = zBooleanValue;
        return ongoingActivityChipsViewModel$unrefinedChips$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = (MultipleOngoingActivityChipsModel) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            List list = multipleOngoingActivityChipsModel.active;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((OngoingActivityChipModel.Active) obj2).isHidden) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.size() >= 2) {
                List<OngoingActivityChipModel.Active> list2 = multipleOngoingActivityChipsModel.active;
                OngoingActivityChipsViewModel ongoingActivityChipsViewModel = this.this$0;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (OngoingActivityChipModel.Active activeCopy$default : list2) {
                    if (!activeCopy$default.isHidden) {
                        String str = OngoingActivityChipsViewModel.TAG;
                        ongoingActivityChipsViewModel.getClass();
                        if (OngoingActivityChipsViewModel.shouldSquish(activeCopy$default) && activeCopy$default.icon != null) {
                            activeCopy$default = OngoingActivityChipModel.Active.copy$default(activeCopy$default, OngoingActivityChipModel.Content.IconOnly.INSTANCE);
                        }
                    }
                    arrayList2.add(activeCopy$default);
                }
                return new MultipleOngoingActivityChipsModel(arrayList2, multipleOngoingActivityChipsModel.overflow, multipleOngoingActivityChipsModel.inactive);
            }
        }
        return multipleOngoingActivityChipsModel;
    }
}
