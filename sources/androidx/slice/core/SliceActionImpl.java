package androidx.slice.core;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceItem;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceActionImpl implements SliceAction {
    public final PendingIntent mAction;
    public final SliceItem mActionItem;
    public final String mActionKey;
    public final ActionType mActionType;
    public final CharSequence mContentDescription;
    public final long mDateTimeMillis;
    public final IconCompat mIcon;
    public final int mImageMode;
    public boolean mIsActivity;
    public final boolean mIsChecked;
    public final int mPriority;
    public final SliceItem mSliceItem;
    public final CharSequence mTitle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class ActionType {
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType DATE_PICKER;
        public static final ActionType DEFAULT;
        public static final ActionType TIME_PICKER;
        public static final ActionType TOGGLE;

        static {
            ActionType actionType = new ActionType("DEFAULT", 0);
            DEFAULT = actionType;
            ActionType actionType2 = new ActionType("TOGGLE", 1);
            TOGGLE = actionType2;
            ActionType actionType3 = new ActionType("DATE_PICKER", 2);
            DATE_PICKER = actionType3;
            ActionType actionType4 = new ActionType("TIME_PICKER", 3);
            TIME_PICKER = actionType4;
            $VALUES = new ActionType[]{actionType, actionType2, actionType3, actionType4};
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }
    }

    public SliceActionImpl(PendingIntent pendingIntent, IconCompat iconCompat, int i, CharSequence charSequence) {
        this.mActionType = ActionType.DEFAULT;
        this.mPriority = -1;
        this.mDateTimeMillis = -1L;
        this.mAction = pendingIntent;
        this.mIcon = iconCompat;
        this.mTitle = charSequence;
        this.mImageMode = i;
    }

    public static int parseImageMode(SliceItem sliceItem) {
        if (ArrayUtils.contains(sliceItem.mHints, "show_label")) {
            return 6;
        }
        if (ArrayUtils.contains(sliceItem.mHints, "no_tint")) {
            return ArrayUtils.contains(sliceItem.mHints, "raw") ? ArrayUtils.contains(sliceItem.mHints, "large") ? 4 : 3 : ArrayUtils.contains(sliceItem.mHints, "large") ? 2 : 1;
        }
        return 0;
    }

    public final Slice.Builder buildSliceContent(Slice.Builder builder) {
        Slice.Builder builder2 = new Slice.Builder(builder);
        IconCompat iconCompat = this.mIcon;
        if (iconCompat != null) {
            int i = this.mImageMode;
            builder2.addIcon(iconCompat, null, i == 6 ? new String[]{"show_label"} : i == 0 ? new String[0] : new String[]{"no_tint"});
        }
        CharSequence charSequence = this.mTitle;
        if (charSequence != null) {
            builder2.addText(charSequence, null, "title");
        }
        CharSequence charSequence2 = this.mContentDescription;
        if (charSequence2 != null) {
            builder2.addText(charSequence2, "content_description", new String[0]);
        }
        long j = this.mDateTimeMillis;
        if (j != -1) {
            builder2.mItems.add(new SliceItem(Long.valueOf(j), "long", "millis", new String[0]));
        }
        if (this.mActionType == ActionType.TOGGLE && this.mIsChecked) {
            builder2.addHints("selected");
        }
        int i2 = this.mPriority;
        if (i2 != -1) {
            builder2.mItems.add(new SliceItem(Integer.valueOf(i2), "int", "priority", new String[0]));
        }
        String str = this.mActionKey;
        if (str != null) {
            builder2.addText(str, "action_key", new String[0]);
        }
        if (this.mIsActivity) {
            builder.addHints("activity");
        }
        return builder2;
    }

    @Override // androidx.slice.core.SliceAction
    public final int getPriority() {
        return this.mPriority;
    }

    public final String getSubtype() {
        int iOrdinal = this.mActionType.ordinal();
        if (iOrdinal == 1) {
            return "toggle";
        }
        if (iOrdinal == 2) {
            return "date_picker";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "time_picker";
    }

    public final boolean isDefaultToggle() {
        return this.mActionType == ActionType.TOGGLE && this.mIcon == null;
    }

    @Override // androidx.slice.core.SliceAction
    public final boolean isToggle() {
        return this.mActionType == ActionType.TOGGLE;
    }

    public SliceActionImpl(SliceItem sliceItem) {
        this.mImageMode = 5;
        ActionType actionType = ActionType.DEFAULT;
        this.mActionType = actionType;
        this.mPriority = -1;
        this.mDateTimeMillis = -1L;
        this.mSliceItem = sliceItem;
        SliceItem sliceItemFind = SliceQuery.find(sliceItem, "action", (String[]) null, (String[]) null);
        if (sliceItemFind == null) {
            return;
        }
        this.mActionItem = sliceItemFind;
        this.mAction = sliceItemFind.getAction();
        SliceItem sliceItemFind2 = SliceQuery.find(sliceItemFind.getSlice(), "image", (String[]) null, (String[]) null);
        if (sliceItemFind2 != null) {
            this.mIcon = (IconCompat) sliceItemFind2.mObj;
            this.mImageMode = parseImageMode(sliceItemFind2);
        }
        SliceItem sliceItemFind3 = SliceQuery.find(sliceItemFind.getSlice(), "text", "title");
        if (sliceItemFind3 != null) {
            this.mTitle = sliceItemFind3.getSanitizedText();
        }
        SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(sliceItemFind.getSlice(), "text", "content_description");
        if (sliceItemFindSubtype != null) {
            this.mContentDescription = (CharSequence) sliceItemFindSubtype.mObj;
        }
        String str = sliceItemFind.mSubType;
        if (str == null) {
            this.mActionType = actionType;
        } else {
            switch (str) {
                case "toggle":
                    this.mActionType = ActionType.TOGGLE;
                    this.mIsChecked = ArrayUtils.contains(sliceItemFind.mHints, "selected");
                    break;
                case "time_picker":
                    this.mActionType = ActionType.TIME_PICKER;
                    SliceItem sliceItemFindSubtype2 = SliceQuery.findSubtype(sliceItemFind, "long", "millis");
                    if (sliceItemFindSubtype2 != null) {
                        this.mDateTimeMillis = sliceItemFindSubtype2.getLong();
                        break;
                    }
                    break;
                case "date_picker":
                    this.mActionType = ActionType.DATE_PICKER;
                    SliceItem sliceItemFindSubtype3 = SliceQuery.findSubtype(sliceItemFind, "long", "millis");
                    if (sliceItemFindSubtype3 != null) {
                        this.mDateTimeMillis = sliceItemFindSubtype3.getLong();
                        break;
                    }
                    break;
                default:
                    this.mActionType = actionType;
                    break;
            }
        }
        this.mIsActivity = ArrayUtils.contains(sliceItem.mHints, "activity");
        SliceItem sliceItemFindSubtype4 = SliceQuery.findSubtype(sliceItemFind.getSlice(), "int", "priority");
        this.mPriority = sliceItemFindSubtype4 != null ? sliceItemFindSubtype4.getInt() : -1;
        SliceItem sliceItemFindSubtype5 = SliceQuery.findSubtype(sliceItemFind.getSlice(), "text", "action_key");
        if (sliceItemFindSubtype5 != null) {
            this.mActionKey = ((CharSequence) sliceItemFindSubtype5.mObj).toString();
        }
    }
}
