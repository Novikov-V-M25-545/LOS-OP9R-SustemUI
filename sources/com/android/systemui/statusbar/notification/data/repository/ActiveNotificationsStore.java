package com.android.systemui.statusbar.notification.data.repository;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.shared.ActivePipelineEntryModel;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveNotificationsStore {
    public final Map bundles;
    public final Map groups;
    public final Map individuals;
    public final Map rankingsMap;
    public final List renderList;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public Map bundles;
        public Map groups;
        public Map individuals;
        public Map rankingsMap;
        public List renderList;

        public final void trackNotifGroup(ActiveNotificationGroupModel activeNotificationGroupModel) {
            this.groups.put(activeNotificationGroupModel.key, activeNotificationGroupModel);
            Map map = this.individuals;
            ActiveNotificationModel activeNotificationModel = activeNotificationGroupModel.summary;
            map.put(activeNotificationModel.key, activeNotificationModel);
            for (ActiveNotificationModel activeNotificationModel2 : activeNotificationGroupModel.children) {
                this.individuals.put(activeNotificationModel2.key, activeNotificationModel2);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Key {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Bundle extends Key {
            public String key;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Bundle) && Intrinsics.areEqual(this.key, ((Bundle) obj).key);
            }

            public final int hashCode() {
                return this.key.hashCode();
            }

            public final String toString() {
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Bundle(key=", this.key, ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Group extends Key {
            public String key;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Group) && Intrinsics.areEqual(this.key, ((Group) obj).key);
            }

            public final int hashCode() {
                return this.key.hashCode();
            }

            public final String toString() {
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Group(key=", this.key, ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Individual extends Key {
            public String key;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Individual) && Intrinsics.areEqual(this.key, ((Individual) obj).key);
            }

            public final int hashCode() {
                return this.key.hashCode();
            }

            public final String toString() {
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Individual(key=", this.key, ")");
            }
        }
    }

    public ActiveNotificationsStore(Map map, Map map2, Map map3, List list, Map map4) {
        this.bundles = map;
        this.groups = map2;
        this.individuals = map3;
        this.renderList = list;
        this.rankingsMap = map4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveNotificationsStore)) {
            return false;
        }
        ActiveNotificationsStore activeNotificationsStore = (ActiveNotificationsStore) obj;
        return Intrinsics.areEqual(this.bundles, activeNotificationsStore.bundles) && Intrinsics.areEqual(this.groups, activeNotificationsStore.groups) && Intrinsics.areEqual(this.individuals, activeNotificationsStore.individuals) && Intrinsics.areEqual(this.renderList, activeNotificationsStore.renderList) && Intrinsics.areEqual(this.rankingsMap, activeNotificationsStore.rankingsMap);
    }

    public final ActivePipelineEntryModel get(Key key) {
        if (key instanceof Key.Bundle) {
            return (ActivePipelineEntryModel) this.bundles.get(((Key.Bundle) key).key);
        }
        if (key instanceof Key.Group) {
            return (ActivePipelineEntryModel) this.groups.get(((Key.Group) key).key);
        }
        if (key instanceof Key.Individual) {
            return (ActivePipelineEntryModel) this.individuals.get(((Key.Individual) key).key);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int hashCode() {
        return this.rankingsMap.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.renderList, (this.individuals.hashCode() + ((this.groups.hashCode() + (this.bundles.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "ActiveNotificationsStore(bundles=" + this.bundles + ", groups=" + this.groups + ", individuals=" + this.individuals + ", renderList=" + this.renderList + ", rankingsMap=" + this.rankingsMap + ")";
    }
}
