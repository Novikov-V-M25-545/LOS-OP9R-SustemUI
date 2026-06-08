package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List $communalContent;
    final /* synthetic */ MutableState $communalContentPending$delegate;
    final /* synthetic */ LazyGridState $gridState;
    final /* synthetic */ List $liveContentKeys;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1(List list, List list2, LazyGridState lazyGridState, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$communalContent = list;
        this.$liveContentKeys = list2;
        this.$gridState = lazyGridState;
        this.$communalContentPending$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1(this.$communalContent, this.$liveContentKeys, this.$gridState, this.$communalContentPending$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) this.$communalContentPending$delegate.getValue()).booleanValue() || !this.$communalContent.isEmpty()) {
            List list = CollectionsKt.toList(this.$liveContentKeys);
            List list2 = this.$communalContent;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                CommunalContentModel communalContentModel = (CommunalContentModel) obj2;
                communalContentModel.getClass();
                if ((communalContentModel instanceof CommunalContentModel.Smartspace) || (communalContentModel instanceof CommunalContentModel.Umo)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                arrayList2.add(((CommunalContentModel) obj3).getKey());
            }
            this.$liveContentKeys.clear();
            this.$liveContentKeys.addAll(arrayList2);
            if (((Boolean) this.$communalContentPending$delegate.getValue()).booleanValue()) {
                this.$communalContentPending$delegate.setValue(Boolean.FALSE);
                return unit;
            }
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    i3 = -1;
                    break;
                }
                Object obj4 = arrayList2.get(i4);
                i4++;
                if (!list.contains((String) obj4)) {
                    break;
                }
                i3++;
            }
            if (i3 >= 0 && i3 < this.$gridState.scrollPosition.index$delegate.getIntValue()) {
                LazyGridState lazyGridState = this.$gridState;
                this.L$0 = null;
                this.L$1 = null;
                this.I$0 = i3;
                this.label = 1;
                if (lazyGridState.scrollToItem(i3, 0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return unit;
    }
}
