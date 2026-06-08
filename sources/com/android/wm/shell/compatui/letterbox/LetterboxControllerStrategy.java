package com.android.wm.shell.compatui.letterbox;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxControllerStrategy {
    public volatile LetterboxMode currentMode = LetterboxMode.SINGLE_SURFACE;
    public final LetterboxConfiguration letterboxConfiguration;
    public volatile boolean supportsInputSurface;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LetterboxMode {
        public static final /* synthetic */ LetterboxMode[] $VALUES;
        public static final LetterboxMode MULTIPLE_SURFACES;
        public static final LetterboxMode SINGLE_SURFACE;

        static {
            LetterboxMode letterboxMode = new LetterboxMode("SINGLE_SURFACE", 0);
            SINGLE_SURFACE = letterboxMode;
            LetterboxMode letterboxMode2 = new LetterboxMode("MULTIPLE_SURFACES", 1);
            MULTIPLE_SURFACES = letterboxMode2;
            LetterboxMode[] letterboxModeArr = {letterboxMode, letterboxMode2};
            $VALUES = letterboxModeArr;
            EnumEntriesKt.enumEntries(letterboxModeArr);
        }

        public static LetterboxMode valueOf(String str) {
            return (LetterboxMode) Enum.valueOf(LetterboxMode.class, str);
        }

        public static LetterboxMode[] values() {
            return (LetterboxMode[]) $VALUES.clone();
        }
    }

    public LetterboxControllerStrategy(LetterboxConfiguration letterboxConfiguration) {
        this.letterboxConfiguration = letterboxConfiguration;
    }
}
