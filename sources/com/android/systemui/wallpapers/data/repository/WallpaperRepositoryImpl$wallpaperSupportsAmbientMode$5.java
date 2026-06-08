package com.android.systemui.wallpapers.data.repository;

import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5 extends AdaptedFunctionReference implements Function4 {
    public static final WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5 INSTANCE = new WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5();

    public WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = WallpaperRepositoryImpl.TAG;
        return new Triple((Unit) obj, (Unit) obj2, (Unit) obj3);
    }
}
