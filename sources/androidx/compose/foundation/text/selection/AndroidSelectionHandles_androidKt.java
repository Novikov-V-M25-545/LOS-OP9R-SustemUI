package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidSelectionHandles_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void HandlePopup(androidx.compose.foundation.text.selection.OffsetProvider r16, androidx.compose.ui.Alignment r17, kotlin.jvm.functions.Function2 r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.HandlePopup(androidx.compose.foundation.text.selection.OffsetProvider, androidx.compose.ui.Alignment, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX INFO: renamed from: SelectionHandle-wLIcFTc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m227SelectionHandlewLIcFTc(androidx.compose.foundation.text.selection.OffsetProvider r16, boolean r17, androidx.compose.ui.text.style.ResolvedTextDirection r18, boolean r19, long r20, float r22, androidx.compose.ui.Modifier r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.m227SelectionHandlewLIcFTc(androidx.compose.foundation.text.selection.OffsetProvider, boolean, androidx.compose.ui.text.style.ResolvedTextDirection, boolean, long, float, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void SelectionHandleIcon(Modifier modifier, Function0 function0, boolean z, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2111672474);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:123)");
            }
            Modifier modifierM141sizeVpY3zN4 = SizeKt.m141sizeVpY3zN4(modifier, SelectionHandlesKt.HandleWidth, SelectionHandlesKt.HandleHeight);
            AndroidSelectionHandles_androidKt$drawSelectionHandle$1 androidSelectionHandles_androidKt$drawSelectionHandle$1 = new AndroidSelectionHandles_androidKt$drawSelectionHandle$1();
            androidSelectionHandles_androidKt$drawSelectionHandle$1.$iconVisible = function0;
            androidSelectionHandles_androidKt$drawSelectionHandle$1.$isLeft = z;
            VarHandle.storeStoreFence();
            Function1 function1 = InspectableValueKt.NoInspectorInfo;
            SpacerKt.Spacer(ComposedModifierKt.composed(modifierM141sizeVpY3zN4, androidSelectionHandles_androidKt$drawSelectionHandle$1), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda3 androidSelectionHandles_androidKt$$ExternalSyntheticLambda3 = new AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda3();
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda3.f$0 = modifier;
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda3.f$1 = function0;
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda3.f$2 = z;
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda3.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(androidSelectionHandles_androidKt$$ExternalSyntheticLambda3);
        }
    }

    public static final AndroidImageBitmap createHandleImage(CacheDrawScope cacheDrawScope, float f) {
        int iCeil = ((int) Math.ceil(f)) * 2;
        AndroidImageBitmap androidImageBitmapM449ImageBitmapx__hDU$default = HandleImageCache.imageBitmap;
        AndroidCanvas androidCanvasCanvas = HandleImageCache.canvas;
        CanvasDrawScope canvasDrawScope = HandleImageCache.canvasDrawScope;
        if (androidImageBitmapM449ImageBitmapx__hDU$default == null || androidCanvasCanvas == null || iCeil > androidImageBitmapM449ImageBitmapx__hDU$default.bitmap.getWidth() || iCeil > androidImageBitmapM449ImageBitmapx__hDU$default.bitmap.getHeight()) {
            androidImageBitmapM449ImageBitmapx__hDU$default = ImageBitmapKt.m449ImageBitmapx__hDU$default(iCeil, iCeil, 1);
            HandleImageCache.imageBitmap = androidImageBitmapM449ImageBitmapx__hDU$default;
            androidCanvasCanvas = CanvasKt.Canvas(androidImageBitmapM449ImageBitmapx__hDU$default);
            HandleImageCache.canvas = androidCanvasCanvas;
        }
        AndroidImageBitmap androidImageBitmap = androidImageBitmapM449ImageBitmapx__hDU$default;
        AndroidCanvas androidCanvas = androidCanvasCanvas;
        if (canvasDrawScope == null) {
            canvasDrawScope = new CanvasDrawScope();
            HandleImageCache.canvasDrawScope = canvasDrawScope;
        }
        CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope2.drawParams;
        LayoutDirection layoutDirection = cacheDrawScope.cacheParams.getLayoutDirection();
        float width = androidImageBitmap.bitmap.getWidth();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(androidImageBitmap.bitmap.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        Density density = drawParams.density;
        LayoutDirection layoutDirection2 = drawParams.layoutDirection;
        Canvas canvas = drawParams.canvas;
        long j = drawParams.size;
        drawParams.density = cacheDrawScope;
        drawParams.layoutDirection = layoutDirection;
        drawParams.canvas = androidCanvas;
        drawParams.size = jFloatToRawIntBits;
        androidCanvas.save();
        DrawScope.m498drawRectnJ9OG0$default(canvasDrawScope2, Color.Black, 0L, canvasDrawScope2.mo504getSizeNHjbRc(), 0.0f, null, 0, 58);
        DrawScope.m498drawRectnJ9OG0$default(canvasDrawScope2, ColorKt.Color(4278190080L), 0L, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), 0.0f, null, 0, 120);
        DrawScope.m492drawCircleVaOC9Bg$default(canvasDrawScope2, ColorKt.Color(4278190080L), f, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), 0.0f, null, 0, 120);
        androidCanvas.restore();
        drawParams.density = density;
        drawParams.layoutDirection = layoutDirection2;
        drawParams.canvas = canvas;
        drawParams.size = j;
        return androidImageBitmap;
    }
}
