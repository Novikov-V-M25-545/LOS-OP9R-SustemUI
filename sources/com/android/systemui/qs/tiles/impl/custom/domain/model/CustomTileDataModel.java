package com.android.systemui.qs.tiles.impl.custom.domain.model;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import android.service.quicksettings.Tile;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CustomTileDataModel {
    public final ComponentName componentName;
    public final Icon defaultTileIcon;
    public final Tile tile;
    public final UserHandle user;
}
