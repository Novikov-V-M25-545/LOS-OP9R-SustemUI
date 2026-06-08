package com.android.systemui.wallpapers;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.service.wallpaper.WallpaperService;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.window.DesktopExperienceFlags;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.plugins.DarkIconDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GradientColorWallpaper extends WallpaperService {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EmptyWallpaperEngine extends WallpaperService.Engine {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ EmptyWallpaperEngine(WallpaperService wallpaperService, int i) {
            super(wallpaperService);
            this.$r8$classId = i;
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            switch (this.$r8$classId) {
                case 1:
                    Context displayContext = getDisplayContext();
                    if (displayContext == null) {
                        return;
                    }
                    Surface surface = surfaceHolder.getSurface();
                    Canvas canvasLockHardwareCanvas = null;
                    try {
                        try {
                            canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                            RectF rectF = new RectF(surfaceHolder.getSurfaceFrame());
                            int color = displayContext.getColor(R.color.materialColorSecondary);
                            int alphaComponent = ColorUtils.setAlphaComponent(displayContext.getColor(R.color.materialColorSecondaryContainer), 153);
                            Paint paint = new Paint();
                            paint.setColor(color);
                            canvasLockHardwareCanvas.drawRect(rectF, paint);
                            float dimensionPixelSize = displayContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.gradient_color_wallpaper_center_offset);
                            float f = 2;
                            float f2 = dimensionPixelSize * f;
                            float f3 = -dimensionPixelSize;
                            float fHeight = (f2 + rectF.height()) - dimensionPixelSize;
                            float fWidth = dimensionPixelSize + rectF.width();
                            float fWidth2 = (rectF.width() / f) + dimensionPixelSize;
                            Paint paint2 = new Paint();
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            paint2.setShader(new RadialGradient(f3, fHeight, fWidth2, alphaComponent, color, tileMode));
                            canvasLockHardwareCanvas.drawCircle(f3, fHeight, fWidth2, paint2);
                            Paint paint3 = new Paint();
                            paint3.setShader(new RadialGradient(fWidth, f3, fWidth2, alphaComponent, color, tileMode));
                            canvasLockHardwareCanvas.drawCircle(fWidth, f3, fWidth2, paint3);
                            boolean z = (displayContext.getResources().getConfiguration().uiMode & 48) == 32;
                            int alphaComponent2 = ColorUtils.setAlphaComponent(z ? DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT : -1, 87);
                            Paint paint4 = new Paint();
                            paint4.setXfermode(new PorterDuffXfermode(z ? PorterDuff.Mode.DARKEN : PorterDuff.Mode.LIGHTEN));
                            paint4.setColor(alphaComponent2);
                            canvasLockHardwareCanvas.drawRect(rectF, paint4);
                            break;
                        } catch (IllegalStateException e) {
                            Log.d("GradientColorWallpaper", "Fail to draw in the canvas", e);
                            if (canvasLockHardwareCanvas == null) {
                                return;
                            }
                        }
                        surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                        return;
                    } finally {
                    }
                default:
                    super.onSurfaceRedrawNeeded(surfaceHolder);
                    return;
            }
        }
    }

    @Override // android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        if (!DesktopExperienceFlags.ENABLE_CONNECTED_DISPLAYS_WALLPAPER.isTrue()) {
            return new EmptyWallpaperEngine(this, 0);
        }
        EmptyWallpaperEngine emptyWallpaperEngine = new EmptyWallpaperEngine(this, 1);
        emptyWallpaperEngine.setShowForAllUsers(true);
        return emptyWallpaperEngine;
    }
}
