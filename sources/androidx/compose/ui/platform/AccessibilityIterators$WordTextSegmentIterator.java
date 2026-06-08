package androidx.compose.ui.platform;

import java.text.BreakIterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityIterators$WordTextSegmentIterator extends AccessibilityIterators$AbstractTextSegmentIterator {
    public static AccessibilityIterators$WordTextSegmentIterator instance;
    public static AccessibilityIterators$WordTextSegmentIterator instance$1;
    public final /* synthetic */ int $r8$classId;
    public BreakIterator impl;

    @Override // androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator
    public final int[] following(int i) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.text;
                if (str == null) {
                    str = null;
                }
                if (str.length() <= 0) {
                    return null;
                }
                String str2 = this.text;
                if (str2 == null) {
                    str2 = null;
                }
                if (i >= str2.length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!isLetterOrDigit(i) && (!isLetterOrDigit(i) || (i != 0 && isLetterOrDigit(i - 1)))) {
                    BreakIterator breakIterator = this.impl;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    i = breakIterator.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator2 = this.impl;
                if (breakIterator2 == null) {
                    breakIterator2 = null;
                }
                int iFollowing = breakIterator2.following(i);
                if (iFollowing == -1 || !isEndBoundary$1(iFollowing)) {
                    return null;
                }
                return getRange(i, iFollowing);
            default:
                String str3 = this.text;
                if (str3 == null) {
                    str3 = null;
                }
                int length = str3.length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator3 = this.impl;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    if (breakIterator3.isBoundary(i)) {
                        BreakIterator breakIterator4 = this.impl;
                        if (breakIterator4 == null) {
                            breakIterator4 = null;
                        }
                        int iFollowing2 = breakIterator4.following(i);
                        if (iFollowing2 == -1) {
                            return null;
                        }
                        return getRange(i, iFollowing2);
                    }
                    BreakIterator breakIterator5 = this.impl;
                    if (breakIterator5 == null) {
                        breakIterator5 = null;
                    }
                    i = breakIterator5.following(i);
                } while (i != -1);
                return null;
        }
    }

    public final void initialize(String str) {
        switch (this.$r8$classId) {
            case 0:
                this.text = str;
                BreakIterator breakIterator = this.impl;
                if (breakIterator == null) {
                    breakIterator = null;
                }
                breakIterator.setText(str);
                break;
            default:
                this.text = str;
                BreakIterator breakIterator2 = this.impl;
                if (breakIterator2 == null) {
                    breakIterator2 = null;
                }
                breakIterator2.setText(str);
                break;
        }
    }

    public boolean isEndBoundary$1(int i) {
        if (i <= 0 || !isLetterOrDigit(i - 1)) {
            return false;
        }
        String str = this.text;
        if (str == null) {
            str = null;
        }
        return i == str.length() || !isLetterOrDigit(i);
    }

    public boolean isLetterOrDigit(int i) {
        if (i < 0) {
            return false;
        }
        String str = this.text;
        if (str == null) {
            str = null;
        }
        if (i >= str.length()) {
            return false;
        }
        String str2 = this.text;
        return Character.isLetterOrDigit((str2 != null ? str2 : null).codePointAt(i));
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator
    public final int[] preceding(int i) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.text;
                if (str == null) {
                    str = null;
                }
                int length = str.length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                while (i > 0 && !isLetterOrDigit(i - 1) && !isEndBoundary$1(i)) {
                    BreakIterator breakIterator = this.impl;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    i = breakIterator.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator2 = this.impl;
                if (breakIterator2 == null) {
                    breakIterator2 = null;
                }
                int iPreceding = breakIterator2.preceding(i);
                if (iPreceding == -1 || !isLetterOrDigit(iPreceding)) {
                    return null;
                }
                if (iPreceding == 0 || !isLetterOrDigit(iPreceding - 1)) {
                    return getRange(iPreceding, i);
                }
                return null;
            default:
                String str2 = this.text;
                if (str2 == null) {
                    str2 = null;
                }
                int length2 = str2.length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                do {
                    BreakIterator breakIterator3 = this.impl;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    if (breakIterator3.isBoundary(i)) {
                        BreakIterator breakIterator4 = this.impl;
                        if (breakIterator4 == null) {
                            breakIterator4 = null;
                        }
                        int iPreceding2 = breakIterator4.preceding(i);
                        if (iPreceding2 == -1) {
                            return null;
                        }
                        return getRange(iPreceding2, i);
                    }
                    BreakIterator breakIterator5 = this.impl;
                    if (breakIterator5 == null) {
                        breakIterator5 = null;
                    }
                    i = breakIterator5.preceding(i);
                } while (i != -1);
                return null;
        }
    }
}
