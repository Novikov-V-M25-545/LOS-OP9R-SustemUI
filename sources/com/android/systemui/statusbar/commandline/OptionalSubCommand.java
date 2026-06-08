package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OptionalSubCommand implements Describable {
    public ParseableCommand cmd;
    public String description;
    public boolean isPresent;
    public String longName;
    public boolean validationStatus;

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final void describe(IndentingPrintWriter indentingPrintWriter) {
        this.cmd.help(indentingPrintWriter);
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getShortName() {
        return null;
    }

    public final ParseableCommand getValue() {
        if (this.isPresent) {
            return this.cmd;
        }
        return null;
    }
}
