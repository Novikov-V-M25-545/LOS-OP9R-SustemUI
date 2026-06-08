package com.android.systemui.statusbar.notification.collection.coordinator;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class GroupLocation {
    public static final /* synthetic */ GroupLocation[] $VALUES;
    public static final GroupLocation Bundle;
    public static final GroupLocation Child;
    public static final GroupLocation Detached;
    public static final GroupLocation Isolated;
    public static final GroupLocation Summary;

    static {
        GroupLocation groupLocation = new GroupLocation("Detached", 0);
        Detached = groupLocation;
        GroupLocation groupLocation2 = new GroupLocation("Isolated", 1);
        Isolated = groupLocation2;
        GroupLocation groupLocation3 = new GroupLocation("Summary", 2);
        Summary = groupLocation3;
        GroupLocation groupLocation4 = new GroupLocation("Child", 3);
        Child = groupLocation4;
        GroupLocation groupLocation5 = new GroupLocation("Bundle", 4);
        Bundle = groupLocation5;
        GroupLocation[] groupLocationArr = {groupLocation, groupLocation2, groupLocation3, groupLocation4, groupLocation5};
        $VALUES = groupLocationArr;
        EnumEntriesKt.enumEntries(groupLocationArr);
    }

    public static GroupLocation valueOf(String str) {
        return (GroupLocation) Enum.valueOf(GroupLocation.class, str);
    }

    public static GroupLocation[] values() {
        return (GroupLocation[]) $VALUES.clone();
    }
}
