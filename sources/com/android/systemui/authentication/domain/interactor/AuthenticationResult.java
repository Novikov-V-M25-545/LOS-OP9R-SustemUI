package com.android.systemui.authentication.domain.interactor;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationResult {
    public static final /* synthetic */ AuthenticationResult[] $VALUES;
    public static final AuthenticationResult FAILED;
    public static final AuthenticationResult SKIPPED;
    public static final AuthenticationResult SUCCEEDED;

    static {
        AuthenticationResult authenticationResult = new AuthenticationResult("SUCCEEDED", 0);
        SUCCEEDED = authenticationResult;
        AuthenticationResult authenticationResult2 = new AuthenticationResult("FAILED", 1);
        FAILED = authenticationResult2;
        AuthenticationResult authenticationResult3 = new AuthenticationResult("SKIPPED", 2);
        SKIPPED = authenticationResult3;
        AuthenticationResult[] authenticationResultArr = {authenticationResult, authenticationResult2, authenticationResult3};
        $VALUES = authenticationResultArr;
        EnumEntriesKt.enumEntries(authenticationResultArr);
    }

    public static AuthenticationResult valueOf(String str) {
        return (AuthenticationResult) Enum.valueOf(AuthenticationResult.class, str);
    }

    public static AuthenticationResult[] values() {
        return (AuthenticationResult[]) $VALUES.clone();
    }
}
