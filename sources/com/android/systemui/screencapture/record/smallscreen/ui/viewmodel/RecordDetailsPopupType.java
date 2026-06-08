package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordDetailsPopupType {
    public static final /* synthetic */ RecordDetailsPopupType[] $VALUES;
    public static final RecordDetailsPopupType AppSelector;
    public static final RecordDetailsPopupType Settings;

    static {
        RecordDetailsPopupType recordDetailsPopupType = new RecordDetailsPopupType("Settings", 0);
        Settings = recordDetailsPopupType;
        RecordDetailsPopupType recordDetailsPopupType2 = new RecordDetailsPopupType("AppSelector", 1);
        AppSelector = recordDetailsPopupType2;
        RecordDetailsPopupType[] recordDetailsPopupTypeArr = {recordDetailsPopupType, recordDetailsPopupType2, new RecordDetailsPopupType("MarkupColorSelector", 2)};
        $VALUES = recordDetailsPopupTypeArr;
        EnumEntriesKt.enumEntries(recordDetailsPopupTypeArr);
    }

    public static RecordDetailsPopupType valueOf(String str) {
        return (RecordDetailsPopupType) Enum.valueOf(RecordDetailsPopupType.class, str);
    }

    public static RecordDetailsPopupType[] values() {
        return (RecordDetailsPopupType[]) $VALUES.clone();
    }
}
