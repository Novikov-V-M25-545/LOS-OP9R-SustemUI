package com.android.systemui.decor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedCornerDecorProviderImplKt {
    public static final int access$toLayoutGravity(int i, int i2) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i == 0) {
                        return 5;
                    }
                    if (i == 1) {
                        return 80;
                    }
                    if (i != 2) {
                        return 48;
                    }
                } else {
                    if (i == 0) {
                        return 48;
                    }
                    if (i == 1) {
                        return 5;
                    }
                    if (i == 2) {
                        return 80;
                    }
                }
            } else {
                if (i == 0) {
                    return 80;
                }
                if (i != 1) {
                    return i != 2 ? 5 : 48;
                }
            }
        } else if (i != 0) {
            if (i != 1) {
                return i != 2 ? 80 : 5;
            }
            return 48;
        }
        return 3;
    }
}
