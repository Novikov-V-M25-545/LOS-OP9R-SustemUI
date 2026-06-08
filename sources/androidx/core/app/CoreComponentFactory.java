package androidx.core.app;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import androidx.slice.SliceProvider;
import androidx.slice.compat.SliceProviderWrapperContainer$SliceProviderWrapper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class CoreComponentFactory extends AppComponentFactory {
    public static Object checkCompatWrapper(Object obj) {
        if (!(obj instanceof SliceProvider)) {
            return obj;
        }
        SliceProvider sliceProvider = (SliceProvider) obj;
        String[] strArr = sliceProvider.mAutoGrantPermissions;
        SliceProviderWrapperContainer$SliceProviderWrapper sliceProviderWrapperContainer$SliceProviderWrapper = new SliceProviderWrapperContainer$SliceProviderWrapper(strArr);
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        sliceProviderWrapperContainer$SliceProviderWrapper.mAutoGrantPermissions = strArr;
        sliceProviderWrapperContainer$SliceProviderWrapper.mSliceProvider = sliceProvider;
        return sliceProviderWrapperContainer$SliceProviderWrapper;
    }

    @Override // android.app.AppComponentFactory
    public final Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        return (Activity) checkCompatWrapper(super.instantiateActivity(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    public final Application instantiateApplication(ClassLoader classLoader, String str) {
        return (Application) checkCompatWrapper(super.instantiateApplication(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    public final ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        return (ContentProvider) checkCompatWrapper(super.instantiateProvider(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    public final BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        return (BroadcastReceiver) checkCompatWrapper(super.instantiateReceiver(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    public final Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        return (Service) checkCompatWrapper(super.instantiateService(classLoader, str, intent));
    }
}
