public class Settings {
    private static Integer x = null;
    private static Integer y = null;
    private static int interval = 100;
    private static ClickType clickType = ClickType.LEFT;
    private static boolean randomOffsetEnabled = false;
    private static int randomOffset = 0;

    public static Integer getX(){
        return x;
    }

    public static void setX(Integer x){
        Settings.x = x;
    }

    public static Integer getY(){
        return y;
    }

    public static void setY(Integer y){
        Settings.y = y;
    }

    public static int getInterval() {
        return interval;
    }

    public static void setInterval(int interval){
        Settings.interval = interval;
    }

    public static ClickType getClickType(){
        return clickType;
    }

    public static void setClickType(ClickType clickType){
        Settings.clickType = clickType;
    }

    public static boolean isRandomOffsetEnabled() {
        return randomOffsetEnabled;
    }

    public static void setRandomOffsetEnabled(boolean enabled) {
        randomOffsetEnabled = enabled;
    }

    public static int getRandomOffset() {
        return randomOffset;
    }

    public static void setRandomOffset(int offset) {
        randomOffset = offset;
    }
}