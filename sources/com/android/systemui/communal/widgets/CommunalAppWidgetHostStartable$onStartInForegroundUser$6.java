package com.android.systemui.communal.widgets;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalAppWidgetHostStartable$onStartInForegroundUser$6 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunalAppWidgetHostStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAppWidgetHostStartable$onStartInForegroundUser$6(CommunalAppWidgetHostStartable communalAppWidgetHostStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalAppWidgetHostStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalAppWidgetHostStartable$onStartInForegroundUser$6 communalAppWidgetHostStartable$onStartInForegroundUser$6 = new CommunalAppWidgetHostStartable$onStartInForegroundUser$6(this.this$0, continuation);
        communalAppWidgetHostStartable$onStartInForegroundUser$6.L$0 = obj;
        return communalAppWidgetHostStartable$onStartInForegroundUser$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CommunalAppWidgetHostStartable$onStartInForegroundUser$6 communalAppWidgetHostStartable$onStartInForegroundUser$6 = (CommunalAppWidgetHostStartable$onStartInForegroundUser$6) create((Pair) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        communalAppWidgetHostStartable$onStartInForegroundUser$6.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numValueOf;
        Pair pair = (Pair) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        List list = (List) pair.component2();
        if (zBooleanValue) {
            CommunalAppWidgetHostStartable communalAppWidgetHostStartable = this.this$0;
            communalAppWidgetHostStartable.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                CommunalWidgetContentModel communalWidgetContentModel = (CommunalWidgetContentModel) obj2;
                if ((communalWidgetContentModel instanceof CommunalWidgetContentModel.Available) && (((CommunalWidgetContentModel.Available) communalWidgetContentModel).providerInfo.widgetCategory & 8) != 0) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                communalAppWidgetHostStartable.getCommunalInteractor().widgetRepository.deleteWidget(((CommunalWidgetContentModel) obj3).getAppWidgetId());
            }
            CommunalAppWidgetHostStartable communalAppWidgetHostStartable2 = this.this$0;
            List userProfiles = ((UserTrackerImpl) ((UserTracker) communalAppWidgetHostStartable2.userTracker$delegate.getValue())).getUserProfiles();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
            Iterator it = userProfiles.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((UserInfo) it.next()).id));
            }
            Set set = CollectionsKt.toSet(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : list) {
                CommunalWidgetContentModel communalWidgetContentModel2 = (CommunalWidgetContentModel) obj4;
                if (communalWidgetContentModel2 instanceof CommunalWidgetContentModel.Available) {
                    UserHandle profile = ((CommunalWidgetContentModel.Available) communalWidgetContentModel2).providerInfo.getProfile();
                    numValueOf = profile != null ? Integer.valueOf(profile.getIdentifier()) : null;
                } else {
                    if (!(communalWidgetContentModel2 instanceof CommunalWidgetContentModel.Pending)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    numValueOf = Integer.valueOf(((CommunalWidgetContentModel.Pending) communalWidgetContentModel2).user.getIdentifier());
                }
                if (!CollectionsKt.contains(set, numValueOf)) {
                    arrayList3.add(obj4);
                }
            }
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj5 = arrayList3.get(i);
                i++;
                communalAppWidgetHostStartable2.getCommunalInteractor().widgetRepository.deleteWidget(((CommunalWidgetContentModel) obj5).getAppWidgetId());
            }
        }
        return Unit.INSTANCE;
    }
}
