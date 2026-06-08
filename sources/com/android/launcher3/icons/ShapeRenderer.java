package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ShapeRenderer {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CircleRenderer implements ShapeRenderer {
        public float r;

        @Override // com.android.launcher3.icons.ShapeRenderer
        public final void render(Canvas canvas, Paint paint) {
            float f = this.r;
            canvas.drawCircle(f, f, f, paint);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PathRenderer implements ShapeRenderer {
        public final /* synthetic */ int $r8$classId;
        public Object path;

        @Override // com.android.launcher3.icons.ShapeRenderer
        public final void render(Canvas canvas, Paint paint) {
            switch (this.$r8$classId) {
                case 0:
                    canvas.drawPath((Path) this.path, paint);
                    break;
                default:
                    canvas.drawBitmap((Bitmap) this.path, 0.0f, 0.0f, paint);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RoundedRectRenderer implements ShapeRenderer {
        public float r;
        public float size;

        @Override // com.android.launcher3.icons.ShapeRenderer
        public final void render(Canvas canvas, Paint paint) {
            float f = this.size;
            float f2 = this.r;
            canvas.drawRoundRect(0.0f, 0.0f, f, f, f2, f2, paint);
        }
    }

    void render(Canvas canvas, Paint paint);
}
