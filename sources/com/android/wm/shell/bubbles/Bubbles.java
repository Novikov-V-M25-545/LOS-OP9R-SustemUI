package com.android.wm.shell.bubbles;

import com.android.app.viewcapture.data.ViewNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface Bubbles {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface BubbleExpandListener {
        void onBubbleExpandChanged(String str, boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface BubbleMetadataFlagListener {
        void onBubbleMetadataFlagChanged(Bubble bubble);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface BubbleStateListener {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PendingIntentCanceledListener {
    }

    static String dismissReasonToString(int i) {
        switch (i) {
            case 1:
                return "USER_GESTURE";
            case 2:
                return "AGED";
            case 3:
                return "TASK_FINISHED";
            case 4:
                return "BLOCKED";
            case 5:
                return "NOTIF_CANCEL";
            case 6:
                return "ACCESSIBILITY_ACTION";
            case 7:
                return "NO_LONGER_BUBBLE";
            case 8:
                return "USER_CHANGED";
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return "GROUP_CANCELLED";
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "INVALID_INTENT";
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "OVERFLOW_MAX_REACHED";
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "SHORTCUT_REMOVED";
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return "PACKAGE_REMOVED";
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "NO_BUBBLE_UP";
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return "RELOAD_FROM_DISK";
            case 16:
                return "USER_ACCOUNT_REMOVED";
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return "SWITCH_TO_STACK";
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return "USER_GESTURE_FROM_LAUNCHER";
            default:
                return "UNKNOWN";
        }
    }
}
