package androidx.slice;

import android.net.Uri;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceStructure {
    public String mStructure;
    public Uri mUri;

    public static void getStructure(Slice slice, StringBuilder sb) {
        sb.append("s{");
        Iterator it = Arrays.asList(slice.mItems).iterator();
        while (it.hasNext()) {
            getStructure((SliceItem) it.next(), sb);
        }
        sb.append("}");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SliceStructure) {
            return this.mStructure.equals(((SliceStructure) obj).mStructure);
        }
        return false;
    }

    public final int hashCode() {
        return this.mStructure.hashCode();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void getStructure(SliceItem sliceItem, StringBuilder sb) {
        String str = sliceItem.mFormat;
        switch (str.hashCode()) {
            case -1422950858:
                if (str.equals("action")) {
                    sb.append('a');
                    if ("range".equals(sliceItem.mSubType)) {
                        sb.append('r');
                    }
                    getStructure(sliceItem.getSlice(), sb);
                }
                break;
            case -1377881982:
                str.equals("bundle");
                break;
            case 104431:
                str.equals("int");
                break;
            case 3327612:
                str.equals("long");
                break;
            case 3556653:
                if (str.equals("text")) {
                    sb.append('t');
                }
                break;
            case 100313435:
                if (str.equals("image")) {
                    sb.append('i');
                }
                break;
            case 100358090:
                str.equals("input");
                break;
            case 109526418:
                if (str.equals("slice")) {
                    getStructure(sliceItem.getSlice(), sb);
                }
                break;
        }
    }
}
