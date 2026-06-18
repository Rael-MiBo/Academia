package br.edu.pucgoias.academia.util;

public class LanguageManager {
    private static boolean portugues = true;
    private static java.util.List<java.awt.Window> windows = new java.util.ArrayList<>();

    public static boolean isPortugues() {
        return portugues;
    }

    public static void toggleLanguage() {
        portugues = !portugues;
        notifyAllWindows();
    }

    public static void registerWindow(java.awt.Window window) {
        windows.add(window);
    }

    public static void unregisterWindow(java.awt.Window window) {
        windows.remove(window);
    }

    private static void notifyAllWindows() {
        for (java.awt.Window window : windows) {
            if (window instanceof br.edu.pucgoias.academia.view.LanguageChangeListener) {
                ((br.edu.pucgoias.academia.view.LanguageChangeListener) window).updateLanguage();
            }
        }
    }
}
