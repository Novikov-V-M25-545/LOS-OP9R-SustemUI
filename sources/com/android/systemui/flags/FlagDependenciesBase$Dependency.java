package com.android.systemui.flags;

import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlagDependenciesBase$Dependency {
    public boolean alphaEnabled;
    public String alphaName;
    public String betaName;
    public boolean isMet;

    public final String toString() {
        boolean z = this.alphaEnabled;
        String str = !this.isMet ? "  [NOT MET]" : z ? "      [met]" : "    [ready]";
        String str2 = z ? "enabled" : "disabled";
        String str3 = this.alphaName;
        String str4 = this.betaName;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        sb.append(str3);
        sb.append(" (");
        sb.append(str2);
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, ") DEPENDS ON ", str4, " (", "enabled");
        sb.append(")");
        return sb.toString();
    }
}
