package com.android.systemui.wallpapers.domain.interactor;

import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DisplayWallpaperPresentationInteractor {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WallpaperPresentationType {
        public static final /* synthetic */ WallpaperPresentationType[] $VALUES;
        public static final WallpaperPresentationType KEYGUARD;
        public static final WallpaperPresentationType NONE;
        public static final WallpaperPresentationType PROVISIONING;

        static {
            WallpaperPresentationType wallpaperPresentationType = new WallpaperPresentationType("NONE", 0);
            NONE = wallpaperPresentationType;
            WallpaperPresentationType wallpaperPresentationType2 = new WallpaperPresentationType("PROVISIONING", 1);
            PROVISIONING = wallpaperPresentationType2;
            WallpaperPresentationType wallpaperPresentationType3 = new WallpaperPresentationType("KEYGUARD", 2);
            KEYGUARD = wallpaperPresentationType3;
            WallpaperPresentationType[] wallpaperPresentationTypeArr = {wallpaperPresentationType, wallpaperPresentationType2, wallpaperPresentationType3};
            $VALUES = wallpaperPresentationTypeArr;
            EnumEntriesKt.enumEntries(wallpaperPresentationTypeArr);
        }

        public static WallpaperPresentationType valueOf(String str) {
            return (WallpaperPresentationType) Enum.valueOf(WallpaperPresentationType.class, str);
        }

        public static WallpaperPresentationType[] values() {
            return (WallpaperPresentationType[]) $VALUES.clone();
        }
    }

    StateFlow getPresentationFactoryFlow();
}
