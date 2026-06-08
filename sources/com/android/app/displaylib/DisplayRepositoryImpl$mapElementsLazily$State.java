package com.android.app.displaylib;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl$mapElementsLazily$State {
    public final Set previousSet;
    public final Set resultSet;
    public final Map valueMap;

    public DisplayRepositoryImpl$mapElementsLazily$State(Set set, Map map, Set set2) {
        this.previousSet = set;
        this.valueMap = map;
        this.resultSet = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayRepositoryImpl$mapElementsLazily$State)) {
            return false;
        }
        DisplayRepositoryImpl$mapElementsLazily$State displayRepositoryImpl$mapElementsLazily$State = (DisplayRepositoryImpl$mapElementsLazily$State) obj;
        return Intrinsics.areEqual(this.previousSet, displayRepositoryImpl$mapElementsLazily$State.previousSet) && Intrinsics.areEqual(this.valueMap, displayRepositoryImpl$mapElementsLazily$State.valueMap) && Intrinsics.areEqual(this.resultSet, displayRepositoryImpl$mapElementsLazily$State.resultSet);
    }

    public final int hashCode() {
        return this.resultSet.hashCode() + ((this.valueMap.hashCode() + (this.previousSet.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "State(previousSet=" + this.previousSet + ", valueMap=" + this.valueMap + ", resultSet=" + this.resultSet + ")";
    }
}
