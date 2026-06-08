package com.android.systemui.biometrics.domain.interactor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class CredentialInteractorKt$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[UserType.values().length];
        try {
            UserType userType = UserType.PRIMARY;
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            UserType userType2 = UserType.PRIMARY;
            iArr[1] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            UserType userType3 = UserType.PRIMARY;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
