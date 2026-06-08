package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MoreObjects$ToStringHelper {
    public final /* synthetic */ int $r8$classId;
    public Object className;
    public MoreObjects$ToStringHelper holderHead;

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.className);
                sb.append('{');
                MoreObjects$ToStringHelper moreObjects$ToStringHelper = this.holderHead.holderHead;
                String str = "";
                while (moreObjects$ToStringHelper != null) {
                    Object obj = moreObjects$ToStringHelper.className;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    moreObjects$ToStringHelper = moreObjects$ToStringHelper.holderHead;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
