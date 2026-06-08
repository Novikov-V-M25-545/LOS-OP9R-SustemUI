package androidx.slice;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Html;
import android.text.Spanned;
import androidx.core.util.Pair;
import androidx.slice.SliceItemHolder;
import androidx.versionedparcelable.VersionedParcel;
import androidx.versionedparcelable.VersionedParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceItemParcelizer {
    public static SliceItem read(VersionedParcel versionedParcel) {
        String str;
        Object pair;
        SliceItem sliceItem = new SliceItem();
        sliceItem.mHints = (String[]) versionedParcel.readArray(1, sliceItem.mHints);
        sliceItem.mFormat = versionedParcel.readString(2, sliceItem.mFormat);
        sliceItem.mSubType = versionedParcel.readString(3, sliceItem.mSubType);
        VersionedParcelable versionedParcelable = sliceItem.mHolder;
        if (versionedParcel.readField(4)) {
            versionedParcelable = versionedParcel.readVersionedParcelable();
        }
        SliceItemHolder sliceItemHolder = (SliceItemHolder) versionedParcelable;
        sliceItem.mHolder = sliceItemHolder;
        if (sliceItemHolder != null) {
            str = sliceItem.mFormat;
            str.getClass();
            switch (str) {
                case "action":
                    Parcelable parcelable = sliceItemHolder.mParcelable;
                    if (parcelable != null || sliceItemHolder.mVersionedParcelable != null) {
                        if (parcelable == null) {
                            parcelable = null;
                        }
                        pair = new Pair(parcelable, (Slice) sliceItemHolder.mVersionedParcelable);
                        break;
                    } else {
                        pair = null;
                        break;
                    }
                    break;
                case "bundle":
                    pair = sliceItemHolder.mBundle;
                    break;
                case "int":
                    pair = Integer.valueOf(sliceItemHolder.mInt);
                    break;
                case "long":
                    pair = Long.valueOf(sliceItemHolder.mLong);
                    break;
                case "text":
                    String str2 = sliceItemHolder.mStr;
                    if (str2 != null && str2.length() != 0) {
                        pair = Html.fromHtml(sliceItemHolder.mStr, 0);
                        break;
                    } else {
                        pair = "";
                        break;
                    }
                    break;
                case "image":
                case "slice":
                    pair = sliceItemHolder.mVersionedParcelable;
                    break;
                case "input":
                    pair = sliceItemHolder.mParcelable;
                    break;
                default:
                    throw new IllegalArgumentException("Unrecognized format ".concat(str));
            }
            sliceItem.mObj = pair;
            SliceItemHolder sliceItemHolder2 = sliceItem.mHolder;
            SliceItemHolder.SliceItemPool sliceItemPool = sliceItemHolder2.mPool;
            if (sliceItemPool != null) {
                sliceItemHolder2.mParcelable = null;
                sliceItemHolder2.mVersionedParcelable = null;
                sliceItemHolder2.mInt = 0;
                sliceItemHolder2.mLong = 0L;
                sliceItemHolder2.mStr = null;
                sliceItemPool.mCached.add(sliceItemHolder2);
            }
        } else {
            sliceItem.mObj = null;
        }
        sliceItem.mHolder = null;
        return sliceItem;
    }

    public static void write(SliceItem sliceItem, VersionedParcel versionedParcel) {
        SliceItemHolder sliceItemHolder;
        Object obj;
        versionedParcel.getClass();
        String str = sliceItem.mFormat;
        obj = sliceItem.mObj;
        sliceItemHolder = new SliceItemHolder();
        sliceItemHolder.mVersionedParcelable = null;
        sliceItemHolder.mParcelable = null;
        sliceItemHolder.mStr = null;
        sliceItemHolder.mInt = 0;
        sliceItemHolder.mLong = 0L;
        sliceItemHolder.mBundle = null;
        str.getClass();
        switch (str) {
            case "action":
                Pair pair = (Pair) obj;
                Object obj2 = pair.first;
                if (!(obj2 instanceof PendingIntent)) {
                    throw new IllegalArgumentException("Cannot write callback to parcel");
                }
                sliceItemHolder.mParcelable = (Parcelable) obj2;
                sliceItemHolder.mVersionedParcelable = (VersionedParcelable) pair.second;
                break;
                break;
            case "bundle":
                sliceItemHolder.mBundle = (Bundle) obj;
                break;
            case "int":
                sliceItemHolder.mInt = ((Integer) obj).intValue();
                break;
            case "long":
                sliceItemHolder.mLong = ((Long) obj).longValue();
                break;
            case "text":
                sliceItemHolder.mStr = obj instanceof Spanned ? Html.toHtml((Spanned) obj, 0) : (String) obj;
                break;
            case "image":
            case "slice":
                sliceItemHolder.mVersionedParcelable = (VersionedParcelable) obj;
                break;
            case "input":
                sliceItemHolder.mParcelable = (Parcelable) obj;
                break;
        }
        sliceItem.mHolder = sliceItemHolder;
        if (!Arrays.equals(Slice.NO_HINTS, sliceItem.mHints)) {
            versionedParcel.writeArray(1, sliceItem.mHints);
        }
        if (!"text".equals(sliceItem.mFormat)) {
            versionedParcel.writeString(2, sliceItem.mFormat);
        }
        String str2 = sliceItem.mSubType;
        if (str2 != null) {
            versionedParcel.writeString(3, str2);
        }
        SliceItemHolder sliceItemHolder2 = sliceItem.mHolder;
        versionedParcel.setOutputField(4);
        versionedParcel.writeVersionedParcelable(sliceItemHolder2);
    }
}
