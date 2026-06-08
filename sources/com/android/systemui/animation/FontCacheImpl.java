package com.android.systemui.animation;

import android.util.LruCache;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontCacheImpl {
    public final LruCache interpCache = new LruCache(60);
    public final LruCache verFontCache = new LruCache(60);
}
