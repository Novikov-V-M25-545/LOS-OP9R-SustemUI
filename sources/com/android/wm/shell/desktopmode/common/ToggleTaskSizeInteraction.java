package com.android.wm.shell.desktopmode.common;

import android.graphics.Rect;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToggleTaskSizeInteraction {
    public final Rect animationStartBounds;
    public final Integer cujTracing;
    public final Direction direction;
    public final DesktopModeEventLogger$Companion$InputMethod inputMethod;
    public final String jankTag;
    public final DesktopModeEventLogger$Companion$ResizeTrigger resizeTrigger;
    public final Source source;
    public final DesktopModeUiEventLogger.DesktopUiEventEnum uiEvent;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AmbiguousSource {
        public static final /* synthetic */ AmbiguousSource[] $VALUES;
        public static final AmbiguousSource DOUBLE_TAP;
        public static final AmbiguousSource HEADER_BUTTON;
        public static final AmbiguousSource MAXIMIZE_MENU;

        static {
            AmbiguousSource ambiguousSource = new AmbiguousSource("HEADER_BUTTON", 0);
            HEADER_BUTTON = ambiguousSource;
            AmbiguousSource ambiguousSource2 = new AmbiguousSource("MAXIMIZE_MENU", 1);
            MAXIMIZE_MENU = ambiguousSource2;
            AmbiguousSource ambiguousSource3 = new AmbiguousSource("DOUBLE_TAP", 2);
            DOUBLE_TAP = ambiguousSource3;
            AmbiguousSource[] ambiguousSourceArr = {ambiguousSource, ambiguousSource2, ambiguousSource3};
            $VALUES = ambiguousSourceArr;
            EnumEntriesKt.enumEntries(ambiguousSourceArr);
        }

        public static AmbiguousSource valueOf(String str) {
            return (AmbiguousSource) Enum.valueOf(AmbiguousSource.class, str);
        }

        public static AmbiguousSource[] values() {
            return (AmbiguousSource[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Direction {
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction MAXIMIZE;
        public static final Direction RESTORE;

        static {
            Direction direction = new Direction("MAXIMIZE", 0);
            MAXIMIZE = direction;
            Direction direction2 = new Direction("RESTORE", 1);
            RESTORE = direction2;
            Direction[] directionArr = {direction, direction2};
            $VALUES = directionArr;
            EnumEntriesKt.enumEntries(directionArr);
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Source {
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source DOUBLE_TAP_TO_MAXIMIZE;
        public static final Source DOUBLE_TAP_TO_RESTORE;
        public static final Source HEADER_BUTTON_TO_MAXIMIZE;
        public static final Source HEADER_BUTTON_TO_RESTORE;
        public static final Source HEADER_DRAG_TO_TOP;
        public static final Source KEYBOARD_SHORTCUT;
        public static final Source MAXIMIZE_MENU_TO_MAXIMIZE;
        public static final Source MAXIMIZE_MENU_TO_RESTORE;

        static {
            Source source = new Source("HEADER_BUTTON_TO_MAXIMIZE", 0);
            HEADER_BUTTON_TO_MAXIMIZE = source;
            Source source2 = new Source("HEADER_BUTTON_TO_RESTORE", 1);
            HEADER_BUTTON_TO_RESTORE = source2;
            Source source3 = new Source("KEYBOARD_SHORTCUT", 2);
            KEYBOARD_SHORTCUT = source3;
            Source source4 = new Source("HEADER_DRAG_TO_TOP", 3);
            HEADER_DRAG_TO_TOP = source4;
            Source source5 = new Source("MAXIMIZE_MENU_TO_MAXIMIZE", 4);
            MAXIMIZE_MENU_TO_MAXIMIZE = source5;
            Source source6 = new Source("MAXIMIZE_MENU_TO_RESTORE", 5);
            MAXIMIZE_MENU_TO_RESTORE = source6;
            Source source7 = new Source("DOUBLE_TAP_TO_MAXIMIZE", 6);
            DOUBLE_TAP_TO_MAXIMIZE = source7;
            Source source8 = new Source("DOUBLE_TAP_TO_RESTORE", 7);
            DOUBLE_TAP_TO_RESTORE = source8;
            Source[] sourceArr = {source, source2, source3, source4, source5, source6, source7, source8};
            $VALUES = sourceArr;
            EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }
    }

    public ToggleTaskSizeInteraction(Direction direction, Source source, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod, Rect rect) {
        DesktopModeUiEventLogger.DesktopUiEventEnum desktopUiEventEnum;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger;
        Integer num = 104;
        this.direction = direction;
        this.source = source;
        this.inputMethod = desktopModeEventLogger$Companion$InputMethod;
        this.animationStartBounds = rect;
        String str = "caption_bar_button";
        switch (source.ordinal()) {
            case 0:
            case 1:
                break;
            case 2:
            case 3:
                str = null;
                break;
            case 4:
            case 5:
                str = "maximize_menu";
                break;
            case 6:
            case 7:
                str = "double_tap";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.jankTag = str;
        switch (source.ordinal()) {
            case 0:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_TAP;
                break;
            case 1:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_RESTORE_BUTTON_TAP;
                break;
            case 2:
            case 3:
                desktopUiEventEnum = null;
                break;
            case 4:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_MAXIMIZE;
                break;
            case 5:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_RESTORE;
                break;
            case 6:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_MAXIMIZE;
                break;
            case 7:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_RESTORE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.uiEvent = desktopUiEventEnum;
        switch (source.ordinal()) {
            case 0:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.MAXIMIZE_BUTTON;
                break;
            case 1:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.MAXIMIZE_BUTTON;
                break;
            case 2:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.UNKNOWN_RESIZE_TRIGGER;
                break;
            case 3:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.DRAG_TO_TOP_RESIZE_TRIGGER;
                break;
            case 4:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.MAXIMIZE_MENU;
                break;
            case 5:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.MAXIMIZE_MENU;
                break;
            case 6:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.DOUBLE_TAP_APP_HEADER;
                break;
            case 7:
                desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.DOUBLE_TAP_APP_HEADER;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.resizeTrigger = desktopModeEventLogger$Companion$ResizeTrigger;
        switch (source.ordinal()) {
            case 0:
            case 4:
            case 6:
                break;
            case 1:
            case 5:
            case 7:
                num = 119;
                break;
            case 2:
            case 3:
                num = null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.cujTracing = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToggleTaskSizeInteraction)) {
            return false;
        }
        ToggleTaskSizeInteraction toggleTaskSizeInteraction = (ToggleTaskSizeInteraction) obj;
        return this.direction == toggleTaskSizeInteraction.direction && this.source == toggleTaskSizeInteraction.source && this.inputMethod == toggleTaskSizeInteraction.inputMethod && Intrinsics.areEqual(this.animationStartBounds, toggleTaskSizeInteraction.animationStartBounds);
    }

    public final int hashCode() {
        int iHashCode = (this.inputMethod.hashCode() + ((this.source.hashCode() + (this.direction.hashCode() * 31)) * 31)) * 31;
        Rect rect = this.animationStartBounds;
        return iHashCode + (rect == null ? 0 : rect.hashCode());
    }

    public final String toString() {
        return "ToggleTaskSizeInteraction(direction=" + this.direction + ", source=" + this.source + ", inputMethod=" + this.inputMethod + ", animationStartBounds=" + this.animationStartBounds + ")";
    }
}
