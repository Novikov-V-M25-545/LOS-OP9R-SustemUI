package androidx.slice.compat;

import android.content.ContentProviderClient;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SliceProviderCompat$ProviderHolder$Api24Impl {
    public static void close(ContentProviderClient contentProviderClient) {
        contentProviderClient.close();
    }
}
