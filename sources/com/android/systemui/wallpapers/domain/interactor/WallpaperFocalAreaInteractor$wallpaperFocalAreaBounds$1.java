package com.android.systemui.wallpapers.domain.interactor;

import android.content.res.Resources;
import android.graphics.RectF;
import android.util.Log;
import com.android.wm.shell.R;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1 extends SuspendLambda implements Function5 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ WallpaperFocalAreaInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1(WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = wallpaperFocalAreaInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        float fFloatValue3 = ((Number) obj4).floatValue();
        WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1 wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1 = new WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1(this.this$0, (Continuation) obj5);
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.Z$0 = zBooleanValue;
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.F$0 = fFloatValue;
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.F$1 = fFloatValue2;
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.F$2 = fFloatValue3;
        return wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        boolean z = this.Z$0;
        float f2 = this.F$0;
        float f3 = this.F$1;
        float f4 = this.F$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = WallpaperFocalAreaInteractor.TAG;
        float f5 = this.this$0.context.getResources().getFloat(Resources.getSystem().getIdentifier("config_wallpaperMaxScale", "dimen", "android"));
        if (f5 == 0.0f) {
            f5 = 1.0f;
        }
        RectF rectF = new RectF(0.0f, 0.0f, this.this$0.context.getResources().getDisplayMetrics().widthPixels, this.this$0.context.getResources().getDisplayMetrics().heightPixels);
        RectF rectF2 = new RectF(rectF.centerX() - ((rectF.width() / 2.0f) / f5), rectF.centerY() - ((rectF.height() / 2.0f) / f5), ((rectF.width() / 2.0f) / f5) + rectF.centerX(), ((rectF.height() / 2.0f) / f5) + rectF.centerY());
        Pair pair = new Pair(new Float(rectF2.centerX() - (rectF2.width() / 2.0f)), new Float((rectF2.width() / 2.0f) + rectF2.centerX()));
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        float f6 = (this.this$0.context.getResources().getDisplayMetrics().heightPixels - f3) / f5;
        if (this.this$0.context.getResources().getBoolean(R.bool.center_align_focal_area_shape)) {
            f = rectF2.top + f6;
        } else if (z) {
            float f7 = rectF2.top;
            if (f4 > f2) {
                f2 = f4;
            }
            f = f7 + (f2 / f5);
        } else {
            f = rectF2.top + (f4 / f5);
        }
        RectF rectF3 = new RectF(fFloatValue, f, fFloatValue2, rectF2.bottom - f6);
        Log.d(WallpaperFocalAreaInteractor.TAG, "Focal area changes to " + rectF3);
        return rectF3;
    }
}
