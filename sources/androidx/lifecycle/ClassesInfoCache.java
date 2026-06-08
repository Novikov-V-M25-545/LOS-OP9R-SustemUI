package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClassesInfoCache {
    public static final ClassesInfoCache sInstance;
    public Map mCallbackMap;
    public Map mHasLifecycleMethods;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CallbackInfo {
        public Map mEventToHandlers;
        public Map mHandlerToEvent;

        public static void invokeMethodsForEvent(List list, LifecycleOwner lifecycleOwner, Lifecycle.Event event, LifecycleObserver lifecycleObserver) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    MethodReference methodReference = (MethodReference) list.get(size);
                    methodReference.getClass();
                    try {
                        int i = methodReference.mCallType;
                        if (i == 0) {
                            methodReference.mMethod.invoke(lifecycleObserver, null);
                        } else if (i == 1) {
                            methodReference.mMethod.invoke(lifecycleObserver, lifecycleOwner);
                        } else if (i == 2) {
                            methodReference.mMethod.invoke(lifecycleObserver, lifecycleOwner, event);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InvocationTargetException e2) {
                        throw new RuntimeException("Failed to call observer method", e2.getCause());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MethodReference {
        public int mCallType;
        public Method mMethod;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MethodReference)) {
                return false;
            }
            MethodReference methodReference = (MethodReference) obj;
            return this.mCallType == methodReference.mCallType && this.mMethod.getName().equals(methodReference.mMethod.getName());
        }

        public final int hashCode() {
            return this.mMethod.getName().hashCode() + (this.mCallType * 31);
        }
    }

    static {
        ClassesInfoCache classesInfoCache = new ClassesInfoCache();
        classesInfoCache.mCallbackMap = new HashMap();
        classesInfoCache.mHasLifecycleMethods = new HashMap();
        VarHandle.storeStoreFence();
        sInstance = classesInfoCache;
    }

    public static void verifyAndPutHandler(Map map, MethodReference methodReference, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = (Lifecycle.Event) map.get(methodReference);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(methodReference, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + methodReference.mMethod.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }

    public final CallbackInfo createInfo(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null) {
            CallbackInfo callbackInfoCreateInfo = (CallbackInfo) this.mCallbackMap.get(superclass);
            if (callbackInfoCreateInfo == null) {
                callbackInfoCreateInfo = createInfo(superclass, null);
            }
            map.putAll(callbackInfoCreateInfo.mHandlerToEvent);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            CallbackInfo callbackInfoCreateInfo2 = (CallbackInfo) this.mCallbackMap.get(cls2);
            if (callbackInfoCreateInfo2 == null) {
                callbackInfoCreateInfo2 = createInfo(cls2, null);
            }
            for (Map.Entry entry : ((HashMap) callbackInfoCreateInfo2.mHandlerToEvent).entrySet()) {
                verifyAndPutHandler(map, (MethodReference) entry.getKey(), (Lifecycle.Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!LifecycleOwner.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                Lifecycle.Event eventValue = onLifecycleEvent.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (eventValue != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                MethodReference methodReference = new MethodReference();
                methodReference.mCallType = i;
                methodReference.mMethod = method;
                method.setAccessible(true);
                VarHandle.storeStoreFence();
                verifyAndPutHandler(map, methodReference, eventValue, cls);
                z = true;
            }
        }
        CallbackInfo callbackInfo = new CallbackInfo();
        callbackInfo.mHandlerToEvent = map;
        callbackInfo.mEventToHandlers = new HashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            Lifecycle.Event event = (Lifecycle.Event) entry2.getValue();
            List arrayList = (List) callbackInfo.mEventToHandlers.get(event);
            if (arrayList == null) {
                arrayList = new ArrayList();
                callbackInfo.mEventToHandlers.put(event, arrayList);
            }
            arrayList.add((MethodReference) entry2.getKey());
        }
        VarHandle.storeStoreFence();
        this.mCallbackMap.put(cls, callbackInfo);
        this.mHasLifecycleMethods.put(cls, Boolean.valueOf(z));
        return callbackInfo;
    }
}
