package com.android.systemui.statusbar.notification.collection.coordinator.dagger;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.notification.collection.coordinator.NotifCoordinators;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ReferenceCoordinatorsModule_NotifCoordinatorsFactory implements Provider {
    public static NotifCoordinators notifCoordinators(DaggerReferenceGlobalRootComponent.CoordinatorsSubcomponentFactory coordinatorsSubcomponentFactory) {
        NotifCoordinators notifCoordinators = ((DaggerReferenceGlobalRootComponent.CoordinatorsSubcomponentImpl) coordinatorsSubcomponentFactory.create()).getNotifCoordinators();
        notifCoordinators.getClass();
        return notifCoordinators;
    }
}
