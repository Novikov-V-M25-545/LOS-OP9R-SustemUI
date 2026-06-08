package com.android.wm.shell.bubbles;

import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleLogger {
    public final UiEventLogger mUiEventLogger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum Event implements UiEventLogger.UiEventEnum {
        BUBBLE_OVERFLOW_ADD_USER_GESTURE(483),
        BUBBLE_OVERFLOW_ADD_AGED(484),
        BUBBLE_OVERFLOW_REMOVE_MAX_REACHED(485),
        BUBBLE_OVERFLOW_REMOVE_CANCEL(486),
        BUBBLE_OVERFLOW_REMOVE_GROUP_CANCEL(487),
        BUBBLE_OVERFLOW_REMOVE_NO_LONGER_BUBBLE(488),
        BUBBLE_OVERFLOW_REMOVE_BACK_TO_STACK(489),
        BUBBLE_OVERFLOW_REMOVE_BLOCKED(490),
        BUBBLE_OVERFLOW_SELECTED(600),
        BUBBLE_OVERFLOW_RECOVER(691),
        BUBBLE_SESSION_STARTED(2422),
        BUBBLE_SESSION_ENDED(2423),
        BUBBLE_SESSION_SWITCHED_TO(2427),
        BUBBLE_SESSION_SWITCHED_FROM(2428),
        BUBBLE_CREATED_FROM_NOTIF(2432),
        BUBBLE_CREATED_FROM_NOTIF_BUBBLE_BUTTON(2433),
        BUBBLE_CREATED_FROM_ALL_APPS_ICON_MENU(2436),
        BUBBLE_CREATED_FROM_LAUNCHER_ICON_MENU(2437),
        BUBBLE_CREATED_FROM_HOTSEAT_ICON_MENU(2456),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1927),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1928),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1929),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1930),
        BUBBLE_BAR_BUBBLE_DISMISSED_DRAG_BUBBLE(1931),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1932),
        BUBBLE_BAR_BUBBLE_DISMISSED_APP_MENU(1933),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1934),
        BUBBLE_BAR_DISMISSED_DRAG_BAR(1935),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1936),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1937),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1938),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1939),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1940),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1941),
        BUBBLE_BAR_APP_MENU_OPT_OUT(1942),
        BUBBLE_BAR_APP_MENU_GO_TO_SETTINGS(1943),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1944),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1945),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1946),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1947),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(1948),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(1949),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(2082),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(2083),
        BUBBLE_BAR_BUBBLE_SWITCHED(1977),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(2146),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(2147),
        BUBBLE_BAR_SESSION_STARTED(2424),
        BUBBLE_BAR_SESSION_ENDED(2425),
        BUBBLE_BAR_SESSION_SWITCHED_TO(2429),
        BUBBLE_BAR_SESSION_SWITCHED_FROM(2430),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_NOTIF(2438),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_NOTIF_BUBBLE_BUTTON(2439),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_DRAG(2440),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_DRAG(2441),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_MENU(2442),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_LAUNCHER_ICON_MENU(2443),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_MENU(2444),
        /* JADX INFO: Fake field, exist only in values array */
        BUBBLE_BAR_CREATED_FROM_HOTSEAT_ICON_MENU(2457);

        public static final Event BUBBLE_BAR_BUBBLE_ACTIVITY_FINISH = null;
        public static final Event BUBBLE_BAR_BUBBLE_POSTED = null;
        public static final Event BUBBLE_BAR_BUBBLE_REMOVED_BLOCKED = null;
        public static final Event BUBBLE_BAR_BUBBLE_REMOVED_CANCELED = null;
        public static final Event BUBBLE_BAR_BUBBLE_UPDATED = null;
        public static final Event BUBBLE_BAR_COLLAPSED = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_DRAG = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_MENU = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_HOTSEAT_ICON_MENU = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_LAUNCHER_ICON_MENU = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_NOTIF = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_NOTIF_BUBBLE_BUTTON = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_DRAG = null;
        public static final Event BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_MENU = null;
        public static final Event BUBBLE_BAR_EXPANDED = null;
        public static final Event BUBBLE_BAR_OVERFLOW_ADD_AGED = null;
        private final int mId;

        Event(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    public BubbleLogger(UiEventLogger uiEventLogger) {
        this.mUiEventLogger = uiEventLogger;
    }

    public final void log(Bubble bubble, UiEventLogger.UiEventEnum uiEventEnum) {
        this.mUiEventLogger.logWithInstanceId(uiEventEnum, bubble.mAppUid, bubble.mPackageName, bubble.mInstanceId);
    }

    public final void logEntryPoint(EntryPoint entryPoint, String str) {
        Event event;
        switch (entryPoint.ordinal()) {
            case 0:
            case 4:
            case 5:
                event = null;
                break;
            case 1:
                event = Event.BUBBLE_CREATED_FROM_LAUNCHER_ICON_MENU;
                break;
            case 2:
                event = Event.BUBBLE_CREATED_FROM_ALL_APPS_ICON_MENU;
                break;
            case 3:
                event = Event.BUBBLE_CREATED_FROM_HOTSEAT_ICON_MENU;
                break;
            case 6:
                event = Event.BUBBLE_CREATED_FROM_NOTIF;
                break;
            case 7:
                event = Event.BUBBLE_CREATED_FROM_NOTIF_BUBBLE_BUTTON;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (event != null) {
            this.mUiEventLogger.log(event, 0, str);
        }
    }
}
