package com.amigo.nytgameshook

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodReplacement
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage

class MainHook : IXposedHookLoadPackage {
    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (lpparam.packageName != "com.nytimes.crossword") return

        try {
            XposedHelpers.findAndHookMethod(
                "com.nytimes.games.integrations.subauth.AppEntitlementsImpl",
                lpparam.classLoader,
                "b",
                XC_MethodReplacement.returnConstant(true)
            )
            XposedBridge.log("NYTHook: hooked b() successfully")
        } catch (e: Throwable) {
            XposedBridge.log("NYTHook: failed - ${e.message}")
        }
    }
}