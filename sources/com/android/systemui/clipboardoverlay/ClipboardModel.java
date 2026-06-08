package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.net.Uri;
import android.view.textclassifier.TextLinks;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClipboardModel {
    public ClipData clipData;
    public boolean isRemote;
    public boolean isSensitive;
    public String source;
    public CharSequence text;
    public TextLinks textLinks;
    public Type type;
    public Uri uri;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Type {
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type IMAGE;
        public static final Type OTHER;
        public static final Type TEXT;
        public static final Type URI;

        static {
            Type type = new Type("TEXT", 0);
            TEXT = type;
            Type type2 = new Type("IMAGE", 1);
            IMAGE = type2;
            Type type3 = new Type("URI", 2);
            URI = type3;
            Type type4 = new Type("OTHER", 3);
            OTHER = type4;
            Type[] typeArr = {type, type2, type3, type4};
            $VALUES = typeArr;
            EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClipboardModel)) {
            return false;
        }
        ClipboardModel clipboardModel = (ClipboardModel) obj;
        return Intrinsics.areEqual(this.clipData, clipboardModel.clipData) && Intrinsics.areEqual(this.source, clipboardModel.source) && this.type == clipboardModel.type && Intrinsics.areEqual(this.text, clipboardModel.text) && Intrinsics.areEqual(this.textLinks, clipboardModel.textLinks) && Intrinsics.areEqual(this.uri, clipboardModel.uri) && this.isSensitive == clipboardModel.isSensitive && this.isRemote == clipboardModel.isRemote;
    }

    public final int hashCode() {
        int iHashCode = (this.type.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.clipData.hashCode() * 31, this.source, 31)) * 31;
        CharSequence charSequence = this.text;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        TextLinks textLinks = this.textLinks;
        int iHashCode3 = (iHashCode2 + (textLinks == null ? 0 : textLinks.hashCode())) * 31;
        Uri uri = this.uri;
        return Boolean.hashCode(this.isRemote) + TransitionData$$ExternalSyntheticOutline0.m((iHashCode3 + (uri != null ? uri.hashCode() : 0)) * 31, 31, this.isSensitive);
    }

    public final String toString() {
        ClipData clipData = this.clipData;
        String str = this.source;
        Type type = this.type;
        CharSequence charSequence = this.text;
        TextLinks textLinks = this.textLinks;
        Uri uri = this.uri;
        boolean z = this.isSensitive;
        boolean z2 = this.isRemote;
        StringBuilder sb = new StringBuilder("ClipboardModel(clipData=");
        sb.append(clipData);
        sb.append(", source=");
        sb.append(str);
        sb.append(", type=");
        sb.append(type);
        sb.append(", text=");
        sb.append((Object) charSequence);
        sb.append(", textLinks=");
        sb.append(textLinks);
        sb.append(", uri=");
        sb.append(uri);
        sb.append(", isSensitive=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isRemote=", ")", sb, z, z2);
    }
}
