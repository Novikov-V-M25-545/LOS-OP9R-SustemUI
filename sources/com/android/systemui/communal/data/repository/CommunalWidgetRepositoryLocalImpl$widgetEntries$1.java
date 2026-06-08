package com.android.systemui.communal.data.repository;

import android.appwidget.AppWidgetProviderInfo;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalItemRank;
import com.android.systemui.communal.data.db.CommunalWidgetItem;
import com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalWidgetRepositoryLocalImpl$widgetEntries$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalWidgetRepositoryLocalImpl$widgetEntries$1 communalWidgetRepositoryLocalImpl$widgetEntries$1 = new CommunalWidgetRepositoryLocalImpl$widgetEntries$1(3, (Continuation) obj3);
        communalWidgetRepositoryLocalImpl$widgetEntries$1.L$0 = (Map) obj;
        communalWidgetRepositoryLocalImpl$widgetEntries$1.L$1 = (Map) obj2;
        return communalWidgetRepositoryLocalImpl$widgetEntries$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map = (Map) this.L$0;
        Map map2 = (Map) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            CommunalItemRank communalItemRank = (CommunalItemRank) entry.getKey();
            CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) entry.getValue();
            int i = communalWidgetItem.widgetId;
            String str = communalWidgetItem.componentName;
            int i2 = communalItemRank.rank;
            AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(i, map2);
            int i3 = communalWidgetItem.spanYNew;
            CommunalWidgetRepositoryLocalImpl.CommunalWidgetEntry communalWidgetEntry = new CommunalWidgetRepositoryLocalImpl.CommunalWidgetEntry();
            communalWidgetEntry.appWidgetId = i;
            communalWidgetEntry.componentName = str;
            communalWidgetEntry.rank = i2;
            communalWidgetEntry.spanY = i3;
            communalWidgetEntry.providerInfo = appWidgetProviderInfo;
            VarHandle.storeStoreFence();
            arrayList.add(communalWidgetEntry);
        }
        return arrayList;
    }
}
