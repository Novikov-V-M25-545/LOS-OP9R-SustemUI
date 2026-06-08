package com.android.systemui.statusbar.notification.domain.interactor;

import android.content.Context;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RenderNotificationListInteractorKt {
    public static final ActiveNotificationsStore access$buildActiveNotificationsStore(ActiveNotificationsStore activeNotificationsStore, SectionStyleProvider sectionStyleProvider, Context context, RenderNotificationListInteractor$$ExternalSyntheticLambda0 renderNotificationListInteractor$$ExternalSyntheticLambda0) {
        ActiveNotificationsStoreBuilder activeNotificationsStoreBuilder = new ActiveNotificationsStoreBuilder();
        activeNotificationsStoreBuilder.existingModels = activeNotificationsStore;
        activeNotificationsStoreBuilder.sectionStyleProvider = sectionStyleProvider;
        activeNotificationsStoreBuilder.context = context;
        ActiveNotificationsStore.Builder builder = new ActiveNotificationsStore.Builder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        builder.bundles = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        builder.groups = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        builder.individuals = linkedHashMap3;
        ArrayList arrayList = new ArrayList();
        builder.renderList = arrayList;
        builder.rankingsMap = MapsKt.emptyMap();
        VarHandle.storeStoreFence();
        activeNotificationsStoreBuilder.builder = builder;
        VarHandle.storeStoreFence();
        renderNotificationListInteractor$$ExternalSyntheticLambda0.invoke(activeNotificationsStoreBuilder);
        return new ActiveNotificationsStore(linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, builder.rankingsMap);
    }
}
