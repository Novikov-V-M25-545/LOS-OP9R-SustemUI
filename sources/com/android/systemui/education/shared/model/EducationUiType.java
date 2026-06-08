package com.android.systemui.education.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EducationUiType {
    public static final /* synthetic */ EducationUiType[] $VALUES;
    public static final EducationUiType Notification;
    public static final EducationUiType Toast;

    static {
        EducationUiType educationUiType = new EducationUiType("Toast", 0);
        Toast = educationUiType;
        EducationUiType educationUiType2 = new EducationUiType("Notification", 1);
        Notification = educationUiType2;
        EducationUiType[] educationUiTypeArr = {educationUiType, educationUiType2};
        $VALUES = educationUiTypeArr;
        EnumEntriesKt.enumEntries(educationUiTypeArr);
    }

    public static EducationUiType valueOf(String str) {
        return (EducationUiType) Enum.valueOf(EducationUiType.class, str);
    }

    public static EducationUiType[] values() {
        return (EducationUiType[]) $VALUES.clone();
    }
}
