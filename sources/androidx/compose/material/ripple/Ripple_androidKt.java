package androidx.compose.material.ripple;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Ripple_androidKt {
    public static final boolean IsRunningInPreview = Intrinsics.areEqual(Build.DEVICE, "layoutlib");
}
