package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingButtonClick {
    public static final /* synthetic */ AudioSharingButtonClick[] $VALUES;
    public static final AudioSharingButtonClick CHECK_MARK;
    public static final AudioSharingButtonClick PLUS_BUTTON;

    static {
        AudioSharingButtonClick audioSharingButtonClick = new AudioSharingButtonClick("PLUS_BUTTON", 0);
        PLUS_BUTTON = audioSharingButtonClick;
        AudioSharingButtonClick audioSharingButtonClick2 = new AudioSharingButtonClick("CHECK_MARK", 1);
        CHECK_MARK = audioSharingButtonClick2;
        AudioSharingButtonClick[] audioSharingButtonClickArr = {audioSharingButtonClick, audioSharingButtonClick2};
        $VALUES = audioSharingButtonClickArr;
        EnumEntriesKt.enumEntries(audioSharingButtonClickArr);
    }

    public static AudioSharingButtonClick valueOf(String str) {
        return (AudioSharingButtonClick) Enum.valueOf(AudioSharingButtonClick.class, str);
    }

    public static AudioSharingButtonClick[] values() {
        return (AudioSharingButtonClick[]) $VALUES.clone();
    }
}
