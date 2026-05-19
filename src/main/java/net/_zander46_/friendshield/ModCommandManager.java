package net._zander46_.friendshield;

public class ModCommandManager {

    private static boolean explodingPhantomsMixin = true;
    public static boolean isExplodingPhantomsMixinEnabled() {return explodingPhantomsMixin;}
    public static void setExplodingPhantomsMixin(boolean enabled) {explodingPhantomsMixin = enabled;}


    private static boolean BannedElytraMixin = true;
    public static boolean isBannedElytraMixinEnabled() {return BannedElytraMixin;}
    public static void setBannedElytraMixin(boolean enabled) {BannedElytraMixin = enabled;}

    private static boolean BannedFurnaceMixin = true;
    public static boolean isBannedFurnaceMixinEnabled() {return BannedFurnaceMixin;}
    public static void setBannedFurnaceMixin(boolean enabled) {BannedFurnaceMixin = enabled;}

    private static boolean BannedGApplesMixin = true;
    public static boolean isBannedGApplesMixinEnabled() {return BannedGApplesMixin;}
    public static void setBannedGApplesMixin(boolean enabled) {BannedGApplesMixin = enabled;}

}
