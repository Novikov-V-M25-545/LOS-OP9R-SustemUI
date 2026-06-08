package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class RecordDetailsTargetViewModel$selectedIndex$2 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        RecordDetailsTargetViewModel$selectedIndex$2 recordDetailsTargetViewModel$selectedIndex$2 = new RecordDetailsTargetViewModel$selectedIndex$2(3, (Continuation) obj3);
        recordDetailsTargetViewModel$selectedIndex$2.I$0 = iIntValue;
        recordDetailsTargetViewModel$selectedIndex$2.L$0 = (List) obj2;
        return recordDetailsTargetViewModel$selectedIndex$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue = this.I$0;
        List list = (List) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (list != null && !list.isEmpty()) {
            IntRange intRange = new IntRange(0, list.size() - 1, 1);
            if (intRange instanceof ClosedFloatingPointRange) {
                iIntValue = ((Number) RangesKt.coerceIn(Integer.valueOf(iIntValue), (ClosedFloatingPointRange) intRange)).intValue();
            } else {
                if (intRange.isEmpty()) {
                    throw new IllegalArgumentException("Cannot coerce value to an empty range: " + intRange + '.');
                }
                if (iIntValue < Integer.valueOf(intRange.first).intValue()) {
                    iIntValue = Integer.valueOf(intRange.first).intValue();
                } else if (iIntValue > Integer.valueOf(intRange.last).intValue()) {
                    iIntValue = Integer.valueOf(intRange.last).intValue();
                }
            }
            if (!((RecordDetailsTargetItemViewModel) list.get(iIntValue)).isSelectable()) {
                Iterator it = list.iterator();
                iIntValue = 0;
                while (true) {
                    if (!it.hasNext()) {
                        iIntValue = -1;
                        break;
                    }
                    if (((RecordDetailsTargetItemViewModel) it.next()) instanceof RecordDetailsTargetItemViewModel.EntireScreen) {
                        break;
                    }
                    iIntValue++;
                }
            }
        }
        return new Integer(iIntValue);
    }
}
