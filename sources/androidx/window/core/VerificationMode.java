package androidx.window.core;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VerificationMode {
    public static final /* synthetic */ VerificationMode[] $VALUES;
    public static final VerificationMode LOG;
    public static final VerificationMode QUIET;
    public static final VerificationMode STRICT;

    static {
        VerificationMode verificationMode = new VerificationMode("STRICT", 0);
        STRICT = verificationMode;
        VerificationMode verificationMode2 = new VerificationMode("LOG", 1);
        LOG = verificationMode2;
        VerificationMode verificationMode3 = new VerificationMode("QUIET", 2);
        QUIET = verificationMode3;
        VerificationMode[] verificationModeArr = {verificationMode, verificationMode2, verificationMode3};
        $VALUES = verificationModeArr;
        EnumEntriesKt.enumEntries(verificationModeArr);
    }

    public static VerificationMode valueOf(String str) {
        return (VerificationMode) Enum.valueOf(VerificationMode.class, str);
    }

    public static VerificationMode[] values() {
        return (VerificationMode[]) $VALUES.clone();
    }
}
