package com.android.systemui;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.PathParser;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraProtectionLoaderImpl {
    public Context context;

    public final CameraProtectionInfo loadCameraProtectionInfo(int i, int i2, int i3, int i4) {
        String string = this.context.getString(i);
        if (string.length() == 0) {
            return null;
        }
        String string2 = this.context.getString(i2);
        try {
            Path pathCreatePathFromPathData = PathParser.createPathFromPathData(StringsKt.trim(this.context.getString(i3)).toString());
            pathCreatePathFromPathData.getClass();
            RectF rectF = new RectF();
            pathCreatePathFromPathData.computeBounds(rectF);
            return new CameraProtectionInfo(string, string2, pathCreatePathFromPathData, new Rect(MathKt.roundToInt(rectF.left), MathKt.roundToInt(rectF.top), MathKt.roundToInt(rectF.right), MathKt.roundToInt(rectF.bottom)), this.context.getString(i4));
        } catch (Throwable th) {
            throw new IllegalArgumentException("Invalid protection path", th);
        }
    }

    public final List loadCameraProtectionInfoList() {
        ArrayList arrayList = new ArrayList();
        CameraProtectionInfo cameraProtectionInfoLoadCameraProtectionInfo = loadCameraProtectionInfo(R.string.config_protectedCameraId, R.string.config_protectedPhysicalCameraId, R.string.config_frontBuiltInDisplayCutoutProtection, R.string.config_protectedScreenUniqueId);
        if (cameraProtectionInfoLoadCameraProtectionInfo != null) {
            arrayList.add(cameraProtectionInfoLoadCameraProtectionInfo);
        }
        CameraProtectionInfo cameraProtectionInfoLoadCameraProtectionInfo2 = loadCameraProtectionInfo(R.string.config_protectedInnerCameraId, R.string.config_protectedInnerPhysicalCameraId, R.string.config_innerBuiltInDisplayCutoutProtection, R.string.config_protectedInnerScreenUniqueId);
        if (cameraProtectionInfoLoadCameraProtectionInfo2 != null) {
            arrayList.add(cameraProtectionInfoLoadCameraProtectionInfo2);
        }
        return arrayList;
    }
}
