package com.android.systemui.plugins.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.HighestZIndexContentPicker$invoke$1;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.StaticElementContentPicker;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenElementKeys {
    public static final int $stable;
    private static final ElementKey AmbientIndicationArea;
    private static final ElementKey BehindScrim;
    private static final StaticElementContentPicker ContentPicker;
    public static final LockscreenElementKeys INSTANCE = new LockscreenElementKeys();
    private static final ElementKey IndicationArea;
    private static final ElementKey LockIcon;
    private static final ElementKey MediaCarousel;
    private static final ElementKey Root;
    private static final ElementKey SettingsMenu;
    private static final ElementKey StatusBar;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Clock {
        public static final int $stable = 0;
        public static final Clock INSTANCE = new Clock();
        private static final MovableElementKey Large;
        private static final MovableElementKey Small;

        static {
            LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
            Large = new MovableElementKey("LargeClock", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
            Small = new MovableElementKey("SmallClock", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
        }

        private Clock() {
        }

        public final MovableElementKey getLarge() {
            return Large;
        }

        public final MovableElementKey getSmall() {
            return Small;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Notifications {
        public static final int $stable = 0;
        public static final Notifications INSTANCE = new Notifications();
        private static final ElementKey Stack = new ElementKey("LockscreenNotificationStack", null, null, false, 14, null);

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AOD {
            public static final int $stable = 0;
            public static final AOD INSTANCE = new AOD();
            private static final ElementKey IconShelf = new ElementKey("AODNotificationIconShelf", null, null, false, 14, null);
            private static final ElementKey Promoted = new ElementKey("AODPromotedNotifications", null, null, false, 14, null);

            private AOD() {
            }

            public final ElementKey getIconShelf() {
                return IconShelf;
            }

            public final ElementKey getPromoted() {
                return Promoted;
            }
        }

        private Notifications() {
        }

        public final ElementKey getStack() {
            return Stack;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Region {
        public static final int $stable = 0;
        public static final Region INSTANCE = new Region();
        private static final ElementKey Upper = new ElementKey("LockscreenUpperRegion", null, null, false, 14, null);
        private static final ElementKey Lower = new ElementKey("LockscreenLowerRegion", null, null, false, 14, null);

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Clock {
            public static final int $stable = 0;
            public static final Clock INSTANCE = new Clock();
            private static final ElementKey Large = new ElementKey("LargeClockRegion", null, null, false, 14, null);
            private static final ElementKey Small = new ElementKey("SmallClockRegion", null, null, false, 14, null);

            private Clock() {
            }

            public final ElementKey getLarge() {
                return Large;
            }

            public final ElementKey getSmall() {
                return Small;
            }
        }

        private Region() {
        }

        public final ElementKey getLower() {
            return Lower;
        }

        public final ElementKey getUpper() {
            return Upper;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Shortcuts {
        public static final int $stable = 0;
        public static final Shortcuts INSTANCE = new Shortcuts();
        private static final ElementKey Start = new ElementKey("ShortcutStart", null, null, false, 14, null);
        private static final ElementKey End = new ElementKey("ShortcutEnd", null, null, false, 14, null);

        private Shortcuts() {
        }

        public final ElementKey getEnd() {
            return End;
        }

        public final ElementKey getStart() {
            return Start;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Smartspace {
        public static final int $stable = 0;
        public static final Smartspace INSTANCE = new Smartspace();
        private static final MovableElementKey Cards = new MovableElementKey("SmartspaceCards", LockscreenElementKeys.INSTANCE.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class DWA {
            public static final int $stable = 0;
            public static final DWA INSTANCE = new DWA();

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class LargeClock {
                public static final int $stable = 0;
                private static final MovableElementKey Above;
                private static final MovableElementKey Below;
                public static final LargeClock INSTANCE = new LargeClock();

                static {
                    LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
                    Above = new MovableElementKey("SmartspaceDWA-LargeClock-Above", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                    Below = new MovableElementKey("SmartspaceDWA-LargeClock-Below", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                }

                private LargeClock() {
                }

                public final MovableElementKey getAbove() {
                    return Above;
                }

                public final MovableElementKey getBelow() {
                    return Below;
                }
            }

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class SmallClock {
                public static final int $stable = 0;
                private static final MovableElementKey Column;
                public static final SmallClock INSTANCE = new SmallClock();
                private static final MovableElementKey Row;

                static {
                    LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
                    Column = new MovableElementKey("SmartspaceDWA-SmallClock-Column", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                    Row = new MovableElementKey("SmartspaceDWA-SmallClock-Row", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                }

                private SmallClock() {
                }

                public final MovableElementKey getColumn() {
                    return Column;
                }

                public final MovableElementKey getRow() {
                    return Row;
                }
            }

            private DWA() {
            }
        }

        private Smartspace() {
        }

        public final MovableElementKey getCards() {
            return Cards;
        }
    }

    static {
        SceneKey lockscreen = LockscreenSceneKeys.INSTANCE.getLockscreen();
        LockscreenSceneKeys.UpperRegion.NarrowLayout narrowLayout = LockscreenSceneKeys.UpperRegion.NarrowLayout.INSTANCE;
        SceneKey largeClock = narrowLayout.getLargeClock();
        SceneKey smallClock = narrowLayout.getSmallClock();
        SceneKey centeredClock = LockscreenSceneKeys.UpperRegion.WideLayout.INSTANCE.getCenteredClock();
        LockscreenSceneKeys.UpperRegion.WideLayout.TwoColumn twoColumn = LockscreenSceneKeys.UpperRegion.WideLayout.TwoColumn.INSTANCE;
        Set set = ArraysKt.toSet(new SceneKey[]{lockscreen, largeClock, smallClock, centeredClock, twoColumn.getLargeClock(), twoColumn.getSmallClock()});
        HighestZIndexContentPicker$invoke$1 highestZIndexContentPicker$invoke$1 = new HighestZIndexContentPicker$invoke$1();
        highestZIndexContentPicker$invoke$1.contents = set;
        VarHandle.storeStoreFence();
        ContentPicker = highestZIndexContentPicker$invoke$1;
        Root = new ElementKey("LockscreenRoot", null, null, false, 14, null);
        BehindScrim = new ElementKey("LockscreenBehindScrim", null, null, false, 14, null);
        MediaCarousel = new ElementKey("LockscreenMediaCarousel", null, null, false, 14, null);
        LockIcon = new ElementKey("LockIcon", null, null, false, 14, null);
        SettingsMenu = new ElementKey("SettingsMenu", null, null, false, 14, null);
        StatusBar = new ElementKey("LockscreenStatusBar", null, null, false, 14, null);
        IndicationArea = new ElementKey("IndicationArea", null, null, false, 14, null);
        AmbientIndicationArea = new ElementKey("AmbientIndicationArea", null, null, false, 14, null);
        $stable = 8;
    }

    private LockscreenElementKeys() {
    }

    public final ElementKey getAmbientIndicationArea() {
        return AmbientIndicationArea;
    }

    public final ElementKey getBehindScrim() {
        return BehindScrim;
    }

    public final StaticElementContentPicker getContentPicker() {
        return ContentPicker;
    }

    public final ElementKey getIndicationArea() {
        return IndicationArea;
    }

    public final ElementKey getLockIcon() {
        return LockIcon;
    }

    public final ElementKey getMediaCarousel() {
        return MediaCarousel;
    }

    public final ElementKey getRoot() {
        return Root;
    }

    public final ElementKey getSettingsMenu() {
        return SettingsMenu;
    }

    public final ElementKey getStatusBar() {
        return StatusBar;
    }
}
