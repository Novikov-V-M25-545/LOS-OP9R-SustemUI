package com.android.systemui.plugins.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSceneKeys {
    public static final int $stable = 0;
    public static final LockscreenSceneKeys INSTANCE = new LockscreenSceneKeys();
    private static final SceneKey Lockscreen = new SceneKey(BcSmartspaceDataPlugin.UI_SURFACE_LOCK_SCREEN_AOD);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpperRegion {
        public static final int $stable = 0;
        public static final UpperRegion INSTANCE = new UpperRegion();

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class NarrowLayout {
            public static final int $stable = 0;
            public static final NarrowLayout INSTANCE = new NarrowLayout();
            private static final SceneKey LargeClock = new SceneKey("UpperRegion-NarrowLayout-LargeClock");
            private static final SceneKey SmallClock = new SceneKey("UpperRegion-NarrowLayout-SmallClock");

            private NarrowLayout() {
            }

            public final SceneKey getLargeClock() {
                return LargeClock;
            }

            public final SceneKey getSmallClock() {
                return SmallClock;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class WideLayout {
            public static final int $stable = 0;
            public static final WideLayout INSTANCE = new WideLayout();
            private static final SceneKey CenteredClock = new SceneKey("UpperRegion-WideLayout-CenteredClock");

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class TwoColumn {
                public static final int $stable = 0;
                public static final TwoColumn INSTANCE = new TwoColumn();
                private static final SceneKey LargeClock = new SceneKey("UpperRegion-WideLayout-TwoColumns-LargeClock");
                private static final SceneKey SmallClock = new SceneKey("UpperRegion-WideLayout-TwoColumns-SmallClock");

                private TwoColumn() {
                }

                public final SceneKey getLargeClock() {
                    return LargeClock;
                }

                public final SceneKey getSmallClock() {
                    return SmallClock;
                }
            }

            private WideLayout() {
            }

            public final SceneKey getCenteredClock() {
                return CenteredClock;
            }
        }

        private UpperRegion() {
        }
    }

    private LockscreenSceneKeys() {
    }

    public final SceneKey getLockscreen() {
        return Lockscreen;
    }
}
