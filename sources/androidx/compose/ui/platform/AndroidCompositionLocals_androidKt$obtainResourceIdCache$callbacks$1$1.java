package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import androidx.compose.ui.res.ResourceIdCache;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 implements ComponentCallbacks2 {
    public /* synthetic */ ResourceIdCache $resourceIdCache;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ResourceIdCache resourceIdCache = this.$resourceIdCache;
        synchronized (resourceIdCache) {
            resourceIdCache.resIdPathMap.clear();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ResourceIdCache resourceIdCache = this.$resourceIdCache;
        synchronized (resourceIdCache) {
            resourceIdCache.resIdPathMap.clear();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ResourceIdCache resourceIdCache = this.$resourceIdCache;
        synchronized (resourceIdCache) {
            resourceIdCache.resIdPathMap.clear();
        }
    }
}
