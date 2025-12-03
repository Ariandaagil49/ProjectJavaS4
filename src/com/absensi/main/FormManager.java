package com.absensi.main;

import javax.swing.JFrame;

public class FormManager {
    private static JFrame frame;
    public static void install(JFrame f){
        frame = f;
    }
    public static void logout(){
        frame.getContentPane().removeAll();
        frame.repaint();
        frame.revalidate();
    }
    
    public static JFrame getFrame(){
        return frame;
    }
}
