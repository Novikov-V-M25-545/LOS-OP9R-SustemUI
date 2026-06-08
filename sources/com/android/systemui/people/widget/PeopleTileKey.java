package com.android.systemui.people.widget;

import android.app.people.PeopleSpaceTile;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeopleTileKey {
    public static final Pattern KEY_PATTERN = Pattern.compile("(.+)/(-?\\d+)/(\\p{L}.*)");
    public String mPackageName;
    public String mShortcutId;
    public int mUserId;

    public PeopleTileKey(int i, String str, String str2) {
        this.mShortcutId = str;
        this.mUserId = i;
        this.mPackageName = str2;
    }

    public static PeopleTileKey fromString(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = KEY_PATTERN.matcher(str);
        if (matcher.find()) {
            try {
                return new PeopleTileKey(Integer.parseInt(matcher.group(2)), matcher.group(1), matcher.group(3));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public static boolean isValid(PeopleTileKey peopleTileKey) {
        return (peopleTileKey == null || TextUtils.isEmpty(peopleTileKey.mShortcutId) || TextUtils.isEmpty(peopleTileKey.mPackageName) || peopleTileKey.mUserId < 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PeopleTileKey) {
            return ((PeopleTileKey) obj).toString().equals(toString());
        }
        return false;
    }

    public final int hashCode() {
        return this.mShortcutId.hashCode() + Integer.valueOf(this.mUserId).hashCode() + this.mPackageName.hashCode();
    }

    public final String toString() {
        return this.mShortcutId + "/" + this.mUserId + "/" + this.mPackageName;
    }

    public PeopleTileKey(PeopleSpaceTile peopleSpaceTile) {
        this.mShortcutId = peopleSpaceTile.getId();
        this.mUserId = peopleSpaceTile.getUserHandle().getIdentifier();
        this.mPackageName = peopleSpaceTile.getPackageName();
    }
}
