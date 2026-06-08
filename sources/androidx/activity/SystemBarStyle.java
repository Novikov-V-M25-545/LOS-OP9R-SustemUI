package androidx.activity;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SystemBarStyle {
    public static final Companion Companion = null;
    public int darkScrim;
    public SystemBarStyle$Companion$$ExternalSyntheticLambda0 detectDarkMode;
    public int lightScrim;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static SystemBarStyle auto$default(int i, int i2) {
            SystemBarStyle$Companion$$ExternalSyntheticLambda0 systemBarStyle$Companion$$ExternalSyntheticLambda0 = new SystemBarStyle$Companion$$ExternalSyntheticLambda0();
            SystemBarStyle systemBarStyle = new SystemBarStyle();
            systemBarStyle.lightScrim = i;
            systemBarStyle.darkScrim = i2;
            systemBarStyle.detectDarkMode = systemBarStyle$Companion$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            return systemBarStyle;
        }
    }
}
